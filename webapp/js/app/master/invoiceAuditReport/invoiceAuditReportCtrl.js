'use strict';
app.controller('invoiceAuditReportCtrl', function($scope, $rootScope,  $timeout,$http, sharedProperties,$location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
  
    /** ********Add,Edit and Delete******** */

    $scope.excelMaster = {
            voycode : '',
            customerCode:'',
            serviceCode:''
        }

    $scope.resetData = function()
    {
        $scope.excelMaster.voycode = "";
        $scope.excelMaster.customerCode = "";
        $scope.excelMaster.serviceCode = "";
    }
    
    $scope.getDropdownvalue = function() {
        $http.get('app/stackusageca/getVoyage').success(function(datas) {
            console.log(datas);
            $scope.voyageList = datas.voyageList;
           }).error(function(datas) {
        });
    }
    $scope.getDropdownvalue();
    
    $http.get('app/freightmanifest/mlo?voyage='+""+'&polList='+""+'&podList='+"").success(function(datas) {
        $scope.mloList = datas;
        }).error(function(data) {
        });
    
    
    $http.get('app/freightmanifest/service').success(function(data) {
        // alert("Service");
         console.log("sector");
         console.log(data);
         $scope.sectorList = data;
   //      $scope.freightManifest.sectorId = data[0].sectorName;
     }).error(function(data) {
     });
    
    $scope.getMloByPort = function() {
        $http.get('app/freightmanifest/mlo').success(function(datas) {
            $scope.mloList = datas;
            }).error(function(data) {
            });
    }

    $scope.exportExcel = function() {
       if($scope.excelMaster.voycode=="" && $scope.excelMaster.serviceCode=="" && $scope.excelMaster.customerCode=="") {  
          logger.logError(" Please select any one field ! ");
      }else{
        $http.post('app/stackusageca/InvoiceAuditExportExcel', $scope.excelMaster).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported Succesfully!");
                
                    $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
     }
    }
    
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

});

