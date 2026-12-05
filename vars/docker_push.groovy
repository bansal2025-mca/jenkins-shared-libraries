def call(String Project, String ImageTag, String dockerhubuser){
  withCredentials([usernamePassword(
    credentialsId: 'dockerHubCred',
    passwordVariable: 'dockerHubPass',
    usernameVaribale: 'dockerHubuser'
  )]){
    sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
  }
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
}


// def call(String ImageName, String DockerHubUser){

//     withCredentials([usernamePassword(
//         credentialsId: 'docker-cred',
//         usernameVariable: 'DOCKER_USER',
//         passwordVariable: 'DOCKER_PASS'
//     )]) {

//         sh """
//             echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
//             docker push ${ImageName}
//         """

//     }
// }
