import http from 'k6/http';
import { check } from 'k6';


const BASE_URL = 'http://localhost:8080';

export default function () {

const payload = JSON.stringify({
        employeeName: `employee-${Math.random()}`,
        details: [
            {
                productId: '8a1207b6-81b0-4e15-be4e-3b9f5fa36d85',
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

    console.log(`status=${res.status}`);
    console.log(`body=${res.body}`);

}

function randomQuantity() {
    return Math.floor(Math.random() * 5) + 1;
}