FROM harbor-ioscar.cbf.com/cbf/jdk:8_v2
WORKDIR /data
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime
ADD ./target/*.jar  ./app.jar
ENTRYPOINT java -jar app.jar
