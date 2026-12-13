import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: __ENV.VUS ? Number(__ENV.VUS) : 30, // 50 concurrent Virtual Users
  duration: __ENV.DURATION || '1s', // Run test for 30 seconds
};

export default function () {
  // Hit your local Java application
  const res = http.get(__ENV.TARGET_URL || 'http://localhost:8080/api/heap/exhaust');

  // Assert status 200
  check(res, { 'status is 200': (r) => r.status === 200 });

  sleep(0.1); // Small pause between requests
}