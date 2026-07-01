#!/usr/bin/env bash

set -e

APP_NAME="cliente-legado"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_DIR="${PROJECT_DIR:-$SCRIPT_DIR}"

SERVER_TYPE="${SERVER_TYPE:-wildfly}"

TOMCAT_HOME="${TOMCAT_HOME:-$HOME/apps/tomcats/tomcat9}"
WILDFLY_HOME="${WILDFLY_HOME:-$HOME/apps/jbosses/wildfly26}"

cd "$PROJECT_DIR"

echo "Gerando WAR da aplicacao..."
mvn clean package

case "$SERVER_TYPE" in
    tomcat)
        echo "Realizando deploy no Tomcat..."

        "$TOMCAT_HOME/bin/shutdown.sh" || true

        rm -rf "$TOMCAT_HOME/webapps/$APP_NAME"
        rm -f "$TOMCAT_HOME/webapps/$APP_NAME.war"

        cp "$PROJECT_DIR/target/$APP_NAME.war" "$TOMCAT_HOME/webapps/"

        "$TOMCAT_HOME/bin/startup.sh"

        tail -n 80 "$TOMCAT_HOME/logs/catalina.out"
        ;;

    wildfly|jboss)
        echo "Realizando deploy no WildFly/JBoss..."

        DEPLOY_DIR="$WILDFLY_HOME/standalone/deployments"

        rm -f "$DEPLOY_DIR/$APP_NAME.war"
        rm -f "$DEPLOY_DIR/$APP_NAME.war.deployed"
        rm -f "$DEPLOY_DIR/$APP_NAME.war.failed"
        rm -f "$DEPLOY_DIR/$APP_NAME.war.isdeploying"
        rm -f "$DEPLOY_DIR/$APP_NAME.war.undeployed"

        cp "$PROJECT_DIR/target/$APP_NAME.war" "$DEPLOY_DIR/"

        tail -n 80 "$WILDFLY_HOME/standalone/log/server.log"
        ;;

    *)
        echo "Tipo de servidor invalido: $SERVER_TYPE"
        echo "Use SERVER_TYPE=tomcat ou SERVER_TYPE=wildfly"
        exit 1
        ;;
esac

echo "Deploy finalizado com sucesso."