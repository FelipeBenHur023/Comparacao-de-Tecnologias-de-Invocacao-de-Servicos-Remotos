import http from 'k6/http';
import { check, sleep } from 'k6';

export let options = {
    stages: [
        { duration: "10s", target: 10 },   // sobe para 10 usuários
        { duration: "20s", target: 50 },   // sobe para 50
        { duration: "20s", target: 100 },  // stress test
        { duration: "10s", target: 0 }     // encerra
    ]
};

// ENDPOINTS — ajuste caso necessário
const REST_BASE = "http://localhost:8080";         // API REST
const GQL_BASE = "http://localhost:4000/graphql";  // API GraphQL

// CONSULTA GRAPHQL — listar usuários
const QUERY_USERS = JSON.stringify({
    query: `{ users { id name email } }`
});

// CONSULTA GRAPHQL — listar músicas
const QUERY_SONGS = JSON.stringify({
    query: `{ songs { id title artist } }`
});

// CONSULTA GRAPHQL — playlists de um usuário (id=1)
const QUERY_PLAYLISTS = JSON.stringify({
    query: `{ playlistsByUser(id: 1) { id name } }`
});

export default function () {

    // -------------------------
    // TESTES REST
    // -------------------------

    let restUsers = http.get(`${REST_BASE}/users`);
    check(restUsers, { "REST /users OK": r => r.status === 200 });

    let restSongs = http.get(`${REST_BASE}/songs`);
    check(restSongs, { "REST /songs OK": r => r.status === 200 });


    // -------------------------
    // TESTES GRAPHQL
    // -------------------------

    let gqlUsers = http.post(GQL_BASE, QUERY_USERS, {
        headers: { "Content-Type": "application/json" }
    });
    check(gqlUsers, { "GraphQL users OK": r => r.status === 200 });

    let gqlSongs = http.post(GQL_BASE, QUERY_SONGS, {
        headers: { "Content-Type": "application/json" }
    });
    check(gqlSongs, { "GraphQL songs OK": r => r.status === 200 });

    let gqlPlaylists = http.post(GQL_BASE, QUERY_PLAYLISTS, {
        headers: { "Content-Type": "application/json" }
    });
    check(gqlPlaylists, { "GraphQL playlists OK": r => r.status === 200 });

    // Aguarda 1s antes da próxima iteração (boa prática)
    sleep(1);
}
