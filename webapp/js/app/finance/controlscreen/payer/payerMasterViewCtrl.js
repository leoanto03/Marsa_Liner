'use strict';
app.controller('PayerMasterViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $injector, $state) {
    var $validationProvider = $injector.get('$validation');

    $scope.isShow = '';
    $scope.portList = [];
    $scope.payerList = [];
    $scope.rowCollection = [];
    $scope.countryList = [];
    $scope.locationList = [];
    $scope.currencyList = [];
    $scope.paymentCenterList = [];
    $scope.cityList = [];
    $scope.customerShortNameList = [];
    $scope.employeeList = [];
    $scope.rowCollectionFollowup = [];
    $scope.displayedCollectionFollowup = [];
    $scope.referralList = [];
    $scope.countryCodeList = [];
    
    $scope.stateList = [{ id: '01', text: 'Johor' }, { id: '02', text: 'Kedah' }, { id: '03', text: 'Kelantan' }, { id: '04', text: 'Melaka' }, { id: '05', text: 'Negeri Sembilan' },
	{ id: '06', text: 'Pahang' }, { id: '07', text: 'Pulau Pinang' }, { id: '08', text: 'Perak' }, { id: '09', text: 'Perlis' }, { id: '10', text: 'Selangor' },
	{ id: '11', text: 'Terengganu' }, { id: '12', text: 'Sabah' }, { id: '13', text: 'Sarawak' }, { id: '14', text: 'Wilayah Persekutuan Kuala Lumpur' },
	{ id: '15', text: 'Wilayah Persekutuan Labuan' }, { id: '16', text: 'Wilayah Persekutuan Putrajaya' }, { id: '17', text: 'Not Applicable' }];
    $scope.typeofCustomerList = [ {
        id : 'MLO',
        text : 'MLO'
    }, {
        id : 'PAYER',
        text : 'PAYER'
    } ];
    $scope.customerCategoryList = [ {
        id : 'CAT_A',
        text : 'CAT A'
    }, {
        id : 'CAT_B_NVOCC',
        text : 'CAT B NVOCC'
    }, {
        id : 'CAT_B_MLO',
        text : 'CAT B MLO'
    }, {
        id : 'CAT_C_SPL',
        text : 'CAT C SPL'
    }, {
        id : 'CAT_C',
        text : 'CAT C'
    } ];
    $scope.categoryWiseList = [ {
        id : 'NV1',
        text : 'NV-1'
    }, {
        id : 'NV2',
        text : 'NV-2'
    }, {
        id : 'NV3',
        text : 'NV-3'
    }, {
        id : 'NV4',
        text : 'NV-4'
    }, {
        id : 'NV5',
        text : 'NV-5'
    }, {
        id : 'MLO',
        text : 'MLO'
    }, {
        id : 'JVP',
        text : 'JVP'
    }, {
        id : 'AGENT',
        text : 'AGENT'
    } ];
    $scope.controllingAgentList = [ {
        id : 'IND',
        text : 'IND AGENT'
    }, {
        id : 'PAK',
        text : 'PAK AGENT'
    }, {
        id : 'KWT',
        text : 'KWT AGENT'
    }, {
        id : 'DMM',
        text : 'DMM AGENT'
    }, {
        id : 'CMB',
        text : 'CMB AGENT'
    }, {
        id : 'BAH',
        text : 'BAH AGENT'
    }, {
        id : 'QTR',
        text : 'QTR AGENT'
    }, {
        id : 'PKL',
        text : 'PKL AGENT'
    }, {
        id : 'SIN',
        text : 'SIN AGENT'
    }, {
        id : 'MCT',
        text : 'MCT AGENT'
    }, {
        id : 'BAB',
        text : 'BAB AGENT'
    }, {
        id : 'MUN',
        text : 'MUN AGENT'
    }, {
        id : 'DXB',
        text : 'DXB AGENT'
    } ]

    $scope.isCustomFollowEdit = false;
    var date = new Date();
    var dateString = date.getDate() + "/" + date.getMonth() + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();
    console.log(dateString);
    $scope.CustomerMasterData = {
        customerName : '',
        location : '',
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
        emailBooking : '',
        emailPricing : '',
        emailOperations : '',
        emailFinance : '',
        blRelated : "Y",
        city : '',
        attachFileGroup : "P",
        isVesselGrp : "N",
        customerShortName : '',
        address1 : '',
        typeofCustomer : '',
        telOfficeNum : '',
        telexNum : '',
        crLimit : '',
        exchangeRate : '',
        bookingCntctPrsnEmail : '',
        pricingCntctPrsnEmail : '',
        operationsCntctPrsnEmail : '',
        faxNum : '',
        vatNo : '',
        customer_category : '',
        creditCustType : "N",
        typeOfCustGrp : "P",
        depositAmt : '',
        companyTypeGrp : "",
        categoryWise : '',
        controllingAgent : '',
        customerVoyageList : [],
        customerCode : '',
        edit : false,
        legalapprove:''
    };
    $scope.tabs = [ {
        title : "Payer Details",
        active : true
    } ];
    var manager = {
        id : "Manager",
        text : "Manager"
    };
    var media = {
        id : "Media",
        text : "Media"
    };
    $scope.getListOfDropdowns = function() {
        $http.get('app/payer/getListOfDropdowns').success(function(data) {
            if (data.success == true) {
                $scope.customerShortNameList = data.customerNames;
                $scope.countryList = data.countryList;
                $scope.locationList = data.locationList;
                $scope.currencyList = data.currencyList;
                $scope.paymentCenterList = data.paymentCenterList;
                $scope.portList = data.portList;
                $scope.payerList = data.payerList;
                $scope.employeeList = data.employeeList;
                $scope.countryCodeList  = data.listCountryCodeList;
            }
        });
    };
    $scope.getListOfDropdowns();

    $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
        if (oldValue != value && !$scope.CustomerMasterEditData.isEdit) {
            $scope.getCurrency(value);
        }
    }, true);

    $scope.getCurrency = function(currencyCode) {
        $http({
            url : "app/payer/getCurrency",
            method : "GET",
            params : {
                "currencyCode" : currencyCode
            }
        }).success(function(data) {
            $scope.CustomerMasterData.exchangeRate = data;
        });
    };

    // Save
    $scope.submit = function(CustomerMasterForm, CustomerMasterData, displayedCollection) {
        $scope.Duplicate(CustomerMasterData);
    };
    $scope.success = function(message, CustomerMasterData) {
        $scope.save(CustomerMasterData);
    };
    $scope.error = function(message) {
        logger.logErrorHtml(sharedProperties.getErrorObject());
    };
    $scope.save = function(CustomerMasterData) {
        var tableEnteredData = CustomerMasterData;
        $http.post('app/payer/saveCustomer', tableEnteredData).success(function(result) {
            console.log(result);
            if (result.success) {
                if (!$scope.CustomerMasterData.edit) {
                    logger.logSuccess("Payer added successfully");
                } else {
                    logger.logSuccess("Payer updated successfully");
                }
                $location.path("/controlscreen/payer");
            } else {
                logger.logError("Payer not added");
                return false;
            }

        });
    };
    $scope.Duplicate = function(CustomerMasterData) {
        $http.post('app/payer/checkCustomerExist', CustomerMasterData).success(function(result) {
            if (result) {
                logger.logError("Payer Short Name Already Exist");
            } else {
                // $validationProvider.validate(CustomerMasterForm).success($scope.success,CustomerMasterData).error($scope.error);
                console.log(CustomerMasterData);
                $scope.save(CustomerMasterData);
            }
        });
    };
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
        $scope.isAgent = datas.agent;
    }).error(function(datas) {
    });
    $scope.CustomerMasterEditData = {
        conIdEdit : false,
        isEdit : false
    };
    // Fetch Values
    $scope.email = '';
    $scope.bookingCntctPrsnEmail = '';
    $scope.pricingCntctPrsnEmail = '';
    $scope.operationsCntctPrsnEmail = '';
    $scope.financeCntctPrsnEmail = '';
    $scope.emailif=false;
    var customerCode = $location.search().customerCode;
    if (customerCode != undefined) {
        
        // var editUrl = 'app/customer/editCustomer';
        var editUrl = 'app/payer/viewCustomer';
        $http({
            url : editUrl,
            params : {
                "customerCode" : customerCode
            },
            method : "GET",
            datatype : 'JSON',
            'Accept' : 'application/json',
            headers : {
                'Content-Type' : 'application/json'
            }

        }).success(function(data) {
            debugger
            $scope.CustomerMasterData = data;
            $scope.CustomerMasterData.fileList=data.fileList;
            if($scope.CustomerMasterData.email != null){
                $scope.emailif=true
                $scope.email =  $scope.CustomerMasterData.email.replace(/,/g , "\n");
            }
            if($scope.CustomerMasterData.bookingCntctPrsnEmail != null){
                $scope.emailif=true
                $scope.bookingCntctPrsnEmail = $scope.CustomerMasterData.bookingCntctPrsnEmail.replace(/,/g , "\n");
            }
            if($scope.CustomerMasterData.pricingCntctPrsnEmail != null){
                $scope.emailif=true
                $scope.pricingCntctPrsnEmail = $scope.CustomerMasterData.pricingCntctPrsnEmail.replace(/,/g , "\n");
            }
            if($scope.CustomerMasterData.operationsCntctPrsnEmail != null){
                $scope.emailif=true
                $scope.operationsCntctPrsnEmail = $scope.CustomerMasterData.operationsCntctPrsnEmail.replace(/,/g , "\n");
            }
            if($scope.CustomerMasterData.financeCntctPrsnEmail != null){
                $scope.emailif=true
                $scope.financeCntctPrsnEmail = $scope.CustomerMasterData.financeCntctPrsnEmail.replace(/,/g , "\n");
            }
            console.log("********$scope.CustomerMasterData");
            console.log($scope.CustomerMasterData);
        })
        $scope.CustomerMasterEditData.isEdit = true;
        $scope.CustomerMasterEditData.conIdEdit = true;
    } else {
        $scope.CustomerMasterEditData.isEdit = false;
        $scope.CustomerMasterEditData.conIdEdit = false;
    }

    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.payer');
        // $location.path("/controlscreen/customer");
    };

});