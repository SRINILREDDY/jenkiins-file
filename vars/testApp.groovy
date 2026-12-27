def call () {
  sh 'curl -v http://127.0.0.1:8080'
  sh 'curl -v http://127.0.0.1:8080/api/hello'
}
