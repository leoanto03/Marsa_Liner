'use strict';

app.controller('nextassetvaluationlistCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope) {
        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollectionAppreciation = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        
        $scope.assetApprDetail= {
                assetValId : '',
                assetName : '',
                valType : '',
                currValue : '',
                afterValuation : '',
                startDate : '',
                endDate : ''                
            }
        
        $scope.chkAllDep = false;
        $scope.checkAllDepreciation = function(rowCollectionAppreciation, checkBox) {
            if (checkBox) {
                $scope.chkAllDep = true;
            } else {
                $scope.chkAllDep = false;
            }
            angular.forEach($scope.rowCollectionAppreciation, function(value, key) {
                value.select = $scope.chkAllDep;
            });
        };

        $scope.save = function(rowCollectionAppreciation) {           
            $http.post('asset/valuation/saveasset', rowCollectionAppreciation).success(function(response) {
                if (response.success == true) {
                    logger.logSuccess("Saved Successfully");
                    $state.go('app.finance.asset.assetvaluation.list');
                } else {
                    logger.logSuccess("Unable to Save the records.");
                }
            });
        }
        
        $scope.exportfile = function(rowCollectionAppreciation) { 
            $http.post('asset/valuation/getexportexcel').success(function(response){
                console.log(response);
                if (response.success) {
             
                    $scope.filePath = response.filePath;
                   
                    $("#sPdfExport").attr( "href",  $scope.filePath );     
            $("#sPdfExport").bind('click', function() {

            });
            $('#sPdfExport').simulateClick('click');
            logger.logSuccess("Exported Succesfully!");
            }else{
                logger.logError("Failed to export");
            }
        });
        }
        
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click();
                }
            });
        } 
        
        $scope.cancel = function() {           
            $state.go('app.finance.asset.assetvaluation.list');
        }

        $scope.getList = function() {
            $http.get("asset/valuation/getAssetList").success(function(response) {
                $scope.rowCollectionAppreciation = response.valuationList;
            });
        }
        $scope.getList();

        

    });

