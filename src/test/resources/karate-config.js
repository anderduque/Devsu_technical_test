function fn() {
  return {
    apiBaseUrl: karate.properties['api.base.url'] || 'https://petstore.swagger.io/v2'
  };
}
