  'use strict';

  app.controller('portAgencyList', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$window) {

        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;

        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.showEmptyLabel = false;
            $scope.offsetCount = 0;
            $scope.limitCount = 1000;
            $scope.rowCollection = [];
            $scope.vesselList = []; 

            var url = '/portagency/request/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;

            $http.get(url).success(function(data) {

                if (data.success == true && !utilsService.isUndefinedOrNull(data.lPortAndAgency)) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lPortAndAgency);
                    
                }

                if ($scope.rowCollection.length == 0) {
                    $scope.showEmptyLabel = true;

                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        };
        
        //del
      $scope.deleteRow = function(slNo, index) {
            //var deletePort = $window.confirm('Are you sure you want to delete?');
          ngDialog.openConfirm().then(function() {
           
                var myURL = 'portagency/request/deletePortAndAgency';
                $http({
                    url : myURL,
                    data : slNo,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                        console.log("tableData");
                        console.log(tableData);
                        $scope.rowCollection.splice(index, 1);
                        logger.logSuccess("Port Master Deleted Successfully");
                    } else {
                        logger.logSuccess("You Can't Delete this Record, Related Data Exist!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Port Master!");
                });
            //}
          });
        };
        
        $scope.editRow = function(slNo,index) {
        $location.path('port/portAgency/edit/'+slNo);

        };
         
        $scope.add = function() {
            console.log("inside add");
            $location.path('/port/portAgency/add');
        };
        $scope.getTranslationList();

    });

