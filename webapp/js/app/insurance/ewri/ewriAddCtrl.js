'use strict';
app.controller('ewriAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, validationService, toaster, $stateParams, $controller) {

    $scope.vesselList = [];
    $scope.insurerList = [];
    $scope.clubList = [];
    $scope.brokerList = [];
    $scope.portList = [];
    $scope.allocationTypeList = [];

    $scope.lInsuranceMasterBean = [];
    $scope.vesselCode = '';
    $scope.ownerType = '';
    $scope.ownerName = '';

    $scope.selectedYear = new Date().getFullYear();
    console.log($scope.selectedYear);
    $scope.listOfYears = [];

    $scope.isOwned = false;
    $scope.isCharted = false;
    $scope.isEdit = false;

    $scope.ewriMasterBean = {
            insuranceTypeHMBean : {}       
    }
    
    $http.get('app/portTariffDetails/vessel?formCode=F3621').success(function(datas) {
        $scope.vesselList = datas.lPortTariffBean;
    }).error(function(data) {
    });

    function filterIns(list) {
        for (var index = 0; index < list.length; index++) {
            $scope.listOfYears.push(list[index].forYear);
        }
        $scope.lInsuranceMasterBean = $scope.lInsuranceMasterBean.concat(list);
    }

    $scope.changeOwner = function(ownerType) {
        $scope.isEdit = false;
        $scope.vesselCode = '';
        $scope.lInsuranceMasterBean = [];
        setOwnerType(ownerType);
    };

    $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;
        console.log("PORT LIST");
        console.log($scope.portList);
    }).error(function(data) {
    });

    $scope.getInsuranceMaster = function() {
        $http.get('app/insurancemaster/getinsurancemaster/' + $scope.vesselCode).success(function(data) {
            if (data.success) {
                filterIns(data.lInsuranceMasterBean);
            }
        }).error(function(data) {
        });
    };

    var watchIntVal = 0;
    $scope.$watch('vesselCode', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {

            $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {
            });
            $scope.voyage = '';
        } else {
            $scope.voyageList = [];
            $scope.voyage = '';
        }
    });

    $scope.$watch('voyageCode', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {
            $http.post('app/ewrimaster/getFromToDate?voyageCode=' + newValue).success(function(datas) {
                $scope.ewriMasterBean.insuranceTypeHMBean.fromDate = datas.ewriMasterBean.insuranceTypeHMBean.fromDate;
                $scope.ewriMasterBean.insuranceTypeHMBean.toDate = datas.ewriMasterBean.insuranceTypeHMBean.toDate;
            }).error(function(data) {
            });
        } else {
        }
    });

    if (!utilsService.isUndefinedOrNull($stateParams.vesselCode) && !utilsService.isUndefinedOrNull($stateParams.ownerType)) {
        $scope.vesselCode = $stateParams.vesselCode;
        $scope.ownerType = $stateParams.ownerType;
        $scope.isEdit = true;
    }

    // $scope.getDropDownValues();

    /** ***********Util Func***************** */

    $scope.addInsurance = function(selectedYear) {
        var yrNotExists = true;
        for ( var yearIndex in $scope.listOfYears) {
            if (selectedYear == $scope.listOfYears[yearIndex]) {
                yrNotExists = false;
            }
        }
        if (yrNotExists) {
            var index = $scope.listOfYears.length;
            $scope.listOfYears.push(selectedYear);
            var insMasterTmp = {
                forYear : selectedYear,
                vesselCode : $scope.vesselCode,
                ownerType : $scope.ownerType,
                insuranceMasterId : 0,
                insuranceTypeHMBean : {
                    insuranceTypeId : 0
                },
                insuranceTypePIBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeCLBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeLOHBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeCLASSOTBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeCLASSTWOBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeCLASSTBean : {
                    insuranceTypeId : 0
                },
                lInsuranceTypeAWRBean : [],
                lInsuranceTypeKNRLOHBean : []
            };
            $scope.lInsuranceMasterBean.push(insMasterTmp);
        } else {
            logger.logError("Data Already Exists");
        }
    };

    /** ***********************Date Validation General************************** */
    $scope.checkDates = function(toDate, fromDate) {
        var noOfDays = 0;
        if (!utilsService.isUndefinedOrNull(fromDate) && !utilsService.isUndefinedOrNull(toDate)) {
            noOfDays = moment(toDate, 'DD/MM/YYYY').diff(moment(fromDate, 'DD/MM/YYYY'), 'days');
        }
        console.log(noOfDays);
        if (noOfDays < 0) {
            toDate = fromDate = '';
            logger.logError("To date should be greater than From date");
        }
    };

    $scope.checkDates = function(toDate, fromDate) {
        var noOfDays = 0;
        if (!utilsService.isUndefinedOrNull(fromDate) && !utilsService.isUndefinedOrNull(toDate)) {
            noOfDays = moment(toDate, 'DD/MM/YYYY').diff(moment(fromDate, 'DD/MM/YYYY'), 'days');
        }
        return noOfDays;
    };

    $scope.getDropDownValues = function() {
        $http.get('app/insurancemaster/getdropdowns').success(function(data) {
            if (data.success) {
                $scope.insurerList = data.lInsurerBean;
                $scope.clubList = data.lClubBean;
                $scope.brokerList = data.lBrokerBean;
            }
        }).error(function(data) {
        });
    };
    $scope.getDropDownValues();

    $scope.saveEwri = function(ewriMasterBean, formName) {
        var ewriMasterBeanReq = {
            forYear : $scope.selectedYear,
            vesselCode : $scope.vesselCode,
            ewInType : $scope.ewInType,
            ewVoyage : $scope.voyageCode ,
            insuranceTypeCode : "EW"
        };
        ewriMasterBeanReq.insuranceTypeHMBean = angular.copy(ewriMasterBean.insuranceTypeHMBean)
        ewriMasterBeanReq.insuranceTypeHMBean = withoutCommaFilter(ewriMasterBeanReq.insuranceTypeHMBean, [ 'premiumValue', 'premiumIncreasedValue', 'premiumWarRisk', 'value', 'increasedValue',   'total' ]);
        
        if(ewid==undefined || ewid==null || ewid==''){
            $http.post('app/ewrimaster/checkOverlap', ewriMasterBeanReq).success(function(data) {
                if (data.success) {
                    $scope.saveEwriFinal(ewriMasterBeanReq);
                } else {
                    $scope.view = "The Date overlaps for the vessel. Do you want to proceed?";
                    ngDialog.openConfirm({template : 'views/insurance/ewri/ewriCheckPop' ,  preCloseCallback : 'preCloseCallbackOnScope',
                        scope : $scope}).then(function() {
                        $scope.saveEwriFinal(ewriMasterBeanReq);
                    });
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            $scope.saveEwriFinal(ewriMasterBeanReq);
        }
        
        
    };

    $scope.saveEwriFinal = function(ewriMasterBeanReq){
        $http.post('app/ewrimaster/saveinsurancemaster', ewriMasterBeanReq).success(function(data) {
            if (data.success) {
//                ewriMasterBean.insuranceMasterId = data.ewriMasterBean.insuranceMasterId;
                $state.go('app.insurance.ewri.list');
                logger.logSuccess("Successfully Saved");
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    var ewid = $location.search().ewid;
        if(ewid!=undefined && ewid!=null && ewid!=''){
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = 'app/ewrimaster/edit';
            $http({
                url : editUrl,
                params : {
                    "ewTypeId" : ewid
                },
                method : "POST",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if(data.success ){
                    $scope.ewriMasterBean.insuranceTypeHMBean = data.ewriMasterBean.insuranceTypeHMBean;
                    $scope.selectedYear = parseInt(data.ewriMasterBean.forYear);
                    $scope.vesselCode = data.ewriMasterBean.vesselCode;
                    $scope.ewInType = data.ewriMasterBean.ewInType;
                    $scope.voyageCode = data.ewriMasterBean.ewVoyage;
                    $scope.ewriMasterBean.insuranceTypeHMBean.toDate = data.ewriMasterBean.insuranceTypeHMBean.toDate;
                }else{ 
                    logger.logError('Unable to fetch!');
                }
            });
            $scope.isEdit= true;
        }
        
        $scope.calculateHMPremiumValue = function (obj){
            
            if(utilsService.isUndefinedOrNull(obj.value)){
                obj.value = 0;
            }if(utilsService.isUndefinedOrNull(obj.increasedValue)){
                obj.increasedValue=0;
            }if(utilsService.isUndefinedOrNull(obj.lohValue)){
                obj.lohValue=0;
            }if(utilsService.isUndefinedOrNull(obj.rateValue)){
                obj.rateValue=0;
            }if(utilsService.isUndefinedOrNull(obj.rateIncreasedValue)){
                obj.rateIncreasedValue=0;
            }if(utilsService.isUndefinedOrNull(obj.rateWarRisk)){
                obj.rateWarRisk=0;
            }
            if(obj.calcType=='F'){
                obj.premiumValue = obj.value * (obj.rateValue/100);
                obj.premiumIncreasedValue = obj.increasedValue * (obj.rateIncreasedValue/100);
                obj.premiumWarRisk = obj.lohValue * (obj.rateWarRisk/100);
                obj.total = obj.premiumValue+ obj.premiumIncreasedValue+ obj.premiumWarRisk;
                
                obj.ncb = obj.total*0.30;
                obj.total = obj.total-obj.ncb;
            }
          
        }
});
