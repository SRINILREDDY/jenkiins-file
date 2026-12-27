def call () {
  sh 'curl -fsS http://127.0.0.1:8080'
  sh 'curl -fsS http://127.0.0.1:8080/api/hello'
}
