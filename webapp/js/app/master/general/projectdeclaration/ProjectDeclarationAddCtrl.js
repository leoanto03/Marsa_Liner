'use strict';
app.controller('ProjectDeclarationAddCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,validationService,toaster) {
    
    $scope.ProjectDeclarationData = {
            
            projectcode : '',
            projectname : '',
            acctheadcode:'',
            acctheadname:'',
            edit:false
        };
    
    //Cancel
    $scope.cancel = function() {
        $location.path("/general/projectdeclaration");
    };
     
    
    $scope.save = function(ProjectDeclarationForm,ProjectDeclarationData) {
        $scope.ProjectDeclarationResultData = { 
                projectdeclarationBean : ''
        }       

       
        $scope.ProjectDeclarationResultData.projectdeclarationBean = $scope.ProjectDeclarationData;
        if (new validationService().checkFormValidity($scope.ProjectDeclarationForm)) {
 
       $http.post('app/projectdeclaration/add', $scope.ProjectDeclarationResultData).success(function(result) {
            if (result) {
                logger.logSuccess("Saved successfully!");
                $location.path('/general/projectdeclaration');
            } else {
                logger.logError("Asset Code Already Exist!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    } else{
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