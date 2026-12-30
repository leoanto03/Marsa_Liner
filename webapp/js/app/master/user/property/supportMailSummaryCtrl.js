'use strict';
app.controller('supportMailSummaryCtrl', function($templateCache, $scope,
        $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce,
        $filter, $stateParams,validationService) {

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    

     var d = new Date();
     var year = d.getFullYear();
     var month = d.getMonth() + 1;
     if (month < 10) {
         month = "0" + month;
     }
     ;
     var day = d.getDate();
     var todayDate = day + "/" + month + "/" + year;
     
    
    
    
    $scope.supportMailSummary = {
            
           
            fromDate : '',
            toDate: '',
        
    }

    

   
    
   /*
    $scope.submit = function(supportMailSummaryForm,supportMailSummary) {
        
       
        $http.post('/app/supportMail/excelExport',
            $scope.supportMailSummary).success(function(data) {
            if (data == true) {
            $scope.fileUrl = data.filePath; 
            
            $scope.downloadFilePath = data.filePath.split("/");
            $scope.actualLength=$scope.downloadFilePath.length;
            $scope.fileLength=$scope.actualLength - 1;
            $scope.downloadFile = $scope.downloadFilePath[$scope.fileLength];
            console.log($scope.downloadFile)
            
            logger.logSuccess("Exported successfully!");
             $('#dailyExport').attr('href','filePath/'+$scope.downloadFile);
            $("#dailyExport").bind('click', function() {
           });
           $('#dailyExport').simulateClick('click');
           } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
       
    };
    */
    
    
    
    $scope.submit = function(supportMailSummaryForm,supportMailSummary){
        //if (new validationService().checkFormValidity($scope.supportMailForm)) {
            $http.post('app/supportMail/excelExport', $scope.supportMailSummary).success(function(result) {
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/SupportMailSummary.xlsx" download="SupportMailSummary.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');
    
         }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
                       $.fn.simulateClick = function() {   return this.each(function() {
                     if ('createEvent' in document) {
                         var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                         evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                          this.dispatchEvent(evt);
                      } else {
                         this.click(); // IE
                     }
                 });
             }
       /* }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.supportMailForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    }
    
    
    
    
    
    
    
    
    
    $scope.reset = function() {
        
        $scope.dailyVehicleReport.truckId='';
        $scope.dailyVehicleReport.fromDate= '';
        $scope.dailyVehicleReport.toDate= '';
        
    }
    
    
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc
                        .createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0,
                        0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    
    
    
    
    
});
