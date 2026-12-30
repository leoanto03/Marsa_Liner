'use strict';
app.controller('bunkerDueReportCtrl', function($scope, $rootScope, $http,$timeout, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    
    $scope.bunkerDue = {
            company : '',
            year : '',
            month : '',
        fileName :'',
     };
    $scope.companyList = [ {"id" : "C0001','C0028","text" : "ALL"},{"id" : "C0001","text" : "DUBAI"},{"id" : "C0028","text" : "SINGAPORE"},{"id" : "C0021","text" : "MALAYSIA"}];
    
    $scope.yearList = [ {"id" : "2016","text" : "2016"},{"id" : "2017","text" : "2017"},{"id" : "2018","text" : "2018"},{"id" : "2019","text" : "2019"}];
    
    $scope.monthList = [ {"id" : "1","text" : "JANUARY"},{"id" : "2","text" : "FEBRUARY"},{"id" : "3","text" : "MARCH"},
                           {"id" : "4","text" : "APRIL"},{"id" : "5","text" : "MAY"},{"id" : "6","text" : "JUNE"},
                           {"id" : "7","text" : "JULY"}, {"id" : "8","text" : "AUGUST"}, {"id" : "9","text" : "SEPTEMBER"}, 
                           {"id" : "10","text" : "OCTOBER"}, {"id" : "11","text" : "NOVEMBER"}, {"id" : "12","text" : "DECEMBER"}];
   
    
    $scope.getLastFiveyears = function(){
        
        debugger;
        
        var fiveYearList = [];
        var nxtYear = 0;
        for(var i=0;i<= 4;i++){
            debugger;
            var fiveYrObj={};
                
            fiveYrObj.id   =  ""+(new Date().getFullYear()-nxtYear);
            fiveYrObj.text =  ""+(new Date().getFullYear()-nxtYear);
            nxtYear++;
                
            fiveYearList.push(fiveYrObj);
        }
        $scope.yearList = fiveYearList;
    }
    
    
    
    $scope.getLastFiveyears();
    
    $scope.resetAll = function(){
        $('#company').find('.fa-remove').click();
        $('#year').find('.fa-remove').click();
        $('#month').find('.fa-remove').click();
    }
    
    
    $scope.exportData1 = function(bunkerDue) {
        debugger;
        
        if($scope.bunkerDue.company=="" &&   $scope.bunkerDue.company != null && $scope.bunkerDue.company !== undefined) {  
          logger.logError(" Select Company ! ");
      }else{
        $http.post('bunkerRequest/generateBunkerDueReportNew', bunkerDue).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                $scope.bunkerDue.filePath="filePath/"+data.fileName;
                $scope.bunkerDue.fileName=data.fileName;
                    $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      }
    }
    
    
    $scope.exportData = function(bunkerDue) {
        debugger;
        
        if($scope.bunkerDue.company=="" &&   $scope.bunkerDue.company != null && $scope.bunkerDue.company !== undefined) {  
          logger.logError(" Select Company ! ");
      }else{
        $http.post('bunkerRequest/generateBunkerDueReport', bunkerDue).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                $scope.bunkerDue.filePath="filePath/"+data.fileName;
                $scope.bunkerDue.fileName=data.fileName;
                    $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      }
    }
    
    $scope.exportDataForPaidSupplied = function(bunkerDue) {
        debugger;
        
        if($scope.bunkerDue.company=="" &&   $scope.bunkerDue.company != null && $scope.bunkerDue.company !== undefined) {  
          logger.logError(" Select Company ! ");
      }else{
        $http.post('bunkerRequest/generatePaidSuppliedReport', bunkerDue).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                $scope.bunkerDue.filePath="filePath/"+data.fileName;
                $scope.bunkerDue.fileName=data.fileName;
                    $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      }
    }
    
    
    $scope.sendmail= function(obj){
        if($scope.bunkerDue.company !="" &&   $scope.bunkerDue.company != null && $scope.bunkerDue.company !== undefined){
                       $http.post('bunkerRequest/sendBunekrDueMail',obj).success(function(response) {
               if(response.success ==  true){
                   logger.logSuccess(' Mail sent Successfully..!');
               }else{
                   logger.logError('No Records Found . Mail Not SEnt');
               }
            });
       }else{
           if($scope.bunkerDue.company=="") {
               logger.logError(" Select Company ! ");
        }
    }
    } 
    
   
});


$.fn.simulateClick = function() {
    return this.each(function() {
        if ('createEvent' in document) {
            var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
            evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
            this.dispatchEvent(evt);
        } else {
            this.click(); // IE
        }
    });
}
 