import http from 'k6/http';
import { check } from 'k6';

export const options = {

    scenarios: {

        // 1. Usuários navegando normalmente
        smoke_test: {
            executor: 'constant-vus',
            vus: 5,
            duration: '30s',
            exec: 'healthCheck'
        },

        // 2. Carga normal da API
        normal_load: {
            executor: 'ramping-vus',
            startVUs: 10,
            stages: [
                { duration: '30s', target: 50 },
                { duration: '1m', target: 50 },
                { duration: '30s', target: 0 }
            ],
            exec: 'createPurchase'
        },

        // 3. Stress pesado
        stress_test: {
            executor: 'ramping-vus',
            startVUs: 50,
            stages: [
                { duration: '30s', target: 200 },
                { duration: '1m', target: 300 },
                { duration: '30s', target: 0 }
            ],
            exec: 'createPurchase'
        },

        // 4. Concorrência de estoque
        stock_race_condition: {
            executor: 'constant-arrival-rate',
            rate: 100,
            timeUnit: '1s',
            duration: '20s',
            preAllocatedVUs: 100,
            exec: 'concurrentPurchase'
        },

        // 5. Soak test
        soak_test: {
            executor: 'constant-vus',
            vus: 20,
            duration: '2m',
            exec: 'createPurchase'
        }
    },

    thresholds: {

        http_req_failed: ['rate<0.05'],

        http_req_duration: ['p(95)<500'],

        checks: ['rate>0.95']
    }
};

const BASE_URL = 'http://localhost:8080';

export function healthCheck() {

    const res = http.get(
        `${BASE_URL}/actuator/health`
    );

    check(res, {
        'health status 200': (r) => r.status === 200
    });
}

export function createPurchase() {

    const payload = JSON.stringify({
        employeeName: `employee-${Math.random()}`,
        details: [
            {
                productId: '3146f8d0-d6a2-4a99-bdb5-bdcb8e168201',
                quantity: randomQuantity()
            }
        ]
    });

    const res = http.post(
        `${BASE_URL}/purchases`,
        payload,
        {
            headers: {
                'Content-Type': 'application/json'
            }
        }
    );

    check(res, {
        'purchase success': (r) =>
            r.status === 200 ||
            r.status === 201 ||
            r.status === 400
    });

}

export function concurrentPurchase() {

    const payload = JSON.stringify({
        employeeName: 'race-condition-user',
        details: [
            {
                productId: '3146f8d0-d6a2-4a99-bdb5-bdcb8e168201',
                quantity: 1
            }
        ]
    });

    const res = http.post(
        `${BASE_URL}/purchases`,
        payload,
        {
            headers: {
                'Content-Type': 'application/json'
            }
        }
    );

    check(res, {

        'purchase success or stock fail': (r) =>
            r.status === 200 ||
            r.status === 201 ||
            r.status === 400
    });

}

function randomQuantity() {
    return Math.floor(Math.random() * 5) + 1;
}