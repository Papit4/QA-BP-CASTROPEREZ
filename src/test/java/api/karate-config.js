function fn() {
  var config = {
    baseUrl: 'https://petstore.swagger.io/v2'
  };
  // Esto obliga a Karate a imprimir las peticiones y respuestas en la consola
  karate.configure('logPrettyRequest', true);
  karate.configure('logPrettyResponse', true);
  return config;
}