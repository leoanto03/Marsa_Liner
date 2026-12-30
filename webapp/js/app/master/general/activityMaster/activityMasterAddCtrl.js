'use strict';

app.controller('activityMasterAddCtrl', function($scope,toaster, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
    $scope.applicablefor = ['Owned - MARSALINER','Owned-Chartered out','Chartered - MARSALINER','Chartered - JV','Third Party','Owners - ThirdParty'];
    $scope.activityFlag="Y";
   
    $scope.isEdit = false;
    $scope.cancel = function() {
        $location.path("general/activitymaster");
    };

   $scope.reset = function() {
    $scope.activityMaster = {
        activityCode : '',
        activityName : '',
        activityShortCode : '',
        activityFlag : 'Y',
        applicablefor : ''
    };

    $scope.applicablefor = [
        'Owned - MARSALINER',
        'Owned-Chartered out',
        'Chartered - MARSALINER',
        'Chartered - JV',
        'Third Party',
        'Owners - ThirdParty'
    ];
};


    $scope.activityMaster = {
            activityCode : '',
            activityName : '',
           activityShortCode : '',
            activityFlag : 'Y',
            applicablefor : 'Owned - MARSALINER'
        }
    
    
    $scope.onSubmit = function(activityMasterForm,activityMasterData) {
        debugger;
        if (new validationService().checkFormValidity($scope.activityMasterForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.activityMasterForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    $scope.save = function(ActivityMasterForm,activityMaster) {
            var SaveData = $scope.activityMaster;
            console.log("Save Detail");
            console.log(SaveData);
            var myURL = 'app/activityMaster/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                logger.logSuccess("Activity Added Successfully");
                $state.go('app.master.general.activitymaster-list');
            }).error(function(data) {
                logger.logError("Activity Code or Activity Name Already Exist!");
            });
              
    };

});

app.controller('activityMasterEditCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
debugger;
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedactivityMasterId = splitPath[splitPath.length - 1];
    debugger;
    $scope.activityMaster = {
        activityCode : '',
        activityName : '',
        activityShortCode : '',
        activityFlag : '',
        applicablefor : '',
        isEdit : true,
        edit : true
        }
$scope.reset1 = function() {
    $scope.activityMaster = {
        activityCode : '',
        activityName : '',
        activityShortCode : '',
        activityFlag : '',
        applicablefor : '',
        isEdit : true,
        edit : true
    };

    $scope.applicablefor = [
        'Owned - MARSALINER',
        'Owned-Chartered out',
        'Chartered - MARSALINER',
        'Chartered - JV',
        'Third Party',
        'Owners - ThirdParty'
    ];
};


    $scope.cancel1 = function() {
        $state.go('app.master.general.activitymaster-list');
    };
    $scope.applicablefor = ['Owned - MARSALINER','Owned-Chartered out','Chartered - MARSALINER','Chartered - JV','Third Party','Owners - ThirdParty'];
    $scope.isEdit = true;
    $scope.edit = true;
    

    $scope.getFetchData = function() {
        debugger;
        var url = 'app/activityMaster/getactivityMasterInfo?activityNumber=' + selectedactivityMasterId;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log(data);
                $scope.activityMaster.activityCode=data.activityCode;
                $scope.activityMaster.activityName = data.activityName;
                $scope.activityMaster.activityShortCode = data.activityShortCode;
                $scope.activityMaster.activityFlag = data.activityFlag;
                $scope.activityMaster.applicablefor = data.applicablefor;
                $scope.activityMaster.isEdit = data.isEdit;
                
                $scope.edit = true;
            }
        });
    }
    $scope.getFetchData();
    $scope.cancel = function() {
        $state.go('app.master.general.activitymaster-list');

    };
    $scope.reset = function() {
        $scope.activityCode ="";
        $scope.activityName ="";
        $scope.activityShortCode ="";
        $scope.activityFlag ="";
        $scope.applicablefor ="";

    };
    $scope.update = function(ActivityMasterForm,activityMaster) {
     //   if (new validationService().checkFormValidity($scope.ActivityMasterForm)) {
        var updateData = $scope.activityMaster;
        
        
        var myURL = 'app/activityMaster/update';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            logger.logSuccess("Activity Updated Successfully");
            $state.go('app.master.general.activitymaster-list');
        }).error(function(data) {
            logger.logError("Exception in Activity Master!");
        });
        /* }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.ActivityMasterForm.$validationSummary), 555000, 'trustedHtml');
                       }*/

    };
});
