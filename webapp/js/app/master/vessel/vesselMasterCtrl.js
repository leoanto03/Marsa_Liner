'use strict';
app.controller('vesselMasterCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    // alert("dasdasdadadasd");
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.excelBean = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;

    
    $scope.getList = function() {
        var url = 'app/vesselMaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            
            
            console.log("vessel master data");
            $scope.excelBean = data.lVesselMasterBeanExcel;
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lVesselMasterBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lVesselMasterBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    /** ********Add,Edit and Delete******** */
    $scope.add = function() {
        console.log("inside add");
        $state.go('app.master.vessel.master-add');
    };

    $scope.refresh = function() {
        $scope.getList();
    };
    

    // Redirecting Page For Edit Functionality
    $scope.editRow = function(vesselCode, vesAppId) {
        $location.url('/vessel/master/edit?vesselCode=' + vesselCode + '&vesAppId=' + vesAppId);
    };


    // remove to the real data holder
    $scope.deleteRow = function(vesselCode,vesAppId, index) {
        ngDialog.openConfirm().then(function() {
            var url = 'app/vesselMaster/delete?vesselCode=' + vesselCode + '&vesAppId=' + vesAppId;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.displayedCollection.splice(index, 1);
                    logger.logSuccess("Vessel master deleted successfully");
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logGeneric(data.message, data.type);
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    
    $scope.excel=function(){
  console.log("rowCollection");
  console.log($scope.excelBean);
        var objWholeData = {
        'lVesselMasterBeanExcel'  : $scope.excelBean,
                
                          };  
                        $http.post("app/vesselMaster/generateExcel",objWholeData).success(function(response) {
                           
                
                            
                                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/VesselMaster.xlsx" download="VesselMaster.xlsx"></a>');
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
    
    $scope.view = function(vesselCode, vesAppId) {
       
        $location.url('/vessel/master/view?vesselCode=' + vesselCode + '&vesAppId=' + vesAppId);
    };
    
    $scope.syncVessel = function(vesselCode, index) {
		var url = 'app/gfsIntegration/vesselMasterSync?vesselcode=' + vesselCode;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};
    
  

});

