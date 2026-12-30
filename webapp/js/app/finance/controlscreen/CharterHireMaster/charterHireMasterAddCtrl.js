'use strict';
app.controller('charterHireMasterAddCtrl', function($scope, $filter, $timeout, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog, CharterHireService, $controller, validationService, toaster,$stateParams) {
  
    
        $scope.$validationOptions = {
                isolatedScope : $scope
            };
    
    
        $scope.tabs = [
                       {title:"CHARTER HIRE MASTER ADD", active: true},
                       {title:"INSURANCE MASTER", active:false, disabled: true}
        ];
        
    $scope.charterHireHDRBean = {
        vesselCode : '',
        chartererCode : '',
        currencyCode : '',
        charterPeriodMinType : '',
        charterPeriodMinCount : '',
        charterPeriodMaxType : '',
        charterPeriodMaxCount : '',
        offHireDate : '',
        offHireHfoQty : '',
        offHireMgoQty : '',
        offHireHfoPrice : '',
        offHireMgoPrice : '',
        owner : '',
        flag : '',
        exchangeRate : '',
        onHireDate : '',
        onHireHfoQty : '',
        onHireMgoQty : '',
        onHireHfoPrice : '',
        onHireMgoPrice : '',
        addComm : '',
        generalRemarks : '',
        ownerBankDetails : '',
        bunkerRemarks : '',
        lChaterHireDTLBean : [],
        tables : []

    };
    $scope.isEdit = false;
    

 /*   $scope.addCharterHireName = function(newChartererValue) {
        if (newChartererValue != "" && newChartererValue != undefined && newChartererValue != null) {
            $http.post('app/vesselapproval/addCharterName?newChartererValue=' + newChartererValue).success(function(response) {
                if (response.success == true) {
                    logger.logSuccess("Charterer Name Updated Successfully");
                    $scope.getCharterNameList();
                    $scope.charterHireHDRBean.chartererCode = newChartererValue;
                } else {
                    logger.logError("Charterer Name Already Exists");
                }
            })
        } else {
            logger.logError("Please Enter Charterer Name..!");
        }

    }*/
    
   
    
    $scope.fetchSelectedCharterhireName=function($model,charterHireHDRBean){
            angular.forEach($scope.charterNameList, function(key,index){
                if ($model === key.id){
                    charterHireHDRBean.chartererCode = key.id;    
                }else{
                    charterHireHDRBean.chartererCode=$model;
                }  
            })
              
        return charterHireHDRBean.chartererCode;
      }
    
    $scope.addCharterHireName = function() {
            ngDialog.open({
                scope : $scope,
                template : 'views/operations/vesselapproval/customerAdd',
                controller : $controller('customerAddCtrl', {
                    $stateParams :$stateParams,
                    $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                    logger:logger, utilsService:utilsService, $state:$state, $window:$window
                }),
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
             
    }
    var vm = this;
    /**
     * charter Hire Name List
     */
    $scope.getCharterNameList = function() {
        $http.get('app/vesselapproval/getCharterNameList').success(function(data) {
            if (data.success) {
                $scope.charterNameList = data.charterNameList;
            }
        }).error(function(data) {
        });
    }
    $scope.getCharterNameList();



    /** ***** Charter Master ****** */
    $scope.saveCharterHire = function() {
        $scope.charterHireHDRBean.offHireDate = $('#offHireDate').find(':text').val();
        $scope.charterHireHDRBean.onHireDate = $filter('date')($('#onHireDate').find(':text').val(), 'dd/MM/yyyy hh:mm');
     /*   if (new validationService().checkFormValidity($scope.charterHireForm)) {*/
            var chHdrBeanTmp = angular.copy($scope.charterHireHDRBean);
            
                chHdrBeanTmp.lChaterHireDTLBean=$scope.charterHireHDRBean.tables[0].row
                for(var i=0;i<chHdrBeanTmp.lChaterHireDTLBean.length;i++){
                    chHdrBeanTmp.lChaterHireDTLBean[i].fromDate=$('#fromDate'+i).val();
                    chHdrBeanTmp.lChaterHireDTLBean[i].toDate=$('#toDate'+i).val();
                }
                
                var onHireDateChk = $scope.charterHireHDRBean.onHireDate;
                var firRowFrmDtChk = $('#fromDate'+0).val();

                if(onHireDateChk != firRowFrmDtChk){
                    ngDialog.openConfirm({            
                        template:
                    ' <div class="modal-header">CONFIRMATION</div> '+
                    '  <div class="row"> '+
                    '  <div class="col-lg-12"> '+
                    '   <div class="col-lg-12"> '+
                    ' On Hire Date and Detail start date are not same.Do you want to save? '+
                    '    </div> '+
                    '   </div>  '+
                    '  </div> '+
                    '  <div class="modal-footer">'+
    
                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                    '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                    '  </div>'
                     ,
                     plain: true 
                    }).then(function(value){
                        //console.log(value);    
                        $scope.saveConfirm(chHdrBeanTmp);
                    },function(reject){
                        //console.log(reject);
                    });
                }else{
                    $scope.saveConfirm(chHdrBeanTmp);
                }
                /*console.log("ANANDH");
                console.log(chHdrBeanTmp);*/
                 /*$http.post('app/charterHireMaster/add', chHdrBeanTmp).success(function(result) {
                    if (result) {
                        logger.logSuccess("Saved successfully");
                        $state.go('app.operations.voyage.charterhiremasterlist');
                    }else{
                        logger.logError("Error.Unable to save");
                    }
                }).error(function(result) {
                    logger.logError("Error.Unable to save");
                })*/
            
    /*    } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.charterHireForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }*/
    };
    
    $scope.saveConfirm = function(chHdrBeanTmp){
        console.log(chHdrBeanTmp);
            $http.post('app/charterHireMaster/add', chHdrBeanTmp).success(function(result) {
            if (result) {
                logger.logSuccess("Saved successfully");
                $state.go('app.operations.voyage.charterhiremasterlist');
            }else{
                logger.logError("Error.Unable to save");
            }
        }).error(function(result) {
            logger.logError("Error.Unable to save");
        })
    }

    $scope.cancelCharterHire = function() {
        $scope.charterHireHDRBean = angular.copy($scope.charterHireHDRBeanClear);
        $state.go('app.operations.voyage.charterhiremasterlist');

    }

    $scope.charterReset = function() {
        $scope.charterHireHDRBean = angular.copy($scope.charterHireHDRBeanClear);
    }
    $scope.removeRowForm = function(table,index) {
        if (table.row.length > 1) {
            $scope.charterHireHDRBean.tables[0].row.splice( index, 1); 
        } else {
            logger.logError("Minimum 1!");

        }

    }
   

    $scope.loadTable = function() {

        var table = {};
        table.row = [ {
            dtlId : '',
            fromDate : '',
            toDate : '',
            charterHireAmount : '',
            jvCharterHireAmount : 0,
            cevll : '',
            addComm : 0
        } ];
        $scope.charterHireHDRBean.tables.push(table);
        $timeout(function() {
            $('#subValidfromDate0').datetimepicker({
                format :'DD/MM/YYYY HH:mm',   
                
                });

            $("#subValidfromDate0").on("dp.change", function(e) {
                var to = $("#toDate0").val();
                    if(to !== ""){
                        var date = to.split("/");
                        to = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                        var from = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid From less then  Valid To");
                            $("#fromDate0").val('')
                        }

                    }

            });

            $('#subValidToDate0').datetimepicker({
                format : 'DD/MM/YYYY HH:mm'
            });

            $("#subValidToDate0").on("dp.change", function(e) {
                var from = $("#fromDate0").val();
                var date = from.split("/");
                from = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid To greater then  Valid From");
                    $("#toDate0").val('')
                }

            });

        }, 500);

    }

    $scope.loadTable();

    $scope.addRow = function(tables) {
        var len = tables.row.length;
        var i = len - 1;
        var table = {
            dtlId : '',
            fromDate : $('#toDate' + i).val(),
            toDate : '',
            charterHireAmount : '',
            jvCharterHireAmount : '',
            cevll : ''
        };

        tables.row.push(table);
        $timeout(function() {
            $('#subValidfromDate' + len).datetimepicker({
                format : 'DD/MM/YYYY HH:mm'
            })
            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + len).val();
                var date = to.split("/");
                to = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);

                var from = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid From less then  Valid To");
                    $('#fromDate' + len).val('')
                }

            });
            $('#subValidToDate' + len).datetimepicker({
                format : 'DD/MM/YYYY HH:mm'
            });
            $('#subValidToDate' + len).on("dp.change", function(e) {
                var from = $('#fromDate' + len).val();
                var date = from.split("/");
                from = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid To greater then  Valid From");
                    $('#toDate' + len).val('');
                }

            });

            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + i).val();
                var dates = to.split("/");
                to = new Date(dates[2].substring(0, 4), dates[1] - 1, dates[0]);

                var from = e.date._d;
                if (to > from) {
                    logger.logError("Please Select Valid From Greater then previous  Valid To");
                    $('#fromDate' + len).val('')
                }

            });

        }, 500);

    }

    /**
     * Drop Down Mapping 
     */

    CharterHireService.dropDownList().then(function(result) {
        $scope.CurrencyList = result.data.listCurrencyList;
        $scope.CharterList = result.data.listCharterlist;
        $scope.Vessellist = result.data.listVesselList;

        $scope.sMonths = result.data.sMonths;
        $scope.sDays = result.data.sDays;
        $scope.periodTypes = result.data.periodTypes;

    });

    $scope.changeMin = function(type) {

        if (type == "D") {
            $scope.minValues = $scope.sDays;
        } else if (type == "M") {
            $scope.minValues = $scope.sMonths;
        }
    };

    $scope.changeMax = function(type) {
        if (type == "D") {
            $scope.maxValues = $scope.sDays;
        } else if (type == "M") {
            $scope.maxValues = $scope.sMonths;
        }
    };

    $scope.$watch('charterHireHDRBean.currencyCode', function(newValue, oldValue) {
        $scope.charterHireHDRBean.exchangeRate = '';

        if (newValue != '') {
            $scope.getExchangeRate($scope.charterHireHDRBean.currencyCode);
        }
    });

    $scope.getExchangeRate = function(currencyCode) {
        CharterHireService.exchangeRate(currencyCode).then(function(result) {
            $scope.charterHireHDRBean.exchangeRate = result.data;
        });
    }

    $scope.$watch('charterHireHDRBean.vesselCode', function(newValue, oldValue) {
        $scope.charterHireHDRBean.owner = '';
        $scope.charterHireHDRBean.flag = '';
        if (newValue != '') {
           // $scope.getOwnerName($scope.charterHireHDRBean.vesselCode);
            var arryObj = $filter('filter')( $scope.Vessellist, { id:  newValue},true)[0];
            $scope.charterHireHDRBean.owner =arryObj.owner;
            $scope.charterHireHDRBean.flag =arryObj.flag;
        }
    });

    $scope.getExchangeRate = function(currencyCode) {
        CharterHireService.exchangeRate(currencyCode).then(function(result) {
            $scope.charterHireHDRBean.exchangeRate = result.data;
        });
    }

 /*   $scope.getOwnerName = function(vesselCode) {
        CharterHireService.ownerName(vesselCode).then(function(result) {
            $scope.charterHireHDRBean.owner = result.data.ownerName;
        });
    }*/

    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    


    $scope.filterDeleted = function(insuranceBean) {
        return insuranceBean.status === 'D' ? false : true;
    };

    $scope.deleteInsRow = function(insuranceBean) {
        insuranceBean.status = 'D';
    };

    $scope.addInsRow = function() {
        $scope.lVAInsuranceBean.push({
            'insuranceId' : 0,
            'charterHireCode' :   $scope.charterHireHDRBean.charterHireCode,
            'status' : 'I'
        });
    };
    $scope.lVAInsuranceBean = [];
    $scope.lAllocationTypeBean = [];
    $scope.insuranceTypeList = [];
    
    
    $scope.saveInsurance = function(insuranceForm) {
     $scope.insuranceForm = insuranceForm;
      //  if (new validationService().checkFormValidity($scope.insuranceForm)) {
            var insList = angular.copy($scope.lVAInsuranceBean);
            for ( var insIndex in insList) {
                
                insList[insIndex].periodFrom =  insList[insIndex].periodFrom ;
                insList[insIndex].periodTo =  insList[insIndex].periodTo ;
            }
            console.log(insList);
            $http.post('app/charterHireMaster/saveinsurancebean', insList).success(function(result) {
                if (result.success) {
                    $scope.lVAInsuranceBean = [];
                    $scope.lVAInsuranceBean = result.lVAInsuranceBean;
                    logger.logSuccess("Saved successfully");
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
            return true;
            /* } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insuranceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }*/
    };
    
    $scope.getVesselApprovalObj = function() {
        $http.get('app/charterHireMaster/getvesselapproval/').success(function(result) {
            if (result.success) {
                console.log("result:::::::::::::EDIT::::::");
                console.log(result);
                //$scope.CharterHire = result.charterHireStmtBean; // Charter Hire Statement - old
                
                $scope.lAllocationTypeBean = result.lAllocationTypeBean;
                $scope.insuranceTypeList = result.insuranceTypeList;
                $scope.charterList = result.charterList;
                $scope.currencyList = result.currencyList;
                $scope.sMonths = result.sMonths;
                $scope.sDays = result.sDays;
                $scope.periodTypes = result.periodTypes;

                $scope.vesselMasterBean = result.vesselMasterBean;
            }
              
        }).error(function(result) {

        })
    };
    $scope.getVesselApprovalObj();
    
    $scope.deleteInsRow = function(insuranceBean) {
        insuranceBean.status = 'D';
    };

});
app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('charterHireMasterEditCtrl', function($scope, $filter, $timeout, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog, CharterHireService, validationService, toaster) {

    $scope.viewDisable = false;
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedCharterHireCode = splitPath[splitPath.length - 1];

    $scope.charterHireHDRBeanClear = {};
    $scope.isEdit = true;
    $scope.isShow = '';
    $scope.tabs = [
                   {title:"CHARTER HIRE MASTER ADD", active: true},
                   {title:"INSURANCE MASTER", active:false, disabled: true}
    ];
    
    
    $scope.charterHireHDRBean = {
            charterHireCode:'',
            vesselCode : '',
            chartererCode : '',
            currencyCode : '',
            charterPeriodMinType : '',
            charterPeriodMinCount : '',
            charterPeriodMaxType : '',
            charterPeriodMaxCount : '',
            offHireDate : '',
            offHireHfoQty : '',
            offHireMgoQty : '',
            offHireHfoPrice : '',
            offHireMgoPrice : '',
            owner : '',
            flag : '',
            exchangeRate : '',
            onHireDate : '',
            onHireHfoQty : '',
            onHireMgoQty : '',
            onHireHfoPrice : '',
            onHireMgoPrice : '',
            addComm : '',
            generalRemarks : '',
            ownerBankDetails : '',
            bunkerRemarks : '',
            lChaterHireDTLBean : [],
      
        };
    
    $scope.charterHireHDRBean.tables = [ {
        row : []
    } ];

    $scope.addRow = function(tables) {
        var len = tables.row.length;
        var i = len - 1;
        var table = {
            dtlId : '',
            fromDate : $('#toDate' + i).val(),
            toDate : '',
            charterHireAmount : '',
            jvCharterHireAmount : 0,
            cevll : '',
            addComm : 0
        };

        tables.row.push(table);
        $timeout(function() {
            $('#subValidfromDate' + len).datetimepicker({
                format : 'DD/MM/YYYY HH:mm'
            })
            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + len).val();
                var date = to.split("/");
                to = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);

                var from = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid From less then  Valid To");
                    $('#fromDate' + len).val('')
                }

            });
            $('#subValidToDate' + len).datetimepicker({
                format : 'DD/MM/YYYY HH:mm'
            });
            $('#subValidToDate' + len).on("dp.change", function(e) {
                var from = $('#fromDate' + len).val();
                var date = from.split("/");
                from = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid To greater then  Valid From");
                    $('#toDate' + len).val('');
                }

            });

            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + i).val();
                var dates = to.split("/");
                to = new Date(dates[2].substring(0, 4), dates[1] - 1, dates[0]);

                var from = e.date._d;
                if (to > from) {
                    logger.logError("Please Select Valid From Greater then previous  Valid To");
                    $('#fromDate' + len).val('')
                }

            });

        }, 500);

    };
   
    CharterHireService.dropDownList().then(function(result) {
        $scope.CurrencyList = result.data.listCurrencyList;
        $scope.CharterList = result.data.listCharterlist;
        $scope.Vessellist = result.data.listVesselList;
        $scope.sMonths = result.data.sMonths;
        $scope.sDays = result.data.sDays;
        $scope.periodTypes = result.data.periodTypes;
    });
   
    $scope.getEditCharterHireData = function(selectedCharterHireCode) {
        debugger;
        var url = 'app/charterHireMaster/getCharterEditList?charterHireCode=' + selectedCharterHireCode;
        $http.get(url).success(function(result) {
            $scope.charterHireHDRBean.vesselCode =result.vesselMainCode;
            $scope.charterHireHDRBean.charterHireCode=selectedCharterHireCode;
            $scope.charterHireHDRBean.chartererCode = result.chartererCode;
            $scope.charterHireHDRBean.currencyCode = result.currencyCode;
            $scope.charterHireHDRBean.charterPeriodMinType = result.charterPeriodMinType;
            $scope.charterHireHDRBean.charterPeriodMinCount = result.charterPeriodMinCount;
            $scope.charterHireHDRBean.charterPeriodMaxType = result.charterPeriodMaxType;
            $scope.charterHireHDRBean.charterPeriodMaxCount = result.charterPeriodMaxCount;
            $scope.charterHireHDRBean.offHireDate = result.offHireDate;
            $scope.charterHireHDRBean.offHireHfoQty = result.offHireHfoQty;
            $scope.charterHireHDRBean.offHireMgoQty = result.offHireMgoQty;
            $scope.charterHireHDRBean.offHireHfoPrice = result.offHireHfoPrice;
            $scope.charterHireHDRBean.offHireMgoPrice = result.offHireMgoPrice;
            
            $scope.charterHireHDRBean.tables[0].row = result.lChaterHireDTLBean;
            
            $scope.charterHireHDRBean.owner = result.owner;
            $scope.charterHireHDRBean.exchangeRate = result.exchangeRate;
            $scope.charterHireHDRBean.onHireDate = result.onHireDate;
            $scope.charterHireHDRBean.onHireHfoQty = result.onHireHfoQty;
            $scope.charterHireHDRBean.onHireMgoQty = result.onHireMgoQty;
            $scope.charterHireHDRBean.onHireHfoPrice = result.onHireHfoPrice;
            $scope.charterHireHDRBean.onHireMgoPrice = result.onHireMgoPrice;
            $scope.charterHireHDRBean.addComm = result.addComm;
            $scope.charterHireHDRBean.generalRemarks = result.generalRemarks;
            $scope.charterHireHDRBean.ownerBankDetails = result.ownerBankDetails;
            $scope.charterHireHDRBean.bunkerRemarks = result.bunkerRemarks;
            $timeout(function() {
            $scope.changeMin($scope.charterHireHDRBean.charterPeriodMinType);
            $scope.changeMax($scope.charterHireHDRBean.charterPeriodMaxType);
            }, 500);
        

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
            
            var url = 'app/charterHireMaster/getVAInsuranceBeanList?charterHireCode=' + selectedCharterHireCode;
            $http.get(url).success(function(result) {
                $scope.lVAInsuranceBean = result.lVAInsuranceBean;
             
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });

    };

    
    $scope.getEditCharterHireData(selectedCharterHireCode);

    /** ***** Charter Master ****** */
    $scope.updateCharterHire = function() {
        $scope.charterHireHDRBean.offHireDate = $('#offHireDate').find(':text').val();
        $scope.charterHireHDRBean.onHireDate = $filter('date')($('#onHireDate').find(':text').val(), 'dd/MM/yyyy hh:mm');
       /* if (new validationService().checkFormValidity($scope.charterHireForm)) {*/
            var chHdrBeanTmp = angular.copy($scope.charterHireHDRBean);
            
                chHdrBeanTmp.lChaterHireDTLBean=$scope.charterHireHDRBean.tables[0].row
                for(var i=0;i<chHdrBeanTmp.lChaterHireDTLBean.length;i++){
                    chHdrBeanTmp.lChaterHireDTLBean[i].fromDate=$('#fromDate'+i).val();
                    chHdrBeanTmp.lChaterHireDTLBean[i].toDate=$('#toDate'+i).val();
                }
                
                var onHireDateChk = $scope.charterHireHDRBean.onHireDate;
                var firRowFrmDtChk = $('#fromDate'+0).val();

                if(onHireDateChk != firRowFrmDtChk){
                    ngDialog.openConfirm({            
                        template:
                    ' <div class="modal-header">CONFIRMATION</div> '+
                    '  <div class="row"> '+
                    '  <div class="col-lg-12"> '+
                    '   <div class="col-lg-12"> '+
                    ' On Hire Date and Detail start date are not same.Do you want to update? '+
                    '    </div> '+
                    '   </div>  '+
                    '  </div> '+
                    '  <div class="modal-footer">'+
    
                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                    '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                    '  </div>'
                     ,
                     plain: true 
                    }).then(function(value){
                        //console.log(value);    
                        $scope.updateConfirm(chHdrBeanTmp);
                    },function(reject){
                        //console.log(reject);
                    });
                }else{
                    $scope.updateConfirm(chHdrBeanTmp);
                }
                
                
                 /*$http.post('app/charterHireMaster/update', chHdrBeanTmp).success(function(result) {
                    if (result) {
                        logger.logSuccess("Updated successfully");
                        $state.go('app.operations.voyage.charterhiremasterlist');
                    }else{
                        logger.logError("Error.Unable to Update");
                    }
                }).error(function(result) {
                    logger.logError("Error.Unable to save");
                })*/
            
      /*  } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.charterHireForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }*/
    };
    
    $scope.updateConfirm = function(chHdrBeanTmp){
        $http.post('app/charterHireMaster/update', chHdrBeanTmp).success(function(result) {
            if (result) {
                logger.logSuccess("Updated successfully");
                $state.go('app.operations.voyage.charterhiremasterlist');
            }else{
                logger.logError("Error.Unable to Update");
            }
        }).error(function(result) {
            logger.logError("Error.Unable to save");
        })
    }
    
    $scope.changeMin = function(type) {
        if (type == "D") {
            $scope.minValues = $scope.sDays;
        } else if (type == "M") {
            $scope.minValues = $scope.sMonths;
        }
    };

    $scope.changeMax = function(type) {
        if (type == "D") {
            $scope.maxValues = $scope.sDays;
        } else if (type == "M") {
            $scope.maxValues = $scope.sMonths;
        }
    };

    
    $scope.cancelCharterHire = function() {
        $scope.charterHireHDRBean = angular.copy($scope.charterHireHDRBeanClear);
        $state.go('app.operations.voyage.charterhiremasterlist');

    }

    $scope.$watch('charterHireHDRBean.currencyCode', function(newValue, oldValue) {
        $scope.charterHireHDRBean.exchangeRate = '';

        if (newValue != '') {
            $scope.getExchangeRate($scope.charterHireHDRBean.currencyCode);
        }
    });

    $scope.getExchangeRate = function(currencyCode) {
        CharterHireService.exchangeRate(currencyCode).then(function(result) {
            $scope.charterHireHDRBean.exchangeRate = result.data;
            
           
        });
    }
    
    
    $scope.fetchSelectedCharterhireName=function($model,charterHireHDRBean){
            angular.forEach($scope.charterNameList, function(key,index){
                if ($model === key.id){
                    charterHireHDRBean.chartererCode = key.id;    
                }else{
                    charterHireHDRBean.chartererCode=$model;
                }  
            })
              
        return charterHireHDRBean.chartererCode;
      }
    
    $scope.addCharterHireName = function() {
            ngDialog.open({
                scope : $scope,
                template : 'views/operations/vesselapproval/customerAdd',
                controller : $controller('customerAddCtrl', {
                    $stateParams :$stateParams,
                    $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                    logger:logger, utilsService:utilsService, $state:$state, $window:$window
                }),
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
             
    }

  /*  $scope.$watch('charterHireHDRBean.vesselCode', function(newValue, oldValue) {
        $scope.charterHireHDRBean.owner = '';
debugger;
        if (newValue != '') {
            //$scope.getOwnerName($scope.charterHireHDRBean.vesselCode);
            var arryObj = $filter('filter')( $scope.Vessellist, { id:  newValue},true)[0];
            $scope.charterHireHDRBean.owner =arryObj.owner;
            
        }
    }); */
    
  

    $scope.removeRowForm = function(table,index) {
        if (table.row.length > 1) {
            $scope.charterHireHDRBean.tables[0].row.splice( index, 1); 
        } else {
            logger.logError("Minimum 1!");

        }
    }
    
    
    $scope.filterDeleted = function(insuranceBean) {
        return insuranceBean.status === 'D' ? false : true;
    };

    $scope.deleteInsRow = function(insuranceBean) {
        insuranceBean.status = 'D';
    };

    $scope.addInsRow = function() {
        $scope.lVAInsuranceBean.push({
            'insuranceId' : 0,
            'charterHireCode' :   $scope.charterHireHDRBean.charterHireCode,
            'status' : 'I'
        });
    };
    $scope.lVAInsuranceBean = [];
    $scope.lAllocationTypeBean = [];
    $scope.insuranceTypeList = [];
    
    
    $scope.saveInsurance = function(insuranceForm) {
        debugger;
     $scope.insuranceForm = insuranceForm;
      //  if (new validationService().checkFormValidity($scope.insuranceForm)) {
            var insList = angular.copy($scope.lVAInsuranceBean);
            for ( var insIndex in insList) {
                insList[insIndex].periodFrom =  insList[insIndex].periodFrom;
                insList[insIndex].periodTo = insList[insIndex].periodTo;
            }
            console.log(insList);
            $http.post('app/charterHireMaster/saveinsurancebean', insList).success(function(result) {
                if (result.success) {
                    $scope.lVAInsuranceBean = [];
                    $scope.lVAInsuranceBean = result.lVAInsuranceBean;
                    logger.logSuccess("Saved successfully");
                } else {
                    logger.logError("Error.Unable to save");
                }
            }).error(function(result) {
                logger.logError("Error.Unable to save");
            })
            return true;
            /* } else {
            toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insuranceForm.$validationSummary), 555000, 'trustedHtml');
            return false;
        }*/
    };
    
    $scope.getVesselApprovalObj = function() {
        $http.get('app/charterHireMaster/getvesselapproval/').success(function(result) {
            if (result.success) {
                console.log("result:::::::::::::EDIT::::::");
                console.log(result);
                //$scope.CharterHire = result.charterHireStmtBean; // Charter Hire Statement - old
                
                $scope.lAllocationTypeBean = result.lAllocationTypeBean;
                $scope.insuranceTypeList = result.insuranceTypeList;
                $scope.charterList = result.charterList;
                $scope.currencyList = result.currencyList;
                $scope.sMonths = result.sMonths;
                $scope.sDays = result.sDays;
                $scope.periodTypes = result.periodTypes;

                $scope.vesselMasterBean = result.vesselMasterBean;
            }
              
        }).error(function(result) {

        })
    };
    $scope.getVesselApprovalObj();
    
    $scope.deleteInsRow = function(insuranceBean) {
        insuranceBean.status = 'D';
    };
});

app.factory('CharterHireService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/charterHireMaster/dropDownList').then(function(result) {
                return result;
            });
        },
        exchangeRate : function(currencyCode) {
            var url = 'app/charterHireMaster/exchangeRate?currencyCode=' + currencyCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        ownerName : function(vesselCode) {
            var url = 'app/charterHireMaster/ownerName?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }

    }

});

app.controller('customerAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,toaster, $stateParams,validationService) {
    debugger;
    
        $scope.isEdit = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        
        $scope.saveData = function(CustomerMasterForm,CustomerMasterData,displayedCollection) {
                    $scope.submit(CustomerMasterForm,CustomerMasterData,displayedCollection);
        };

        $scope.isShow = '';
        $scope.customerTypeHeadList = [];
        $scope.portList = [];
        $scope.payerList = [];
        $scope.rowCollection = [];
        $scope.countryList = [];
        $scope.currencyList = [];
        $scope.paymentCenterList = [];
        $scope.cityList=[]  ;
        $scope.customerShortNameList=[];
        $scope.employeeList = [];
        
        $scope.typeofCustomerList=[{id:'MLO',text:'CUSTOMER'},{id:'PAYER',text:'PAYER'}];
        $scope.customerCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
                                     {id:'CAT_C',text:'CAT C'}];
        $scope.categoryWiseList=[{id:'NV1',text:'NV-1'},{id:'NV2',text:'NV-2'},{id:'NV3',text:'NV-3'},{id:'NV4',text:'NV-4'},
                                 {id:'NV5',text:'NV-5'},{id:'MLO',text:'Customer'},{id:'JVP',text:'JVP'},{id:'AGENT',text:'AGENT'}];
        $scope.controllingAgentList=[{id:'IND',text:'IND AGENT'},{id:'PAK',text:'PAK AGENT'},{id:'KWT',text:'KWT AGENT'},{id:'DMM',text:'DMM AGENT'},
                                 {id:'CMB',text:'CMB AGENT'},{id:'BAH',text:'BAH AGENT'},{id:'QTR',text:'QTR AGENT'},{id:'PKL',text:'PKL AGENT'},
                                 {id:'SIN',text:'SIN AGENT'},{id:'MCT',text:'MCT AGENT'},{id:'BAB',text:'BAB AGENT'},{id:'MUN',text:'MUN AGENT'},{id:'DXB',text:'DXB AGENT'}]
        
        $scope.isCustomFollowEdit = false;
      
        
        $scope.CustomerMasterData = {
                customerName : '',
                address : '',
                area : '',
                countryName : '',
                faxNo : '',
                email : '',
                currency : '',
                bookingCntctPrsn : '',
                pricingCntctPrsn : '',
                operationsCntctPrsn : '',
                financeCntctPrsn : '',
                teleNumber : '',
                shipper : '',
                consignee : '',
                notifyParty : '',
                agreementParty : '',
                jVPartner : '',
                shareOfRVC : '',
                slotSwap : '',
                costRevenueSpaceShare : '',
                deadFreight : '',
                paymentCenter : '',
                active : "Y",
                slotOperator : "N",
                subSlot : "N",
                emailBooking : '',
                emailPricing : '',
                emailOperations : '',
                emailFinance : '',
                blRelated : "N",
                city : '',
                attachFileGroup : "P",
                isVesselGrp : "N",
                customerShortName : '',
                address1 : '',
                typeofCustomer : 'MLO',
                telOfficeNum : '',
                telexNum : '',
                crLimit : '',
                exchangeRate : '',
                bookingCntctPrsnEmail : '',
                pricingCntctPrsnEmail : '',
                operationsCntctPrsnEmail : '',
                financeCntctPrsnEmail : '',
                faxNum : '',
                customer_category : '',
                creditCustType : "N",
                typeOfCustGrp : "P",
                depositAmt : '',
                companyTypeGrp : "MLO",
                categoryWise : '',
                controllingAgent : '',
                customerVoyageList : [],
                customerCode:'',
                leadStatus:false,
                leadId:'',
                isCharter : "Y",
                edit:false
        };
        
       
        
        /**
         * Dropdown Functionality...........
         */
        var manager = {id:"Manager", text: "Manager"};
        var media = {id:"Media", text: "Media"};
        $scope.getListOfDropdowns = function() {
            $http.get('app/customer/getListOfDropdowns').success(function(data) {
                if (data.success == true) {
                    $scope.customerShortNameList=data.customerNames;
                    $scope.countryList=data.countryList;
                    $scope.currencyList=data.currencyList;
                    $scope.paymentCenterList=data.paymentCenterList;
                    $scope.portList = data.portList;
                    $scope.payerList = data.payerList;              
                    $scope.employeeList = data.employeeList;
                    $scope.referralList = (data.referralList);
                    $scope.referralList.push(manager);
                    $scope.referralList.push(media);
                    
                }
            });
            
            var url = 'app/charterHireMaster/customerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.customerTypeHeadList = data.customerList;   
                    console.log($scope.customerTypeHeadList);
                }
            }).error(function(data) {
                $scope.customerTypeHeadList = [];
            });
        };
        $scope.getListOfDropdowns();

        /**
         * Fetch the value from auto suggest text box --- 'Customer Name' field
         */
        $scope.fetchSelectedCustomerName = function($model,CustomerMasterData){
            if($scope.customerTypeHeadList.length>0){
                angular.forEach($scope.customerTypeHeadList, function(key,index){
                    if ($model === key.customerName){
                        CustomerMasterData.customerName = key.customerName;    
                    }else{
                        CustomerMasterData.customerName=$model;
                    }  
                })
                  
                
            }else{
                CustomerMasterData.customerName=$model;
            }
            return CustomerMasterData.customerName;
          }
        /**
         * Fetch the value from auto suggest text box --- 'Customer Short Name' field
         */  
     
        $scope.fetchSelectedCustomerShortName = function($model,CustomerMasterData){
            if($scope.customerTypeHeadList.length>0){
                angular.forEach($scope.customerTypeHeadList, function(key,index){
                    if ($model === key.customerShortName){
                        CustomerMasterData.customerShortName = key.customerShortName;    
                    }else{
                        CustomerMasterData.customerShortName=$model;
                    }  
                })
                  
                
            }else{
                CustomerMasterData.customerShortName=$model;
            }
            return CustomerMasterData.customerShortName;
          }
        
        $scope.formatLabel = function(model) {
            for (var i=0; i< $scope.employeeList.length; i++) {
              if (model === $scope.employeeList[i].text)
              {
                  $scope.customComm.assignedTo = $scope.employeeList[i].id;    
                return $scope.employeeList[i].text;
              }
            }
          }
        
      
        
        /**
         * on change - from currency
         */
        $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
            if(oldValue!=value){
                if(value != '' && value!=undefined)
                    $scope.getCurrency(value);
            }
        }, true);
        
        $scope.getCurrency = function(currencyCode) {
            $http({
                url : "app/customer/getCurrency",
                method : "GET",
                params : {
                    "currencyCode" : currencyCode
                }
            }).success(function(data) {
                if(data != "0"){
                    $scope.CustomerMasterData.exchangeRate = data;    
                } else {
                    $scope.CustomerMasterData.exchangeRate = '';
                }          
            });
        };

        /**
         * Save functionality ****************************
         */
        $scope.submit = function(CustomerMasterForm, CustomerMasterData,displayedCollection) {
          CustomerMasterData.customerVoyageList=displayedCollection;
            $scope.Duplicate(CustomerMasterData,CustomerMasterForm);
        };
        $scope.success = function(message, CustomerMasterData) {
            $scope.save($scope.CustomerMasterData,CustomerMasterForm);
        };
        $scope.error = function(message) {
            console.log(sharedProperties.getErrorObject())
            toaster.pop('error', "Please correct the errors", logger.getErrorHtml(sharedProperties.getErrorObject()), 555000, 'trustedHtml');

        };
        $scope.save = function(CustomerMasterData,CustomerMasterForm) {
            debugger;
            
            console.log("entered data");
            console.log( $scope.CustomerMasterData.customerVoyageList);
         $scope.CustomerMasterForm = CustomerMasterForm;
             
      /*  if (new validationService().checkFormValidity($scope.CustomerMasterForm)) {*/
             
           
                 var name = $scope.CustomerMasterData.customerShortName
            var sname = $scope.CustomerMasterData.customerName
            var nam =    name.toUpperCase();
            var snam =   sname.toUpperCase();
            $scope.CustomerMasterData.customerShortName = nam;
            $scope.CustomerMasterData.customerName = snam;
           
       $http.post('app/vesselapproval/saveCustomer',  $scope.CustomerMasterData).success(function(result) {
              if(result.success){
                    if(!$scope.CustomerMasterData.edit){
                         $scope.CustomerMasterData.customerCode = result.customerCode; 
                        logger.logSuccess("Customer added successfully");
                        ngDialog.close();    
                        
                    } 
              }else{
                    
                    logger.logError("Customer not added");
                    return false;
                }
         

            });
          /*      }
         else {
             toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.CustomerMasterForm.$validationSummary), 555000, 'trustedHtml');
         }*/
               
        };
        
        $scope.Duplicate = function(CustomerMasterData,CustomerMasterForm) {
            $http.post('app/customer/checkCustomerExist',CustomerMasterData).success(function(result) {
                if(result.success=true){
                    debugger;
                    if(result.isExists  && result.customerNameExists ){
                        logger.logError("Customer Name And Customer Short Name Already Exist");
                    }
                    else if(result.isExists){
                        logger.logError("Customer Short Name Already Exist");
                    }
                    else if(result.customerNameExists){
                        logger.logError("Customer Name Already Exist");
                        }
                    else{
                      
                        $scope.save($scope.CustomerMasterData,CustomerMasterForm);
                    }
                }else{
                    return false;
                }
            }).error(function(response){
                return false;
            });
        };
        

        $scope.cancel = function() {
            ngDialog.close();    
        };
      
});

app.filter('concatCustomerName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.customerName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});
app.filter('concatCustomerShortName', function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.id = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});