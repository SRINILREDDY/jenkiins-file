def call () {
  sh 'docker compose up -d'
  sh 'docker compose ps -a'
}
