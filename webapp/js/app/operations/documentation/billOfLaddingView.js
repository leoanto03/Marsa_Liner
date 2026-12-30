'use strict';
app.controller('billofladdingListCtrlView', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.cancel = function() {
        $location.path("/documentation/billofladding");
    };

    $scope.billData = {
        billNo : '',
        billDate : '',
        mloName : '',
        loading : '',
        consignee : '',
        voyage : '',
        pol : '',
        pod : '',
        fpod : '',
        notify : '',
        service : '',
        place : '',
        nobillofladding : '',
        sailDate : '',
        marksandnumbers : '',
        vessel : '',
        noofpackers : '',
        descofgoods : '',
        grossweight : '',
        shipper1 : '',
        consigneeMloAddr: '',
        consigneeMloAddr1: '',
        consigneeMloCountry: '',
        consigneeMloArea: '',
        consigneeMloTelex: '',
        consigneeMloAddrsDtl: '',
        shipperAdd1: '',
        shipperAdd2: '',
        shipperTeleNo: '',
        placeOfdelivery: '',
    };
    
    $scope.billDataClear = {};
    $scope.billValidateData = {
        isEdit : false,

    };
    $scope.print=function(){

        $http.post('app/billofladding/GeneratedBLPDFformat', $scope.billData).success(function(data) {
            console.log(data)
          if (data.success == true) {
                $window.open('filePath/BillOfLadding.pdf', 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
              //  mywindow.document.write(response);
         // mywindow.document.close(); // necessary for IE >= 10
                
               //$window.print();
           }
          else
              {
              logger.logError("File does not exists");
              }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $location.path("/documentation/billofladding");
    };

    // Fetch Values

    $scope.FetchingValues = function(data) {
        
        if(data.billNo !== undefined){
            var url = 'app/billofladding/edit?blNo=' + data.billNo;
            $http.get(url).success(function(result) {
                $scope.editData = result.setEditData;
                
                $scope.billData.billNo = $scope.editData.billNo;
                $scope.billData.billDate = $scope.editData.billDate;
                $scope.billData.mloName = $scope.editData.mloName;
                $scope.billData.loading = $scope.editData.loading;
                $scope.billData.consignee = $scope.editData.consignee;
                $scope.billData.voyage = $scope.editData.voyage;
                $scope.billData.pol = $scope.editData.pol;
                $scope.billData.shipper = $scope.editData.shipper;
                $scope.billData.notify = $scope.editData.notify;
                $scope.billData.service = $scope.editData.service;
                $scope.billData.place = $scope.editData.place;
                $scope.billData.nobillofladding = $scope.editData.nobillofladding;
                $scope.billData.sailDate = $scope.editData.sailDate;
                $scope.billData.marksandnumbers = $scope.editData.marksandnumbers;
                $scope.billData.vessel = $scope.editData.vessel;
                $scope.billData.pod = $scope.editData.pod;
                $scope.billData.descofgoods = $scope.editData.descofgoods;
                $scope.billData.grossweight = $scope.editData.grossweight;
                $scope.billData.noofpackers = $scope.editData.noofpackers;
                $scope.billData.shipper1 = $scope.editData.shipper1;
                $scope.billData.fright = $scope.editData.fright;
                $scope.billData.mesurement = $scope.editData.mesurement;
                $scope.billData.service = $scope.editData.service;
                $scope.billData.agent = $scope.editData.agent;
                $scope.billData.valueReceipt = $scope.editData.valueReceipt;
                $scope.billData.carriage = $scope.editData.carriage;
                $scope.billData.fpod = $scope.editData.fpod;
                
                $scope.billData.consigneeMloAddr = $scope.editData.consigneeMloAddr;
                $scope.billData.consigneeMloAddr1 = $scope.editData.consigneeMloAddr1;
                $scope.billData.consigneeMloCountry = $scope.editData.consigneeMloCountry;
                $scope.billData.consigneeMloArea = $scope.editData.consigneeMloArea;
                $scope.billData.consigneeMloTelex = $scope.editData.consigneeMloTelex;
                $scope.billData.consigneeMloAddrsDtl = $scope.editData.consigneeMloAddrsDtl;
                
                $scope.billData.shipperAdd1 = $scope.editData.shipperAdd1;
                $scope.billData.shipperAdd2 = $scope.editData.shipperAdd2;
                $scope.billData.shipperTeleNo = $scope.editData.shipperTeleNo;
                $scope.billData.placeOfdelivery = $scope.editData.placeOfdelivery;

            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        }
        

        /*$scope.billData.billNo = data.billNo;
        $scope.billData.billDate = data.billDate;
        $scope.billData.mloName = data.mloName;
        $scope.billData.loading = data.loading;
        $scope.billData.consignee = data.consignee;
        $scope.billData.voyage = data.voyage;
        $scope.billData.pol = data.pol;
        $scope.billData.shipper = data.shipper;
        $scope.billData.notify = data.notify;
        $scope.billData.service = data.service;
        $scope.billData.place = data.place;
        $scope.billData.nobillofladding = data.nobillofladding;
        $scope.billData.sailDate = data.sailDate;
        $scope.billData.marksandnumbers = data.marksandnumbers;
        $scope.billData.vessel = data.vessel;
        $scope.billData.pod = data.pod;
        $scope.billData.descofgoods = data.descofgoods;
        $scope.billData.grossweight = data.grossweight;
        $scope.billData.noofpackers = data.noofpackers;
        $scope.billData.shipper1 = data.shipper1;
        $scope.billData.fpod = data.fpod;*/
    }

    $scope.FetchingValues(sharedProperties.getObject());

});