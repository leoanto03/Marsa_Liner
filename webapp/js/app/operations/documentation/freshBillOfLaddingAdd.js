'use strict';
app.controller('freshbillofladdingAddCtrl', function($scope, $rootScope, $http, $location, logger,$timeout, utilsService, $state, sharedProperties, $window,validationService,$stateParams,toaster) {
    $scope.cancel = function() {
        $location.path("/documentation/freshbillofladding");
    };

    $scope.billData = {
        billNo : '',
        mloName : '',
        agent : '',
        vesselId : '',
        vesselName : '',
        pol : '',
        carriage : '',
        marksandnumbers : '',
        grossweight : '',
        frightdetail : '',
        shipperName : '',
        consignee : '',
        voyage2 : '',
        pod : '',
        fright : '',
        noofpackers : '',
        mesurement : '',
        payerref : '',
        notify : '',
        service : '',
        place : '',
        recept : '',
        descofgoods : '',
        temp : '',
        shipperAddress:'',
        containerDetails:[{contType:'', contSize:'',contNo:''}]
    };
    $scope.addRow = function(tables) {
        var data={contType:'', contSize:'',contNo:''};
        $scope.billData.containerDetails.push(data);
    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach($scope.billData.containerDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.billData.containerDetails = $scope.tablerow;
    }
    $scope.billValidateData = {

        isEdit : false,
        billNoEdit : false
    };
    $scope.mloList = [];
    $scope.payerList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.vesselList = [];
    // Drop Down Functionality
    $scope.getDropdownvalue = function() {

        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

         

       /* $http.get('app/freshbillofladding/getPayer').success(function(datas) {*/
            $scope.payerList = datas.lQuotationBean;

       

        $http.get('app/freshbillofladding/getPol').success(function(datas) {
            $scope.polList = datas.polList;
    
      

        $http.get('app/freshbillofladding/getPod').success(function(datas) {
            $scope.podList = datas.podList;


      //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
        
        $scope.id = $stateParams.blno;
        if($scope.id!=null && $scope.id!=undefined && $scope.id!=''){
            $http.post('app/freshbillofladding/edit', $scope.id).success(function(data) {
                $scope.billData = data
                $scope.billData1 =  angular.copy(data);
                $scope.billValidateData.isEdit=true;
                if ($scope.billData.vesselId != '' && $scope.billData.vesselId!=undefined && $scope.billData.vesselId!=null) {
                    $scope.onChangeVessel($scope.billData.vesselId);
                    
                    $timeout(function() {
                        $scope.billData.voyageNo=$scope.billData1.voyageNo;
                     
                    }, 1000);

                }
            }).error(function(data) {
            });
        }

        });
        });
       /* });*/
        });
    };
    
 
    $scope.getDropdownvalue();
    $scope.print=function(){

        $http.post('app/freshbillofladding/GeneratedBLPDFformat', $scope.billData).success(function(data) {
            console.log(data)
          if (data.success == true) {
                $window.open('filePath/BillOfLadding.pdf', 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
              }
          else
              {
              logger.logError("File does not exists");
              }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.$watch('billData.vesselId', function(newValue, oldValue) {
        $scope.billData.voyageNo = ''
        $scope.billData.sectorId = ''
        $scope.voyageList = [];
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.billData.vesselId);
        }
    });

    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
        });
    };
    $scope.$watch('billData.voyageNo', function(newValue, oldValue) {
        $scope.billData.sectorId = ''
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVoyage($scope.billData.voyageNo);
           // $scope.FetchPort($scope.billData.voyageNo);
        }
    });
    $scope.onChangeVoyage = function(voyageNo) {
        console.log(voyageNo);
        $http.post('app/freshbillofladding/service', voyageNo).success(function(data) {
            $scope.billData.sectorId = data.serviceList[0].id;
        }).error(function(data) {
        });
    };

    // FOR ADD
    var s1;
    $scope.save = function(billAddForm, billData, billValidateData) {
        $scope.submitted = true;

        if (billValidateData.isEdit == false) {
             
            if (new validationService().checkFormValidity(billAddForm)) {
                $http.post('app/freshbillofladding/add', billData).success(function(result) {
                    console.log("result" + result);
                    if (result) {
                        logger.logSuccess("Saved successfully!");
                        $state.go('app.operations.documentation.freshbillofladding');
                    } else {
                        logger.logError("Error Not Saved!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(billAddForm.$validationSummary), 555000, 'trustedHtml');
            }
         

        }else{
            if (new validationService().checkFormValidity(billAddForm)) {
                $http.post('app/freshbillofladding/update', billData).success(function(result) {
                    console.log("result" + result);
                    if (result) {
                        logger.logSuccess("Updated successfully!");
                        $state.go('app.operations.documentation.freshbillofladding');
                    } else {
                        logger.logError("Error Not Saved!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(billAddForm.$validationSummary), 555000, 'trustedHtml');
            }
        }
    }

});