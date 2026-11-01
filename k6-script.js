import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 30,          // 50 concurrent Virtual Users
  duration: '1s',  // Run test for 30 seconds
};

export default function () {
  // Hit your local Java application
  const res = http.get('http://localhost:8080/parallel-with-executor');

  // Assert status 200
  check(res, { 'status is 200': (r) => r.status === 200 });

  sleep(0.1); // Small pause between requests
}