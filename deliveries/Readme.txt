Steps to create a flight simulation to the ESMA RPAS DC test environment
========================================================================
- In /config/application.properties set the property mission.folder to the desired location
- In /config/application.properties set the property mission to the desired existing flight mission. there should be a folder
  with the same name in the mission.folder
- The final outcome should be a the <<mission_folder>>/<<session_id_folder>>/*.csv
- Inside place the csv files as they are downloaded from https://acs-emsa.appspot.com/sessions/exh#/session/
- Go to https://rpas-qo.cls.fr and login
- Create a new mission of type emission measurement
- Set the mission's status to Ongoing
- Start the application