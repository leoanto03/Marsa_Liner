'use strict';

app.controller('vesselRequestCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, $filter, $window, $stateParams, $state, sharedProperties) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.showEmptyLabel = false;

    $scope.add = function() {
        $state.go('app.operations.vesselrequest.add');
    };

    $scope.editRow = function(requestId, status) {
        $state.go('app.operations.vesselrequest.edit', {
            requestId : requestId,
            status : status
        });
    };

    $scope.getObjectHistory = function(id) {
        var mParams = [ {
            "name" : "object.requestId",
            "value" : id
        } ];
        var lHeaderName = [ 'Period', 'Hire Rate Expectation ', 'Delivery Port', 'Remarks', 'Port Rotation', 'Nominal Tues', 'Effective Tues', 'Re Delivery Port', 'Lay Can', ];
        var lHeaderValue = [ 'period', 'hireRateExpectation', 'deliveryPort', 'remarks', 'portRotation', 'nominalTues', 'effectiveTues', 'reDeliveryPort', 'layCan' ];
        $scope.openObjHistoryModal("VESSEL_REQUEST", mParams, lHeaderName, lHeaderValue);
    };

    $scope.getVesselRequestListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/vesselrequest/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushVesselRequestListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushVesselRequestListUtil = function(data) {
        console.log(data);
        if (utilsService.isUndefinedOrNull(data.lvesselRequestBean)) {

            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lvesselRequestBean);
            sharedProperties.setObject($scope.emptyObject);
            for (var i = 0; i < $scope.rowCollection.length; i++) {
                var statusCode = $scope.rowCollection[i].status;
                if (statusCode == "D") {
                    $scope.rowCollection[i].statusText = "Draft";
                } else if (statusCode == "RA") {
                    $scope.rowCollection[i].statusText = "Request For Approval";
                } else if (statusCode == "A") {
                    $scope.rowCollection[i].statusText = "Approved";
                }
            }
        }
    };

    $scope.getVesselRequestList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getVesselRequestListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getVesselRequestList();

    /**
     * Delete Row
     */
    $scope.deleteRow = function(requestId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/vesselrequest/deleteVesselRequest?requestId=' + requestId;
            $http.get(myURL).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Vessel Request!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});

app.controller('vesselRequestAddCtrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $filter, $window, $stateParams,
        $state, sharedProperties, toaster, validationService,$controller) {

    $scope.sectorList = [];
    $scope.portList = [];

    $scope.getSectorList = function() {
        $http.get('app/vesselrequest/getVesselRequest?requestId=0').success(function(datas) {
            $scope.sectorList = datas.lVesselSectorBean;
        }).error(function(data) {
        });
    };

    $scope.getSectorList();

    $scope.vesselRequestobj = {
        sectorSlNo : 0,
        sectorCode : '',
        sectorName : '',
        period : '',
        hireRateExpectation : '',
        deliveryPort : '',
        reDeliveryPort : '',
        remarks : '',
        laycan : '',
        portRotation : '',
        nominalTues : 0,
        effectiveTues : 0,
        status : ''
    };

    $scope.isEdit = false;
    $scope.isDraft = true;
    $scope.draft = true;
    $scope.requestApproval = false;
    $scope.approved = false;
    $scope.showSave = true;
    $scope.showSubmit = true;
    $scope.textSave = "Draft";
    $scope.textSubmit = "Request For Approval";

    $scope.getPortRotation = function(sectorCode) {
        for (var index = 0; index < $scope.sectorList.length; index++) {
            if ($scope.sectorList[index].sectorCode == sectorCode) {
                $scope.vesselRequestobj.portRotation = $scope.sectorList[index].portRotation;
            }
        }
    };
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.portList = datas;
        $scope.reportList = datas;
        }).error(function(datas) {
    });

    $scope.cancel = function() {
        $state.go('app.operations.vesselrequest.list');
    };

   /* $scope.$validationOptions = {
        isolatedScope : $scope
    };*/

    $scope.validate = function() {
        if (new validationService().checkFormValidity($scope.vesselRequestAddForm)) {
            return true;
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselRequestAddForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };

    $scope.addVesselRequest = function(status) {
        $scope.vesselRequestobj.status = status;
        $http.post('app/vesselrequest/addVesselRequest', $scope.vesselRequestobj).success(function(result) {
            if (result == true) {
                logger.logSuccess("Saved successfully!");
                $state.go('app.operations.vesselrequest.list');
            } else {
                logger.logError("Not Saved!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };

    $scope.save = function() {
        if ($scope.validate()) {
            $scope.addVesselRequest("D");
        }
    };

    $scope.submit = function() {
        if ($scope.validate()) {
            $scope.addVesselRequest("RA");
        }
    };
    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

app.controller('vesselRequestEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, $window, $stateParams, $state, sharedProperties, validationService, toaster) {

    var requestId = $stateParams.requestId;
    var status = $stateParams.status;
    $scope.showSave = true;
    $scope.showSubmit = true;
    $scope.isEdit = true;
    $scope.draft = false;
    if (status == "D") {
        $scope.draft = true;
        $scope.requestApproval = false;
        $scope.approved = false;
        $scope.textSave = "Update";
        $scope.textSubmit = "Request For Approval";
    } else if (status == "RA") {
        $scope.draft = false;
        $scope.requestApproval = true;
        $scope.approved = false;
        $scope.textSave = "Update";
        $scope.textSubmit = "Approve";
    } else if (status == "A") {
        $scope.draft = false;
        $scope.requestApproval = false;
        $scope.approved = true;
        $scope.showSave = false;
        $scope.showSubmit = false;
    }

    $scope.sectorList = [];
    $scope.portList = [];
    $scope.vesselRequestobj = {
        serviceId : '',
        serviceCode : '',
        serviceName : '',
        periodFrom : '',
        capacity : '',
        portName : '',
        periodTo : '',
        comments : '',
        vesselId : '',
        vesselName : '',
        approveFrom : '',
        charterHireFrom : '',
        approveTo : '',
        charterHireTo : '',
        approvedCapacity : '',
        status : ''
    };

    $scope.cancel = function() {
        $state.go('app.operations.vesselrequest.list');
    };
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.portList = datas;
        $scope.reportList = datas;
        }).error(function(datas) {
    });

    $scope.getData = function(serviceId) {
        var url = 'app/vesselrequest/getVesselRequest?requestId=' + requestId;
        $http.get(url).success(function(datas) {
            $scope.vesselRequestobj = datas.vesselRequestBean;
            $scope.sectorList = datas.lSelectivityBean;
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getData(requestId);

   /* $scope.$validationOptions = {
        isolatedScope : $scope
    };
*/
    $scope.validate = function() {
        if (new validationService().checkFormValidity($scope.vesselRequestAddForm)) {
            return true;
        } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselRequestAddForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }
    };

    $scope.updateDraft = function() {
        $http.post('app/vesselrequest/updateDraft', $scope.vesselRequestobj).success(function(result) {
            if (result == true) {
                logger.logSuccess("Draft Updated successfully!");
                $state.go('app.operations.vesselrequest.list');
            } else {
                logger.logError("Not Updated!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };

    $scope.updateRequestApprove = function() {
        $http.post('app/vesselrequest/updateRequestApproval', $scope.vesselRequestobj).success(function(result) {
            if (result == true) {
                logger.logSuccess("Updated successfully!");
                $state.go('app.operations.vesselrequest.list');
            } else {
                logger.logError("Not Updated!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };

    $scope.updateApproved = function() {
        $http.post('app/vesselrequest/approved', $scope.vesselRequestobj).success(function(result) {
            if (result == true) {
                logger.logSuccess("Updated successfully!");
                $state.go('app.operations.vesselrequest.list');
            } else {
                logger.logError("Not Updated!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };

    $scope.save = function() {
        if ($scope.validate()) {
            if ($scope.vesselRequestobj.status == "D") {
                $scope.updateDraft();
            } else if ($scope.vesselRequestobj.status == "RA") {
                $scope.updateRequestApprove();
            }
        }
    };

    $scope.submit = function() {
        if ($scope.validate()) {
            if ($scope.vesselRequestobj.status == "D") {
                $scope.vesselRequestobj.status = "RA"
                $scope.updateRequestApprove();
            } else if ($scope.vesselRequestobj.status == "RA") {
                $scope.vesselRequestobj.status = "A"
                $scope.updateApproved();
            }
        }
    };

});

