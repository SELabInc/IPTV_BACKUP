# how to use
usage()
{
        echo "$0 -p SPRING_PROFILES_ACTIVE[,dev,...] -d"
        echo "<options>"
        echo "    -p SPRING_PROFILES_ACTIVE[,dev,...]:"
        echo "           : Spring boot prop profile in properties file"
        echo "             ex) dev, prod."
        echo "    -d     : active remote debugger (port 5005)"
        echo "    -h     : Show this message."
        exit 1
}
# end of how to use

# init
SPRING_PROFILES_ACTIVE="dev"

while getopts p:dh opts; do
        case $opts in
        p) SPRING_PROFILES_ACTIVE=$OPTARG
                ;;
        d) ACTIVE_DEBUGGER="true"
                ;;
        h) usage
                ;;
        \?) usage
                ;;
        esac
done
# end of init

if [ "$ACTIVE_DEBUGGER" = "true" ]
then
  docker build . -f Dockerfile.debug -t webexample

  docker rm -f webexample

  docker run -d --restart unless-stopped \
    -e SPRING_PROFILES_ACTIVE=$SPRING_PROFILES_ACTIVE \
    -e TZ=Asia/Seoul \
    --name webexample \
    -p 11000:11000 \
    -p 5005:5005 \
    -v /docker_data/webexample:/webexample \
    webexample
else
  docker build . -t webexample

  docker rm -f webexample

  docker run -d --restart unless-stopped \
    -e SPRING_PROFILES_ACTIVE=$SPRING_PROFILES_ACTIVE \
    -e TZ=Asia/Seoul \
    --name webexample -p 11000:11000 \
    -v /docker_data/webexample:/webexample \
    webexample
fi