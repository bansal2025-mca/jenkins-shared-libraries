def call(String ProjectName, String ImageTag, String DockerHubUser){
  // sh "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ."
  sh "docker build -t bansal90/${ProjectName}:${ImageTag} ."
}
