'use strict';
app.controller('spcaErrorReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, $state, $stateParams, $q) {

    $scope.spcaErrorReport = {
        id : '',
        text : '',
        vesselName : '',
        vesselCode : '',
        voyageNo : '',
        reportType : '',
        errorMsg : '',
        inActiveVesselCode : '',
        inActiveVesselName : ''

    };
    $scope.rowCollection = [];
    // Add
    $scope.add = function() {
        $state.go('app.commercial.spca.vesselinformation.add', {
            isedit : false
        });
    };
    $scope.edit = function(vesselInfoId) {
        $state.go('app.commercial.spca.vesselinformation.edit', {
            vesselInfoId : vesselInfoId,
            isedit : true
        });
    };
    
    $scope.getVessel = function() {
        $http.get('app/spcareport/getVessel').success(function(data) {
            $scope.vesselList = data;
        }).error(function(data) {
        });
    }
    $scope.getVessel();

    $scope.$watch('spcaErrorReport.vesselCode', function(newValue, oldValue) {
        $scope.voyageList = [];
        $scope.spcaErrorReport.inActiveVesselCode = '';
        if (newValue != '') {
            $scope.getVoyage($scope.spcaErrorReport.vesselCode);
        } else {
            $scope.spcaErrorReport.voyageNo = '';
        }
    });

    $scope.getVoyage = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
            $scope.voyageList = data;
        }).error(function(data) {
        });
    };

   
    $scope.onSearch = function(ramya) {
        $scope.rowCollection = [];
        if (($scope.spcaErrorReport.vesselCode == null || $scope.spcaErrorReport.vesselCode == "") && ($scope.spcaErrorReport.inActiveVesselCode == null || $scope.spcaErrorReport.inActiveVesselCode == '')) {
            logger.logError("Select Vessel ");
        } else if ($scope.spcaErrorReport.voyageNo == null || $scope.spcaErrorReport.voyageNo == "") {
            logger.logError("Select Voyage ");
        } else {
            var voyage = $scope.spcaErrorReport.voyageNo;
            $http.post('app/spcareport/searchForError?vessel=' + $scope.spcaErrorReport.vesselCode + '&voyage=' + $scope.spcaErrorReport.voyageNo).success(function(datas) {
                if (datas.success == true) {
                    $scope.pushTranslationListUtil(datas.lSpcaReportBeanDtl);
                } else {
                    $scope.showEmptyLabel = true;
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
            });
        }

    };
    
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data);
        }
    };
        
    $scope.editRowBtn = function(objSpcaErrorReport) {
        if(objSpcaErrorReport.reportType == 'Arr')
            $location.url('/spcareport/addArr?ArrId=' + objSpcaErrorReport.id  );
        else
            $location.url('/spcareport/addDept?DeptId=' + objSpcaErrorReport.id  );
    }
    
    $scope.deleteRow = function(id, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/spcaErrorReport/delete';
            $http({
                url : myURL,
                data : id,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete !");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete !");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.addData = function() {
        $location.path("/spcareport/add");
    };

    $scope.addArrData = function() {
        $location.path("/spcareport/add");
    };

    $scope.addDeptData = function() {
        $location.path("/spcareport/add");
    };
  

});







