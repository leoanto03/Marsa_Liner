'use strict';
app.controller('ProjectDeclarationEditCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {
  

    
    //Cancel
    $scope.cancel = function() {
        $location.path("/general/projectdeclaration");
    };
    
  $scope.ProjectDeclarationData = {
            
            projectcode : '',
            projectname : '',
            acctheadcode:'',
            acctheadname:'',
            edit:false
        };  

  $scope.submit = function(ProjectDeclarationForm) {
      $validationProvider.validate(ProjectDeclarationForm).success($scope.success).error($scope.error);
  };
    // Injector
    var $validationProvider = $injector.get('$validation');
    
    // Callback method
    $scope.success = function(message) {
       $scope.update();
    };



    var projectcode=$location.search().projectcode;
        var myURL = 'app/projectdeclaration/edit';
         $http({
            url : myURL,
             data : projectcode,
             method : 'post',
             dataType : 'json',
             headers : {
                 'Accept' : 'application/json',
                 'Content-Type' : 'application/json'
             }
        }).success(function(result) {
            console.log("result******************************************");
            console.log(result);
            $scope.ProjectDeclarationData.projectcode=result.projectcode;
            $scope.ProjectDeclarationData.projectname = result.projectname;
            $scope.ProjectDeclarationData.objective = result.objective;
            $scope.ProjectDeclarationData.projectcoordination=result.projectcoordination;
            $scope.ProjectDeclarationData.acctheadcode=result.acctheadcode;
            $scope.ProjectDeclarationData.edit = result.edit;
        }).error(function(data) {            
        });
                
     //Update      
      $scope.update=function(ProjectDeclarationForm,ProjectDeclarationData)
      {
          if (new validationService().checkFormValidity($scope.ProjectDeclarationForm)) {         
               var updateRowData = ProjectDeclarationData;
               console.log("updateRowData******************************************");
               console.log(updateRowData);
               $http.post('app/projectdeclaration/update', ProjectDeclarationData).success(function(result) {
                   if (result) {
                       logger.logSuccess("Updated successfully!");
                       $location.path("/general/projectdeclaration");
                   } else {
                       logger.logError("Project Code Already Exist!");
                   }
               }).error(function(data) {
                   console.log("data" + data);
               });         
           } 
          else{
              toaster.pop('error', "Please fill the required fields", 
                      logger.getErrorHtmlNew($scope.ProjectDeclarationForm.$validationSummary), 5000, 'trustedHtml');
                         }       
      };
      
      /* Fetching Drop Down */
      $scope.getDropdownvalue = function() {
          $http.get('app/projectdeclaration/getacctheadname').success(function(datas) {
              console.log("datas********************************");
              console.log(datas);
              var tempList = [];
         for (var i = 0; i < datas.length; i++) {         
             tempList.push({
                id: datas[i].acctheadcode, 
                text:  datas[i].acctheadname
            });
         }
         $scope.acctheadList=tempList;
     
         }).error(function(data) {

          });
            
      }
      $scope.getDropdownvalue();
            
 
         
});