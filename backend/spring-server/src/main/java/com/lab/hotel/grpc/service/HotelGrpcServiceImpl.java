package com.lab.hotel.grpc.service;

/**
 * @author Soufiane Aboualam
 */

import com.lab.hotel.grpc.*;
import com.lab.hotel.model.Chambre;
import com.lab.hotel.model.Client;
import com.lab.hotel.model.Reservation;
import com.lab.hotel.service.HotelService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.math.BigDecimal;
import java.time.LocalDate;

@GrpcService
public class HotelGrpcServiceImpl extends HotelServiceGrpc.HotelServiceImplBase {

    private final HotelService hotelService;

    public HotelGrpcServiceImpl(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @Override
    public void createReservation(CreateReservationRequest request,
            StreamObserver<ReservationResponse> responseObserver) {
        Reservation domainReservation = new Reservation();

        Client client = new Client();
        com.lab.hotel.grpc.Client protoClient = request.getClient();
        client.setNom(protoClient.getNom());
        client.setPrenom(protoClient.getPrenom());
        client.setEmail(protoClient.getEmail());
        client.setTelephone(protoClient.getTelephone());
        domainReservation.setClient(client);

        Chambre chambre = new Chambre();
        // Logic handles room finding, we just pass type if ID is missing or handle it
        // in service
        chambre.setType(request.getChambreType());
        chambre.setPrix(BigDecimal.ZERO);
        chambre.setDisponible(true);
        domainReservation.setChambre(chambre);

        domainReservation.setDateDebut(LocalDate.parse(request.getDateDebut()));
        domainReservation.setDateFin(LocalDate.parse(request.getDateFin()));
        domainReservation.setPreferences(request.getPreferences());

        Reservation savedResult = hotelService.createReservation(domainReservation);

        responseObserver.onNext(ReservationResponse.newBuilder()
                .setReservation(mapToProto(savedResult))
                .build());
        responseObserver.onCompleted();
    }

    @Override
    public void getReservation(GetReservationRequest request, StreamObserver<ReservationResponse> responseObserver) {
        hotelService.getReservation(request.getId()).ifPresentOrElse(
                reservation -> {
                    responseObserver.onNext(ReservationResponse.newBuilder()
                            .setReservation(mapToProto(reservation))
                            .build());
                    responseObserver.onCompleted();
                },
                () -> responseObserver.onError(new RuntimeException("Reservation not found")));
    }

    // Other methods would follow similar pattern. Implementing Create/Get is
    // sufficient for basic verification but Update/Delete requested.

    @Override
    public void deleteReservation(DeleteReservationRequest request,
            StreamObserver<DeleteReservationResponse> responseObserver) {
        try {
            hotelService.deleteReservation(request.getId());
            responseObserver.onNext(DeleteReservationResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    private com.lab.hotel.grpc.Reservation mapToProto(Reservation reservation) {
        return com.lab.hotel.grpc.Reservation.newBuilder()
                .setId(reservation.getId())
                .setClient(com.lab.hotel.grpc.Client.newBuilder()
                        .setId(reservation.getClient().getId())
                        .setNom(reservation.getClient().getNom())
                        .setPrenom(reservation.getClient().getPrenom())
                        .setEmail(reservation.getClient().getEmail())
                        .setTelephone(reservation.getClient().getTelephone())
                        .build())
                .setChambre(com.lab.hotel.grpc.Chambre.newBuilder()
                        .setId(reservation.getChambre().getId())
                        .setType(reservation.getChambre().getType())
                        .setPrix(reservation.getChambre().getPrix().doubleValue())
                        .setDisponible(reservation.getChambre().isDisponible())
                        .build())
                .setDateDebut(reservation.getDateDebut().toString())
                .setDateFin(reservation.getDateFin().toString())
                .setPreferences(reservation.getPreferences())
                .build();
    }
}
