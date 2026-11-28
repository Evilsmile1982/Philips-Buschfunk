
const CACHE_NAME = "philips-buschfunk-v1";

const FILES_TO_CACHE = [
  "./",
  "./index.html",
  "./login.html",
  "./manifest.json",
  "./app.js",
  "./app_icoon.png",
  "./titelbild.png",
  "./chef_in_der_halle.png",
  "./chef_ist_weg.png",
  "./kaffeepause.png",
  "./rauchpause.png",
  "./spiele.png"
];

self.addEventListener("install", event => {
  event.waitUntil(
    caches.open(CACHE_NAME).then(cache => {
      return cache.addAll(FILES_TO_CACHE);
    })
  );

  self.skipWaiting();
});

self.addEventListener("activate", event => {
  event.waitUntil(
    caches.keys().then(keys => {
      return Promise.all(
        keys
          .filter(key => key !== CACHE_NAME)
          .map(key => caches.delete(key))
      );
    })
  );

  self.clients.claim();
});

self.addEventListener("fetch", event => {
  if (event.request.method !== "GET") return;

  event.respondWith(
    fetch(event.request).catch(() => {
      return caches.match(event.request);
    })
  );
});
