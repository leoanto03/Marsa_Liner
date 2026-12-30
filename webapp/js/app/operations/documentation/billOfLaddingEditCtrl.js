'use strict';
app.controller('billofladdingEditCtrl', function($scope, toaster, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService) {
    $scope.emptyobject = {};
    $scope.editData = [];

    $scope.cancel = function() {
        $location.path("/documentation/billofladding");
    };

    $scope.BillOfLaddingBean = {
        billNo : '',
        mloName : '',
        consignee : '',
        loading : '',
        shipperCode : '',
        voyage : '',
        pod : '',
        pol : '',
        notify : '',
        service : '',
        place : '',
        nobillofladding : '',
        mesurement : '',
        sailDate : '',
        marksandnumbers : '',
        vessel : '',
        noofpackers : '',
        descofgoods : '',
        grossweight : '',
        shipper1 : '',
        billDate : '',
        fright : '',
        valueReceipt : '',
        consigneeMloAddr: '',
        consigneeMloAddr1: '',
        consigneeMloCountry: '',
        consigneeMloArea: '',
        consigneeMloTelex: '',
        consigneeMloAddrsDtl: ''
    };
    $scope.updatedData = [];
    $scope.countryList=[];
    $scope.itemsByPage = 150;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    var path = $location.path();

    $scope.getList = function() {
        $http.get("app/billofladding/shipperList").success(function(response) {
            $scope.shipperList = response.shipperList;
        });
        
        $http.get("app/commonUtility/getCountryList").success(function(data) {
            $scope.countryList = data;
        });
        
        
    };
    $scope.getList();
    var blNo = $location.search().blNo;
    var url = 'app/billofladding/edit?blNo=' + blNo;
    $http.get(url).success(function(result) {
        $scope.editData = result.setEditData;
        $scope.BillOfLaddingBean.billNo = $scope.editData.billNo;
        $scope.BillOfLaddingBean.billDate = $scope.editData.billDate;
        $scope.BillOfLaddingBean.mloName = $scope.editData.mloName;
        $scope.BillOfLaddingBean.loading = $scope.editData.loading;
        $scope.BillOfLaddingBean.consignee = $scope.editData.consignee;
        $scope.BillOfLaddingBean.voyage = $scope.editData.voyage;
        $scope.BillOfLaddingBean.pol = $scope.editData.pol;
        $scope.BillOfLaddingBean.shipper = $scope.editData.shipper;
        $scope.BillOfLaddingBean.notify = $scope.editData.notify;
        $scope.BillOfLaddingBean.service = $scope.editData.service;
        $scope.BillOfLaddingBean.shipperCode = $scope.editData.shipperCode;
        $scope.BillOfLaddingBean.place = $scope.editData.place;
        $scope.BillOfLaddingBean.nobillofladding = $scope.editData.nobillofladding;
        $scope.BillOfLaddingBean.sailDate = $scope.editData.sailDate;
        $scope.BillOfLaddingBean.marksandnumbers = $scope.editData.marksandnumbers;
        $scope.BillOfLaddingBean.vessel = $scope.editData.vessel;
        $scope.BillOfLaddingBean.pod = $scope.editData.pod;
        $scope.BillOfLaddingBean.descofgoods = $scope.editData.descofgoods;
        $scope.BillOfLaddingBean.grossweight = $scope.editData.grossweight;
        $scope.BillOfLaddingBean.noofpackers = $scope.editData.noofpackers;
        $scope.BillOfLaddingBean.shipper1 = $scope.editData.shipper1;
        $scope.BillOfLaddingBean.shipper = $scope.editData.shipper;
        $scope.BillOfLaddingBean.fright = $scope.editData.fright;
        $scope.BillOfLaddingBean.mesurement = $scope.editData.mesurement;
        $scope.BillOfLaddingBean.service = $scope.editData.service;
        $scope.BillOfLaddingBean.agent = $scope.editData.agent;
        $scope.BillOfLaddingBean.valueReceipt = $scope.editData.valueReceipt;
        $scope.BillOfLaddingBean.carriage = $scope.editData.carriage;
        $scope.BillOfLaddingBean.fpod = $scope.editData.fpod;

        $scope.BillOfLaddingBean.consigneeMloAddr = $scope.editData.consigneeMloAddr;
        $scope.BillOfLaddingBean.consigneeMloAddr1 = $scope.editData.consigneeMloAddr1;
        $scope.BillOfLaddingBean.consigneeMloCountry = $scope.editData.consigneeMloCountry;
        $scope.BillOfLaddingBean.consigneeMloArea = $scope.editData.consigneeMloArea;
        $scope.BillOfLaddingBean.consigneeMloTelex = $scope.editData.consigneeMloTelex;

    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });

    /**
     * update
     */
    $scope.update = function(billData, BillOfLaddingForm) {
        if (new validationService().checkFormValidity($scope.BillOfLaddingForm)) {
            $http.post('app/billofladding/update', $scope.BillOfLaddingBean).success(function(result) {
                if (result == true) {
                    logger.logSuccess("Updated Sucessfully");
                    $location.path("/documentation/billofladding");
                } else {
                    logger.logError("Error while updating");
                }
            }).error(function(result) {
            });
        } else
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.BillOfLaddingForm.$validationSummary), 555000, 'trustedHtml');
    }
});
