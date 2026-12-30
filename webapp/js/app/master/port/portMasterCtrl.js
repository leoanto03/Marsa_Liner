'use strict';
app.controller('portMasterCtrl', function($scope, $rootScope, $http, sharedProperties,$location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;

    $scope.add = function() {
        $state.go('app.master.port.portMaster.add');
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.portmasterexcel = [];
        $scope.rowCollection = [];

        var url = 'app/portMaster/list?from=' + $scope.from + '&to=' + $scope.to;
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
    console.log(data.objPortMaster);
            if (data.success == true) {
                $scope.portmasterexcel = data.objPortMasterExcel;
                $scope.rowCollection = $scope.rowCollection.concat(data.objPortMaster);
                console.log($scope.rowCollection.concat(data.objPortMaster));
            }
        });
    };

    $scope.getTranslationList();
    /** ********Add,Edit and Delete******** */

    $scope.portMaster = {
            portCode : '',
            portName : '',
            countryId : '',
            countryName : '',
            portDesc : '',
            portEmail : '',
            portStatus : '',
            docksId : '',
            portType: '',
            berthId : '',
            rtg : '',
            qgc : '',
            rmqc : '',
            websiteAddress : '',
            rmgc : '',
            noOfCranes : '',
            referPoints : '',
            icd : '',
            reachStack : '',
            emptyHandlers : '',
            portIsoCode : '',
            transFreeDays : '',
            isEdit : false

        }

    
    
    
    // remove to the real data holder
    $scope.deleteRow = function(portCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portMaster/deletePortMaster';
            $http({
                url : myURL,
                data : portCode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    $scope.displayedCollection.splice(index, 1);
                    logger.logSuccess("Port Master Deleted Successfully");
                } else
                    logger.logError("You Can't Delete this Record, Related Data Exist");
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    
    };
    

    $scope.excel=function(){

              var objWholeData = {
              'objPortMasterExcel'  :$scope.portmasterexcel,
                      
                                };  
              
              console.log("data");
              console.log(objWholeData);
                              $http.post("app/portMaster/generateExcel",objWholeData).success(function(response) {
                 
                                      $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortMaster.xlsx" download="PortMaster.xlsx"></a>');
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
    
    //Redirecting Page
    
    $scope.EditRow = function(objPortMasterId, index) {
        $location.path('port/portMaster/Edit/' + objPortMasterId);
    };

    
    $scope.view = function(objPortMasterItem ) {
        sharedProperties.setObject(objPortMasterItem );
        $state.go('app.master.port.portMaster.view');

    }
    
     $scope.syncVoyage = function(portCode, index) {
		var url = 'app/gfsIntegration/portSync?portcode=' + portCode;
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
