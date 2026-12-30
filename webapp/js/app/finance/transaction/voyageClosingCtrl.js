'use strict';
app.controller('voyageClosingCtrl', function($scope, $controller, $rootScope, $http, $location, logger, utilsService, ngDialog, $state, sharedProperties, $window, $filter) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.estFilter = 'P';
    $scope.yearFilter = '2019';
    
    $scope.getList = function() {
        var url = "app/voyageClosing/list";
        $http.post('app/voyageClosing/list?typeId='+$scope.estFilter+'&year='+$scope.yearFilter).success(function(data) {
            if (data.success == true) {
                console.log("estimates list");
                console.log(data.estimatesList)
                $scope.rowCollection = data.estimatesList;

            } else {
                logger.logError(data.message);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.getList();

    $scope.estimateTypeList = [];
    var est1 = {};
    est1.id = 'P';
    est1.text = 'Pending';
    $scope.estimateTypeList.push(est1);

    var est2 = {};
    est2.id = 'B';
    est2.text = 'All';
    $scope.estimateTypeList.push(est2);

    /*
     * var est3={}; est3.id='N'; est3.text='New';
     * $scope.estimateTypeList.push(est3);
     */

    var est = {};
    est.id = 'A';
    est.text = 'Approved';
    $scope.estimateTypeList.push(est);
    
    
    
    $scope.yearList = [];
    
    var yr19 = {};
    yr19.id = '2019';
    yr19.text = '2019';
    $scope.yearList.push(yr19);
    
    var yr1 = {};
    yr1.id = '2018';
    yr1.text = '2018';
    $scope.yearList.push(yr1);

    var yr2 = {};
    yr2.id = '2017';
    yr2.text = '2017';
    $scope.yearList.push(yr2);

    var yr3 = {};
    yr3.id = '2016';
    yr3.text = '2016';
    $scope.yearList.push(yr3);

    var yr4 = {};
    yr4.id = '2015';
    yr4.text = '2015';
    $scope.yearList.push(yr4);
    
    var yr = {};
    yr.id = '2014';
    yr.text = '2014';
    $scope.yearList.push(yr);
    
    

    // $scope.estFilter1 = 'P';

    $scope.add = function(estObj) {
        if (estObj.vesselOwner == 'Third Party') {
            $state.go('app.finance.controlscreen.estimates-thirdparty-add', {
                vesselName : estObj.vesselName,
                vesselCode : estObj.vesselCode,
                voyageId : estObj.voyageId,
                vesselOwner : estObj.vesselOwner,
                voyageCostingStatus : estObj.voyageCostingStatus
            });
        } else {
            $state.go('app.finance.controlscreen.estimates-add', {
                vesselName : estObj.vesselName,
                vesselCode : estObj.vesselCode,
                voyageId : estObj.voyageId,
                vesselOwner : estObj.vesselOwner,
                voyageCostingStatus : estObj.voyageCostingStatus
            });
        }
    };

    /*
     * $scope.editRow = function(SubGroupMasterData) {
     * sharedProperties.setObject(SubGroupMasterData); $scope.add(); };
     */
    $scope.editRow = function(obj) {

        if (obj.vesselOwner == 'Third Party') {
            $state.go('app.finance.controlscreen.estimates-thirdparty-edit', {
                estimateCode : obj.estimateCode,
                vesselOwner : obj.vesselOwner,
                voyageCostingStatus : obj.voyageCostingStatus
            });
        } else {
            $state.go('app.finance.controlscreen.estimates-edit', {
                estimateCode : obj.estimateCode,
                vesselOwner : obj.vesselOwner,
                voyageCostingStatus : obj.voyageCostingStatus
            });
        }
    }

    $scope.approve = function(obj) {
        if (obj.vesselOwner == 'Third Party') {
            $location.path("/controlscreen/estimateThirdPartyView/" + obj.estimateCode + "/approve/" + obj.vesselOwner + "/" + obj.voyageCostingStatus);
        } else {
            $location.path("/controlscreen/estimateView/" + obj.estimateCode + "/approve/" + obj.vesselOwner + "/" + obj.voyageCostingStatus);
        }
    };

    $scope.deleteRow = function(obj, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/estimatesthirdparty/delete';
            $http({
                method : 'post',
                url : myURL,
                data : obj.estimateCode,
            }).success(function(data) {
                if (data.success) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    /**
     * print journal voucher
     */
    $scope.printJournalVoucherDiv = function(journalNo) {
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;

        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.jvBulkPrint = function() {
        var url = 'app/journalVoucher/bulkPrint?fromJournalNo=' + $scope.fromJvNo + '&toJournalNo=' + $scope.toJvNo;

        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.voyageClosing1 = {

        consolidateVoyage : '',
        service : '',
        consolidateVoyageName : '',
        vessel : '',
        voyage : '',
        scdate : '',
        year : '',
        month : '',
        week : '',
        checkList : []
    }

    $scope.voyageClosing1.checkList = [];

    $scope.voyageClosing = function() {

        $scope.voyageClosing.checkList = [];
        var voyage = '';
        var len = $scope.rowCollection.length;
        
        for (var i = 0; i < len; i++) {
        var rowData = $scope.rowCollection[i];
      
        if (typeof rowData.check == "undefined") {
            rowData["check"] = false;
        }
        if (rowData.check == true) {

             var leng = 1;
        }
        }
        
        if($scope.estFilter == 'P'){
        if (leng > 0 ) {
            for (var i = 0; i < len; i++) {

                var rowData = $scope.rowCollection[i];
                if (typeof rowData.check == "undefined") {
                    rowData["check"] = false;
                }
                if (rowData.check == true) {

                    $scope.voyageClosing1.checkList.push(rowData);
                }

            }

            ngDialog.open({
                scope : $scope,
                template : 'voyageClosingPopup',

            });

            $scope.save = function() {
                $scope.voyageClosing1.consolidateVoyage = $('#consolidateVoyage').val();

                $http.post('app/voyageClosing/save', $scope.voyageClosing1).success(function(result) {

                    est1.id
                    if (result.success) {
                        logger.logSuccess("Saved Successfully");
                        ngDialog.close();

                        $state.reload();

                    } else {
                        logger.logError("Unable to save!");
                        return false;
                    }

                });

            }
            $scope.closeDialog = function() {

                ngDialog.close();
                $state.reload();
            };

        } else {
            logger.logError("Please select atleast one row");
        }
        }else{
            
            logger.logError("Please select a row from pending list");
        }
    }

});
