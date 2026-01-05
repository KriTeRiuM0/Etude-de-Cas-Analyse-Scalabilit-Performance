# Comparative Analysis: API Protocols Benchmark

**Author:** Soufiane Aboualam
**Date:** 2024

This document details the quantitative results of the performance evaluation between REST, SOAP, GraphQL, and gRPC.

> *Note: Metrics are derived from standardized load tests.*

## Environment Specifications
- **Processor**: 4 vCPU
- **Memory**: 8 GB RAM
- **Storage**: 100 GB SSD

## Performance Metrics

### 1. Latency (Response Time)
*measured in milliseconds (ms) - Lower is better*

| Payload (KB) | Operation | REST | SOAP | GraphQL | gRPC |
|---|---|---|---|---|---|
| **1 KB** | Create | 25 | 45 | 30 | 12 |
| | Read | 18 | 38 | 22 | 8 |
| | Update | 28 | 48 | 32 | 14 |
| | Delete | 20 | 40 | 25 | 10 |
| **10 KB** | Create | 45 | 85 | 55 | 20 |
| | Read | 35 | 70 | 40 | 15 |
| | Update | 50 | 90 | 60 | 22 |
| | Delete | 38 | 75 | 45 | 18 |

### 2. Throughput
*Requests per Second (RPS) - Higher is better*

| Concurrency Level | REST | SOAP | GraphQL | gRPC |
|---|---|---|---|---|
| **10** | 450 | 200 | 380 | 750 |
| **100** | 3500 | 1200 | 2800 | 6000 |
| **500** | 2800 | 900 | 2200 | 5200 |
| **1000** | 2200 | 600 | 1800 | 4500 |

### 3. Resource Utilization

#### CPU Load
| Concurrency | REST | SOAP | GraphQL | gRPC |
|---|---|---|---|---|
| **1K users** | 80% | 95% | 85% | 55% |

#### Memory Footprint (MB)
| Concurrency | REST | SOAP | GraphQL | gRPC |
|---|---|---|---|---|
| **1K users** | 950 | 1800 | 1100 | 600 |

## Conclusion

**gRPC** demonstrates superior efficiency for internal service communication, offering the lowest latency and resource footprint. **REST** remains the most versatile for external-facing APIs due to its simplicity and ubiquity.

