'use strict';

app.controller('tenderAddCtrl', function($scope,toaster, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
   
    
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.tendercalendar.tendercalendarList');
    };

    $scope.reset=function(){
        $scope.tenderCalendar=[];
       
    }

    $scope.isEdit = false;
    $scope.tenderCalendar = {
            tenderCalendarId : '',
            tenderContract : 'T',
            customer : '',
            startDate : '',
            endDate : '',
            revalidDate : '',
            contactPerson : '',
            emailAddress : '',
            remarks : '',

        }
    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
        
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.tenderCalendar;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/tenderCalendar/add';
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
                debugger;
              if(data){
                logger.logSuccess(" Added Successfully");
                $scope.cancel();
              }
              else{
                  logger.logError(" Already Exist!");
              }
            }).error(function(data) {
                logger.logSuccess("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       
        }
               
    };

});

app.controller('tenderEditCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {

    var path = $location.path();
    var splitPath = path.split("/");
    var selectedPortMasterId = splitPath[splitPath.length - 1];

    $scope.tenderCalendar = {
            tenderCalendarId : '',
            tenderContract : '',
            customer : '',
            startDate : '',
            endDate : '',
            revalidDate : '',
            contactPerson : '',
            emailAddress : '',
            remarks : '',
          

        }

   
    
    
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.tendercalendar.tendercalendarList');
    };

    $scope.isEdit = true;
        var url = 'app/tenderCalendar/getTenderCalendar?tenderCalendarId=' + selectedPortMasterId;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edittt666666666666666 data");        
                console.log(data);
                $scope.tenderCalendar   =  data.tenderCalendarBean;
               
                $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });
  
    
   
    $scope.reset = function() {
        $scope.tenderCalendar=[];
        var url = 'app/tenderCalendar/getTenderCalendar?tenderCalendarId=' + selectedPortMasterId;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edittt666666666666666 data");        
                console.log(data);
                $scope.tenderCalendar   =  data.tenderCalendarBean;
               
                $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.tenderCalendar;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/tenderCalendar/update';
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
            logger.logSuccess(" Updated Successfully");
            $scope.cancel();
        }).error(function(data) {
            logger.logSuccess("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
});

