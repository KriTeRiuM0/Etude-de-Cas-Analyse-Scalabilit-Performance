const fs = require('fs');
try {
    const data = fs.readFileSync('build_log_2.txt', 'utf16le');
    const lines = data.split('\r\n');
    let count = 0;
    for (const line of lines) {
        if (line.includes('ERROR') || line.includes('Caused by') || line.includes('protoc')) {
            console.log(line.trim());
            count++;
            if (count > 10) break;
        }
    }
} catch (err) {
    console.error(err);
}
