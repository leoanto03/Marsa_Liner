'use strict';
app.controller('offHireCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog, 
        utilsService,$state,sharedProperties,$window) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.hireList = [];
    $scope.itemsByPage = 150;
    
    $scope.hideonHire = false;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.showExcel = true;
    
    // ADDED BY SUNDAR FOR OFF HIRE REPORT
    
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.sectorList = [];
    $scope.stopBetweenList = [];

    $('#mnthYear').datetimepicker({
        format : "MMMM-YYYY",
        viewMode : "months",
    })

    $scope.offHire = {
        vesselId : '',
        voyageCode : '',
        sectorCode : '',
        stopVoyageFlag : '',
        fromDate : '',
        toDate : ''
    }

    $http.get('app/agencyTariffDetails/vessel').success(function(datas) {
        $scope.vesselList = datas.lAgencyTariffDetailBean;
    }).error(function(data) {

    });

    $scope.$watch('offHire.vesselId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {
            });
        }
    });

    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.sectorList = datas.commonUtilityBean;
    }).error(function(datas) {
    });

    $scope.stopBetweenList = [ {
        id : 'Y',
        text : 'YES'
    }, {
        id : 'N',
        text : 'NO'
    } ];

    $scope.exportOffHireExcel = function(offHire) {
        $scope.offHire.monthYear = $('#mnthYear').find(':text').val();
        var url = 'app/offHire/getOffHireExcelReport';
        $http.post(url, offHire).success(function(data) {
            if (data.success && data.message == "") {
                $("#OffhireExport").bind('click', function() {
                });
                $('#OffhireExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else if (data.message != ""){
                logger.logError(data.message);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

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

    $scope.reset = function() {
        $scope.offHire.vesselId = '';
        $scope.offHire.voyageCode = '';
        $scope.offHire.sectorCode = '';
        $scope.offHire.stopVoyageFlag = '';
        $scope.offHire.fromDate = '';
        $scope.offHire.toDate = '';
        $scope.offHire.mnthYears = '';
    }
    
    // END
    
   $scope.getList = function() {
       
        var url = 'app/offHire/offList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.offHireList)) {
                //forloop...time to ms split with time
				 for(var i =0;i<data.offHireList.length;i++){
                              var dateSplitted = data.offHireList[i].offHireFrom.split(" ");
                              var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                              var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                              console.log(dateSplitted +" : " +ms)
                              data.offHireList[i].offHireFrom1=ms;
                              
                          }
                          for(var i =0;i<data.offHireList.length;i++){
                              var dateSplitted = data.offHireList[i].offHireTo.split(" ");
                              var dateSplitted1 = dateSplitted[0].split("/").reverse().join("/");
                              var  ms = Date.parse(dateSplitted1+ " " +dateSplitted[1]);
                              console.log(dateSplitted +" : " +ms)
                              data.offHireList[i].offHireTo1=ms;
                              
                          }
                $scope.hireList = data.offHireList;
               // $scope.leadShortNameList = data.leadNames;
                sharedProperties.setObject($scope.emptyObject);
                console.log(data.offHireList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
     // ADDED BY MOAHEMD RIYAS FOR OFF HIRE LIST EXPORT (Status Download)
    
    $scope.excel = function(){
        var url = 'app/offHire/exportOffhireValues';
         $http.get(url).success(function(data) {
            if (data.success ) {
                $("#OffhireExport").bind('click', function() {
                });
                $('#OffhireExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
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
    
    // END
    
    $scope.add = function() {
        $state.go('app.operations.opsreports.offHire-add');
    };
    
    $scope.deleteoffHire = function(offHireId,index){
        ngDialog.openConfirm().then(function() { 
        var url='app/offHire/deleteOffHire?offHireId='+offHireId;
        $http.get(url).success(function(success){
            if(success){
                logger.logSuccess("Off Hire deleted successfully");
                //$scope.hireList.splice(index,1);
                $scope.refresh();
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };
    
    $scope.refresh = function() {
        $scope.getList();
    };
    
    $scope.editOffHire = function(objHireItem) {
        $location.url('/operations/opsreports/offHire/Add?offHireId='+objHireItem.offHireId);
    };
    
    $scope.viewRow = function(objHireItem,index){
        $state.go('app.operations.opsreports.offHire-view',({"offHireId":objHireItem.offHireId}));
    }
});

app.controller('offHireViewCtrl', function($scope,$stateParams, $rootScope, $http, $location, 
        logger,ngDialog, 
        utilsService,$state,sharedProperties,$window) {
    
    $scope.offHireData = {
            offHireId : ''
    };
     $scope.OffHire = {};
    $scope.offHireData = $stateParams;
    
    $scope.viewOffHire = function(){
    var url = 'app/offHire/viewDetailOffHire?offHireId=' +  $scope.offHireData.offHireId ;
    $http.get(url).success(function(data) {
        if (data.success == true && !utilsService.isUndefinedOrNull(data.offHireBean)) {
            console.log("view off hire");
            console.log(data.offHireBean);
            $scope.OffHire = data.offHireBean;
           // $scope.leadShortNameList = data.leadNames;
            /*if($scope.OffHire.vesselreturned == 'Y'){
                $scope.hideonHire = false;
                
                if($scope.OffHire.bunkerOnHireFromFo > 0.0 || $scope.OffHire.bunkerOnHireFromFoRate > 0.0 || $scope.OffHire.bunkerOnHireFromDo > 0.0 || $scope.OffHire.bunkerOnHireFromDoRate > 0.0){
                    $scope.hideonHire = true;
                }else{
                    $scope.hideonHire = false;
                }
                
               
            }else{
               
                $scope.hideonHire = true;
                $scope.OffHire.bunkerOnHireFromFo = 0.0;
                $scope.OffHire.bunkerOnHireFromFoRate = 0.0;
                $scope.OffHire.bunkerOnHireFromDo = 0.0;
                $scope.OffHire.bunkerOnHireFromDoRate = 0.0;
            }*/
            sharedProperties.setObject($scope.emptyObject);
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
   }
    
    $scope.viewOffHire();
    
    $scope.loadList = function(){
        $state.go('app.operations.opsreports.offHire');
    }
    
});
