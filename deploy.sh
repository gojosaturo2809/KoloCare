#!/bin/bash

# ==============================
# CONFIGURATION
# ==============================


BUILD_DIR="target"
TOMCAT_WEBAPPS="/mnt/f/mISC/STUDY/tomcat/webapps"





# ==============================
# DEPLOY TO TOMCAT
# ==============================
echo "Déploiement dans Tomcat..."

cp -f $BUILD_DIR/dev.war $TOMCAT_WEBAPPS/

echo "Déploiement terminé. Redémarrez Tomcat si nécessaire."
