/**
 * 
 *//**
 * 
 */'use strict';
app.controller('LabInvoiceConfirmationListCtrl', function($scope, $rootScope, $http, sharedProperties, $location, $stateParams, logger, $log, ngDialog, $state, $modal, utilsService, $window) {
    $scope.showExcel = true;
    $scope.hideUploadIcon = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.empexcel = [];

    $scope.add = function() {
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation.add');
    };

    $scope.getList = function() {

        var url = 'app/labInvoiceConf/list'
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
            console.log(data.objPortMaster);
            
           
            if (data.success == true) {
                console.log(data);
                $scope.rowCollection = data.dataList;
                $scope.empexcel = data.lLabInvoiceConfBeanExcel;
               
            }
        });
    };

    $scope.getList();
    /** ********Add,Edit and Delete******** */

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
        isEdit : false

    }

    $scope.downloadNewFile = function(id,path,filename) {
        $window.open(path+"/"+filename, 'MARSALINER', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }

  // remove to the real data holder
    $scope.deleteRow = function(bunkerCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/labInvoiceConf/delete';
            $http({
                url : myURL,
                data : bunkerCode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
				if (data.success == true) {
					logger.logSuccess(" Deleted Successfully");
					$scope.getList();
				} else if (data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };   

    $scope.excel=function(){
        console.log("rowCollection");
        console.log($scope.excelBean);
              var objWholeData = {
                 'lLabInvoiceConfBeanExcel'  :  $scope.empexcel              
                                };  
                              $http.post('app/labInvoiceConf/exportBunkerValues', objWholeData).success(function(data) {
                             $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/LabInvoiceConfirmation.xlsx" download="LabInvoiceConfirmation.xlsx"></a>');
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

                              
              
          }
    
    
    /*$scope.excel = function(){
       var url = 'app/labInvoiceConf/exportBunkerValues';
        $http.get(url).success(function(data) {
           if (data.success ) {
               $("#BRExport").bind('click', function() {
               });
               $('#BRExport').simulateClick('click');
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
    }*/

    // Redirecting Page

    $scope.EditRow = function(bunkerCode) {
        //sharedProperties.setObject(bunkerCode);
        //$state.go("app.commercial.bunkerLab.labInvoiceConfirmation.edit");
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation.edit',{bunkerCode:bunkerCode})
//        $location.path('/labInvoice/edit/' + bunkerCode);
    };

    
    $scope.view = function(bunkerCode) {
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation.view',{bunkerCode:bunkerCode});
//        $location.path('/labInvoice/view/' + bunkerCode);
    };
    
    

});

