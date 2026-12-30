'use strict';
app.controller('CustomerMasterViewCtrl', function($scope, $rootScope, $http, $location, logger, $log,
        ngDialog, $modal, utilsService, sharedProperties, $injector,$state, $window) {
    var $validationProvider = $injector.get('$validation');
    
    $scope.itemsPerPage = 10;
    $scope.isShow = '';
    $scope.portList = [];
    $scope.payerList = [];
    $scope.rowCollection = [];
    $scope.countryList = [];
    $scope.currencyList = [];
    $scope.paymentCenterList = [];
    $scope.cityList=[]  ;
    $scope.customerShortNameList=[];
    $scope.employeeList = [];
    $scope.rowCollectionFollowup=[];
    $scope.displayedCollectionFollowup=[];
    $scope.referralList=[];
    $scope.typeofCustomerList=[{id:'MLO',text:'CUSTOMER'},{id:'PAYER',text:'PAYER'}];
    $scope.customerCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
                                 {id:'CAT_C',text:'CAT C'}];
    $scope.categoryWiseList=[{id:'NV1',text:'NV-1'},{id:'NV2',text:'NV-2'},{id:'NV3',text:'NV-3'},{id:'NV4',text:'NV-4'},
                             {id:'NV5',text:'NV-5'},{id:'MLO',text:'Customer'},{id:'JVP',text:'JVP'},{id:'AGENT',text:'AGENT'}];
    $scope.controllingAgentList=[{id:'IND',text:'IND AGENT'},{id:'PAK',text:'PAK AGENT'},{id:'KWT',text:'KWT AGENT'},{id:'DMM',text:'DMM AGENT'},
                             {id:'CMB',text:'CMB AGENT'},{id:'BAH',text:'BAH AGENT'},{id:'QTR',text:'QTR AGENT'},{id:'PKL',text:'PKL AGENT'},
                             {id:'SIN',text:'SIN AGENT'},{id:'MCT',text:'MCT AGENT'},{id:'BAB',text:'BAB AGENT'},{id:'MUN',text:'MUN AGENT'},{id:'DXB',text:'DXB AGENT'}]
  
    $scope.isCustomFollowEdit = false;
    var date  = new Date();
    var dateString =  date.getDate() + "/" + date.getMonth() + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();
    console.log(dateString);
    $scope.rowCollectionFollowup = [];
    $scope.customComm = {
            customCommunicate : '',
            customBound : '',
            subject : '',
            message : '',
            meetCallDate : dateString,
            customId: '',
            customCommId : '',
            referral:'',
            nextFollowUpDate:'',
            assignedTo:''
    };
    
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
            typeofCustomer : '',
            telOfficeNum : '',
            telexNum : '',
            crLimit : '',
            exchangeRate : '',
            bookingCntctPrsnEmail : '',
            pricingCntctPrsnEmail : '',
            operationsCntctPrsnEmail : '',
            faxNum : '',
            customer_category : '',
            creditCustType : "N",
            typeOfCustGrp : "P",
            depositAmt : '',
            companyTypeGrp : "",
            categoryWise : '',
            controllingAgent : '',
            customerVoyageList : [],
            customerCode:'',
            edit:false,
            legalapprove:''
        };
    $scope.calldetails={
            visitDate:'',
            contactPerson:'',
            customer:'',
            address:'',
            area:'',
            city:'',
            natureofcallGrp:'',
            callstatusGrp:''
    };
//    $scope.tabs = [
//                   {title:"Customer Details", active: true},
//                   {title:"KYC", active:false, disabled: true}
//     ];
    
    $scope.tabs = [
        { title: "Customer Details", active: true },
        { title: "KYC", active: false, disabled: true },
        { title: "CRR", active: false },
        { title: "Quote", active: false },
        { title: "Booking", active: false },
        { title: "Invoice", active: false }
    ];
    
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
                if(!$scope.CustomerMasterEditData.conIdEdit){
                    var customer = {
                            email : "",
                            polCode : "",
                            podCode : "",
                            payerCode : "",
                            checked : ""
                        };
                    $scope.rowCollection=[customer];
                }
            }
        });
    };
    $scope.getListOfDropdowns();

    $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
        if(oldValue!=value){
            $scope.getCurrency(value);
        }
    }, true);

    $scope.addRow = function() {
        var customer = {
                email : "",
                polCode : "",
                podCode : "",
                payerCode : "",
                checked : ""
            };
        $scope.rowCollection.push(customer);
    };
    $scope.addFollowUpRow = function() {
        $scope.customComm = {
                customCommunicate : '',
                customBound : '',
                subject : '',
                message : '',
                meetCallDate : dateString,
                customId: '',
                customCommId : '',
                referral:'',
                nextFollowUpDate:'',
                assignedTo:''
        };
        
       $scope.isShow = false;
        //$scope.rowCollectionFollowup.push(followUp1);
    };
    $scope.getCurrency = function(currencyCode) {
        $http({
            url : "app/customer/getCurrency",
            method : "GET",
            params : {
                "currencyCode" : currencyCode
            }
        }).success(function(data) {
            if(data.success!=false){
                $scope.CustomerMasterData.exchangeRate = data;    
            } else {
                $scope.CustomerMasterData.exchangeRate = "-";
            }            
        });
    };

      // Save
    $scope.submit = function(CustomerMasterForm, CustomerMasterData, displayedCollection) {
        CustomerMasterData.customerVoyageList=displayedCollection;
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
        $http.post('app/customer/saveCustomer', tableEnteredData).success(function(result) {
            console.log(result);
            if(result.success){
                if(!$scope.CustomerMasterData.edit){
                    logger.logSuccess("Customer added successfully");
                }else{
                    logger.logSuccess("Customer updated successfully");
                }
                $location.path("/controlscreen/customer");
            }else{
                logger.logError("Customer  not added");
                return false;
            }



        });
    };
    $scope.Duplicate = function(CustomerMasterData) {
        $http.post('app/customer/checkCustomerExist',CustomerMasterData).success(function(result) {
            if(result){
                logger.logError("Customer Short Name Already Exist");
            }else{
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
    var customerCode = $location.search().customerCode;
        if(customerCode!=undefined){
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = 'app/customer/viewCustomerWithPayer';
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
                $scope.CustomerMasterData = data;
                $scope.CustomerMasterData.fileList=data.fileList;
                console.log($scope.CustomerMasterData);
                $scope.rowCollection = $scope.CustomerMasterData.customerVoyageList;
                $scope.rowCollectionFollowup = data.customerMasterCommDetails;
                if($scope.rowCollectionFollowup.length > 0){
                    $scope.isShow = true;
                }
                 $http.get('app/customer/getCustRank?customerCode=' + customerCode).success(function(data) {
                   if(data.success){
                       $scope.CustomerMasterData.customerTeus = data.customBeann.customerTeus;
                       $scope.CustomerMasterData.customerTeusRank = data.customBeann.customerTeusRank;
                       $scope.CustomerMasterData.customerAmount = data.customBeann.customerAmount;
                       $scope.CustomerMasterData.customerRank = data.customBeann.customerRank;
                   }
                });
            })
            $scope.CustomerMasterEditData.isEdit = true;
            $scope.CustomerMasterEditData.conIdEdit = true;
        }else{
                $scope.CustomerMasterEditData.isEdit = false;
                $scope.CustomerMasterEditData.conIdEdit = false;
        }


    $scope.checkPOLPODDup = function(customerVoyage) {

        for (var i = 0; i < $scope.rowCollection.length; i++) {
            for (var j = 0; j < $scope.rowCollection.length; j++) {
                console.log($scope.rowCollection[i]);
                if (i != j) {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&$scope.rowCollection[i].polCode == $scope.rowCollection[j].polCode && $scope.rowCollection[i].podCode == $scope.rowCollection[j].podCode) {
                        logger.logError("Duplicates Of POL and POD not allowed");
                        $scope.rowCollection[j].podCode = "";
                        return false;
                    }
                } else {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&$scope.rowCollection[i].polCode == $scope.rowCollection[i].podCode) {
                        logger.logError("Same Of POL and POD not allowed");
                        $scope.rowCollection[i].podCode = "";
                        return false;
                    }
                }

            }
        }
    };

    $scope.deleteAll = function() {
        for (var i = 0; i < $scope.displayedCollection.length; i++) {
            if ($scope.displayedCollection[i].checked && $scope.displayedCollection.length > 1) {
                $scope.displayedCollection.splice(i, 1);
                $scope.rowCollection.splice(i, 1);
                i = i - 1;
            }
            if ($scope.displayedCollection.length == 1 && $scope.displayedCollection[0].checked) {
             /*   logger.logError("Atleast one POL and POD required");*/
                return false;
            }
        }
    };

    $scope.deleteFollowUpAll = function() {
        console.log($scope.displayedCollectionFollowup);
        for (var i = 0; i < $scope.rowCollectionFollowup.length; i++) {
            if ($scope.rowCollectionFollowup[i].checked && $scope.rowCollectionFollowup.length > 1) {
                $scope.rowCollectionFollowup.splice(i, 1);
                i = i - 1;
            }
            if ($scope.rowCollectionFollowup.length == 1 && $scope.rowCollectionFollowup[0].checked) {
                logger.logError("Atleast one required");
                return false;
            }
        }
    };

    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.customer');
        //$location.path("/controlscreen/customer");
    };

    /**
     * Hand the currently-loaded customer record to a fresh Payer Add page in
     * a new tab. The save flow on the payer side is left untouched - this only
     * stages the data so the form opens pre-filled and ready to be modified.
     *
     * Why localStorage: the customer record is too large for a query string
     * and ui-router stateParams do not survive a $window.open() handoff.
     * The payer-add controller reads the entry once on init and clears it.
     */
    $scope.saveAsPayer = function() {
        if (!$scope.CustomerMasterData || !$scope.CustomerMasterData.customerCode) {
            logger.logError("Customer details are still loading. Please try again in a moment.");
            return;
        }
        try {
            $window.localStorage.setItem('customerToPayerPrefill',
                angular.toJson($scope.CustomerMasterData));
        } catch (e) {
            logger.logError("Unable to prepare customer data for transfer.");
            return;
        }
        // $state.href() respects whatever URL mode the app is in (hashbang vs html5).
        // The prefillFromCustomer flag tells the payer-add controller to consume
        // the localStorage entry on init.
        var url = $state.href('app.finance.controlscreen.payer-add') + '?prefillFromCustomer=1';
        $window.open(url, '_blank');
    };

    $scope.cancelCustomDetail = function(){
        if($scope.rowCollectionFollowup.length > 0){
           // $scope.isLead = false;
            $scope.isShow = true;
        }
        else
            $state.go('app.finance.controlscreen.customer');
        
    }
    
    $scope.submitDetail = function(CommDetails){
        if(CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0 ){
        CommDetails.customId = $scope.CustomerMasterData.customerCode ;
        if(CommDetails.hasOwnProperty('meetCallDate')){
            // do this   
            var target = angular.element('#meetCallDate').children().contents()[0].value;
            CommDetails.meetCallDate = target;
          }
        if(CommDetails.hasOwnProperty('nextFollowUpDate')){
            var target = angular.element('#nextFollowUpDate').children().contents()[0].value;
            CommDetails.nextFollowUpDate = target;
            
        }
        if(CommDetails.hasOwnProperty('assignedName')){
                  if(CommDetails.assignedName == "")
                            CommDetails.assignedTo =""; 
        }
        if(!$scope.isCustomFollowEdit){
            $http.post('app/customer/saveCustomerDetail', CommDetails).success(function(result) {
                console.log(result);
                if(result.success){
                    $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                    $scope.isShow = true; 
                    logger.logSuccess("Lead Communication added successfully");
                }else{
                    $scope.isShow = true; 
                    logger.logError("Lead not added");
                    return false;
                }
            }); 
        }
        else{
            $http.post('app/customer/updateCustomerDetail', CommDetails).success(function(result) {
                console.log(result);
                if(result.success){
                    $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                    $scope.isShow = true; 
                    logger.logSuccess("Customer Communication updated successfully");
                    
                }else{
                    $scope.isShow = true; 
                    logger.logError("Customer not updated");
                    return false;
                }
            });
            $scope.isCustomFollowEdit = false;
        }
        $scope.isShow = true;
        if($scope.status == '')
        {
        $scope.status = 0;
        }
    }
        else if(CommDetails.meetCallDate.length == 0){
            logger.logError("Please Select The Meeting Call Date.");
          }  
        else{
             if(CommDetails.meetCallDate.length > 0){logger.logError("Please Assign a Refferal Name.")}
             else{logger.logError("Please Select The Meeting Call Date and Assign a Refferal Name.")}
        }   
    }
    
    $scope.editFollowRow = function(objLeadItem,index){
        $scope.isCustomFollowEdit = true;
        angular.copy(objLeadItem,$scope.customComm);
        $scope.isShow = false; 
    }
    
    $scope.deleteFollow = function(customId,index){
        ngDialog.openConfirm().then(function() { 
        var url='app/customer/deleteCustomerComm?customCommId='+index+'&customId='+customId;
        $http.get(url).success(function(data){
            if(data.success){
                logger.logSuccess("Customer Communication deleted successfully");
                $scope.rowCollectionFollowup = data.customerMasterCommDetails;
                if(!$scope.rowCollectionFollowup.length > 0)
                    $scope.addFollowUpRow(); 
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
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
    
//    $scope.fetchCrrList = function() {
//        var activeCustomerCode = $location.search().customerCode;
//        
//        if (!activeCustomerCode) {
//            logger.logError("Cannot filter requests: Customer code not identified.");
//            return;
//        }
//
//        $('.LoadingIndicator').show();
//        
//        $http({
//            url: 'app/customer/getCrrListByCustomer',
//            method: 'GET',
//            params: {
//                "customerCode": activeCustomerCode
//            }
//        })
//        .success(function(response) {
//            $('.LoadingIndicator').hide();
//            if (response && response.length > 0) {
//                $scope.crrList = angular.copy(response);
//            } else {
//                $scope.crrList = [];
//            }
//        })
//        .error(function(error) {
//            $('.LoadingIndicator').hide();
//            logger.logError("Failed to resolve localized Customer Rate Requests.");
//        });
//    };
    
    
    $scope.fetchCrrList = function() {
        var activeCustomerCode = $location.search().customerCode;
        if (!activeCustomerCode) return;

        // Break early if records have already been pulled!
        if ($scope.originalCrrCollection.length > 0) {
            $scope.applyCrrDateFilter();
            return;
        }

        $('.LoadingIndicator').show();
        $http.get('app/customer/getCrrListByCustomer?customerCode=' + activeCustomerCode)
        .success(function(response) {
            $('.LoadingIndicator').hide();
            $scope.originalCrrCollection = (response && response.length > 0) ? angular.copy(response) : [];
            $scope.applyCrrDateFilter();
        })
        .error(function() {
            $('.LoadingIndicator').hide();
            logger.logError("Failed to resolve localized Customer Rate Requests.");
        });
    };
    
    
    // Quote Data
    
    
    $scope.quoteList = [];
    $scope.displayedQuoteList = [];
    $scope.showQuoteEmptyLabel = false;

//    $scope.fetchQuoteList = function() {
//        var activeCustomerCode = $location.search().customerCode;
//        
//        if (!activeCustomerCode) {
//            logger.logError("Cannot filter quotations: Customer code not identified.");
//            return;
//        }
//
//        $('.LoadingIndicator').show();
//        $scope.showQuoteEmptyLabel = false;
//
//        $http.get('app/customer/getQuoteListByCustomer?customerCode=' + activeCustomerCode)
//            .success(function(response) {
//                $('.LoadingIndicator').hide();
//                
//                if (response && response.success === true && response.quotationList) {
//                    $scope.quoteList = angular.copy(response.quotationList);
//                } else if (angular.isArray(response)) {
//                    $scope.quoteList = angular.copy(response);
//                } else {
//                    $scope.quoteList = [];
//                }
//                
//                $scope.showQuoteEmptyLabel = $scope.quoteList.length === 0;
//            })
//            .error(function() {
//                $('.LoadingIndicator').hide();
//                $scope.quoteList = [];
//                $scope.showQuoteEmptyLabel = true;
//                logger.logError("Failed to Load Data.");
//            });
//    };

    $scope.fetchQuoteList = function() {
        var activeCustomerCode = $location.search().customerCode;
        if (!activeCustomerCode) return;

        if ($scope.originalQuoteCollection.length > 0) {
            $scope.applyQuoteDateFilter();
            return;
        }

        $('.LoadingIndicator').show();
        $http.get('app/customer/getQuoteListByCustomer?customerCode=' + activeCustomerCode)
        .success(function(response) {
            $('.LoadingIndicator').hide();
            let rawData = [];
            if (response && response.success === true && response.quotationList) {
                rawData = response.quotationList;
            } else if (angular.isArray(response)) {
                rawData = response;
            }
            $scope.originalQuoteCollection = angular.copy(rawData);
            $scope.applyQuoteDateFilter();
        })
        .error(function() {
            $('.LoadingIndicator').hide();
            logger.logError("Failed to Load Data.");
        });
    };

    // Lazy Load Booking data
    $scope.bookingList = [];
    $scope.displayedBookingList = [];
    $scope.showBookingEmptyLabel = false;

//    $scope.fetchBookingList = function() {
//        var customerCode = $location.search().customerCode;
//        
//        if (!customerCode) {
//            logger.logError("Customer code not identified.");
//            return;
//        }
//
//        $('.LoadingIndicator').show();
//        $scope.showBookingEmptyLabel = false;
//
//        $http.get('app/customer/getbookingListByCustomer?customerCode=' + customerCode + '&formCode=' + $('#form_code_id').val())
//            .success(function(response) {
//                $('.LoadingIndicator').hide();
//                
//                if (response) {
//                    if (response.success === true && response.lBookingRequest) {
//                        $scope.bookingList = angular.copy(response.lBookingRequest);
//                    } else if (angular.isArray(response)) {
//                        $scope.bookingList = angular.copy(response);
//                    } else {
//                        $scope.bookingList = [];
//                    }
//                } else {
//                    $scope.bookingList = [];
//                }
//                
//                $scope.showBookingEmptyLabel = $scope.bookingList.length === 0;
//                
//            })
//            .error(function() {
//                $('.LoadingIndicator').hide();
//                $scope.bookingList = [];
//                $scope.showBookingEmptyLabel = true;
//                logger.logError("Failed to fetch Booking records.");
//            });
//    };
    
    
    $scope.fetchBookingList = function() {
        var customerCode = $location.search().customerCode;
        if (!customerCode) return;

        if ($scope.originalBookingCollection.length > 0) {
            $scope.applyBookingDateFilter();
            return;
        }

        $('.LoadingIndicator').show();
        $http.get('app/customer/getbookingListByCustomer?customerCode=' + customerCode + '&formCode=' + $('#form_code_id').val())
        .success(function(response) {
            $('.LoadingIndicator').hide();
            let rawData = [];
            if (response && response.success === true && response.lBookingRequest) {
                rawData = response.lBookingRequest;
            } else if (angular.isArray(response)) {
                rawData = response;
            }
            $scope.originalBookingCollection = angular.copy(rawData);
            $scope.applyBookingDateFilter();
        })
        .error(function() {
            $('.LoadingIndicator').hide();
            logger.logError("Failed to fetch Booking records.");
        });
    };

    // Lazy Load Invoice data
    $scope.invoiceList = [];
    $scope.displayedInvoiceList = [];
    $scope.showInvoiceEmptyLabel = false;

//    $scope.fetchInvoiceList = function() {
//        var activeCustomerCode = $location.search().customerCode;
//        
//        if (!activeCustomerCode) {
//            logger.logError("Cannot filter invoices: Customer code not identified.");
//            return;
//        }
//
//        $('.LoadingIndicator').show();
//        $scope.showInvoiceEmptyLabel = false;
//
//        $http.get('app/customer/getInvoiceListByCustomer?customerCode=' + activeCustomerCode)
//            .success(function(response) {
//                $('.LoadingIndicator').hide();
//                
//                if (response && response.success === true && response.invoiceBean) {
//                    angular.forEach(response.invoiceBean, function(row, index) {
//                        if (row.otherbl != null && row.otherbl != '') {
//                            response.invoiceBean[index].blno = row.blno + ',' + row.otherbl;
//                        }
//                    });
//                    $scope.invoiceList = angular.copy(response.invoiceBean);
//                } else {
//                    $scope.invoiceList = [];
//                }
//                
//                $scope.showInvoiceEmptyLabel = $scope.invoiceList.length === 0;
//            })
//            .error(function() {
//                $('.LoadingIndicator').hide();
//                $scope.invoiceList = [];
//                $scope.showInvoiceEmptyLabel = true;
//                logger.logError("Failed to resolve customer invoice logs.");
//            });
//    };
    
    
    $scope.fetchInvoiceList = function() {
        var activeCustomerCode = $location.search().customerCode;
        if (!activeCustomerCode) return;

        if ($scope.originalInvoiceCollection.length > 0) {
            $scope.applyInvoiceDateFilter();
            return;
        }

        $('.LoadingIndicator').show();
        $http.get('app/customer/getInvoiceListByCustomer?customerCode=' + activeCustomerCode)
        .success(function(response) {
            $('.LoadingIndicator').hide();
            let rawData = [];
            if (response && response.success === true && response.invoiceBean) {
                angular.forEach(response.invoiceBean, function(row, index) {
                    if (row.otherbl != null && row.otherbl != '') {
                        response.invoiceBean[index].blno = row.blno + ',' + row.otherbl;
                    }
                });
                rawData = response.invoiceBean;
            }
            $scope.originalInvoiceCollection = angular.copy(rawData);
            $scope.applyInvoiceDateFilter();
        })
        .error(function() {
            $('.LoadingIndicator').hide();
            logger.logError("Failed to resolve customer invoice logs.");
        });
    };
    
    
    $scope.originalCrrCollection = [];
    $scope.originalQuoteCollection = [];
    $scope.originalBookingCollection = [];
    $scope.originalInvoiceCollection = [];

    // Date range inputs matched to template models
    $scope.tabDateFilter = {
        crr:     { fromDate: '', toDate: '' },
        quote:   { fromDate: '', toDate: '' },
        booking: { fromDate: '', toDate: '' },
        invoice: { fromDate: '', toDate: '' }
    };
    
    // Date Filter
    
 // Utility date conversion logic to handle typical DD/MM/YYYY database strings safely
    function parseTabDate(dateStr) {
        if (!dateStr) return null;
        var parts = dateStr.split(" ")[0].split("/"); 
        if (parts.length === 3) {
            return new Date(parseInt(parts[2], 10), parseInt(parts[1], 10) - 1, parseInt(parts[0], 10));
        }
        var fallback = Date.parse(dateStr);
        return isNaN(fallback) ? null : new Date(fallback);
    }
    
    function parseInvoiceDate(dateStr) {
        if (!dateStr) return null;

        var separator = dateStr.indexOf('/') > -1 ? '/' : '-';

        var parts = dateStr.split(separator);

        if (parts.length !== 3) return null;

        return new Date(
            parseInt(parts[2], 10),
            parseInt(parts[1], 10) - 1,
            parseInt(parts[0], 10)
        );
    }

    // 1. CRR Local Filter Logic
    $scope.applyCrrDateFilter = function () {
        var fDateStr = angular.element('#crrFromDate').children().contents()[0] ? angular.element('#crrFromDate').children().contents()[0].value : '';
        var tDateStr = angular.element('#crrToDate').children().contents()[0] ? angular.element('#crrToDate').children().contents()[0].value : '';
        
        var fromDate = parseTabDate(fDateStr);
        var toDate = parseTabDate(tDateStr);
        if (fromDate) fromDate.setHours(0,0,0,0);
        if (toDate) toDate.setHours(23,59,59,999);

        $scope.displayedCrrList = $scope.originalCrrCollection.filter(function(item) {
            var itemDate = parseTabDate(item.quotatondt);
            if (!itemDate) return true;
            
            let fromMatch = !fromDate || itemDate >= fromDate;
            let toMatch = !toDate || itemDate <= toDate;
            return fromMatch && toMatch;
        });

        $scope.crrList = angular.copy($scope.displayedCrrList);
    };

    // 2. Quote Local Filter Logic
    $scope.applyQuoteDateFilter = function () {
        var fDateStr = angular.element('#quoteFromDate').children().contents()[0] ? angular.element('#quoteFromDate').children().contents()[0].value : '';
        var tDateStr = angular.element('#quoteToDate').children().contents()[0] ? angular.element('#quoteToDate').children().contents()[0].value : '';
        
        var fromDate = parseTabDate(fDateStr);
        var toDate = parseTabDate(tDateStr);
        if (fromDate) fromDate.setHours(0,0,0,0);
        if (toDate) toDate.setHours(23,59,59,999);

        $scope.displayedQuoteList = $scope.originalQuoteCollection.filter(function(item) {
            var itemDate = parseTabDate(item.quotatondt);
            if (!itemDate) return true;
            
            let fromMatch = !fromDate || itemDate >= fromDate;
            let toMatch = !toDate || itemDate <= toDate;
            return fromMatch && toMatch;
        });

        $scope.quoteList = angular.copy($scope.displayedQuoteList);
        $scope.showQuoteEmptyLabel = $scope.quoteList.length === 0;
    };

    // 3. Booking Local Filter Logic
    $scope.applyBookingDateFilter = function () {
        var fDateStr = angular.element('#bookingFromDate').children().contents()[0] ? angular.element('#bookingFromDate').children().contents()[0].value : '';
        var tDateStr = angular.element('#bookingToDate').children().contents()[0] ? angular.element('#bookingToDate').children().contents()[0].value : '';
        
        var fromDate = parseTabDate(fDateStr);
        var toDate = parseTabDate(tDateStr);
        if (fromDate) fromDate.setHours(0,0,0,0);
        if (toDate) toDate.setHours(23,59,59,999);

        $scope.displayedBookingList = $scope.originalBookingCollection.filter(function(item) {
            var itemDate = parseTabDate(item.bookReqDt);
            if (!itemDate) return true;
            
            let fromMatch = !fromDate || itemDate >= fromDate;
            let toMatch = !toDate || itemDate <= toDate;
            return fromMatch && toMatch;
        });

        $scope.bookingList = angular.copy($scope.displayedBookingList);
        $scope.showBookingEmptyLabel = $scope.bookingList.length === 0;
    };

    // 4. Invoice Local Filter Logic
    $scope.applyInvoiceDateFilter = function () {
        var fDateStr = angular.element('#invoiceFromDate').children().contents()[0] ? angular.element('#invoiceFromDate').children().contents()[0].value : '';
        var tDateStr = angular.element('#invoiceToDate').children().contents()[0] ? angular.element('#invoiceToDate').children().contents()[0].value : '';
        
        var fromDate = parseInvoiceDate(fDateStr);
        var toDate = parseInvoiceDate(tDateStr);
        if (fromDate) fromDate.setHours(0,0,0,0);
        if (toDate) toDate.setHours(23,59,59,999);

        // Always filter out from the clean master original array database copy
        $scope.invoiceList = $scope.originalInvoiceCollection.filter(function(item) {
            var itemDate = parseInvoiceDate(item.invoiceDate);
            if (!itemDate) return true; 
            
            let fromMatch = !fromDate || itemDate >= fromDate;
            let toMatch = !toDate || itemDate <= toDate;
            return fromMatch && toMatch;
        });

        $scope.showInvoiceEmptyLabel = $scope.invoiceList.length === 0;
    };
    
    // reset
    
 // 1. CRR Reset Handler
    $scope.resetCrrDateFilter = function() {
        angular.element('#crrFromDate').children().contents()[0].value = '';
        angular.element('#crrToDate').children().contents()[0].value = '';
        $scope.tabDateFilter.crr.fromDate = '';
        $scope.tabDateFilter.crr.toDate = '';
        $scope.displayedCrrList = angular.copy($scope.originalCrrCollection);
        $scope.crrList = angular.copy($scope.originalCrrCollection);
    };

    // 2. Quote Reset Handler
    $scope.resetQuoteDateFilter = function() {
        angular.element('#quoteFromDate').children().contents()[0].value = '';
        angular.element('#quoteToDate').children().contents()[0].value = '';
        $scope.tabDateFilter.quote.fromDate = '';
        $scope.tabDateFilter.quote.toDate = '';
        $scope.displayedQuoteList = angular.copy($scope.originalQuoteCollection);
        $scope.quoteList = angular.copy($scope.originalQuoteCollection);
        $scope.showQuoteEmptyLabel = $scope.quoteList.length === 0;
    };

    // 3. Booking Reset Handler
    $scope.resetBookingDateFilter = function() {
        angular.element('#bookingFromDate').children().contents()[0].value = '';
        angular.element('#bookingToDate').children().contents()[0].value = '';
        $scope.tabDateFilter.booking.fromDate = '';
        $scope.tabDateFilter.booking.toDate = '';
        $scope.displayedBookingList = angular.copy($scope.originalBookingCollection);
        $scope.bookingList = angular.copy($scope.originalBookingCollection);
        $scope.showBookingEmptyLabel = $scope.bookingList.length === 0;
    };

    // 4. Invoice Reset Handler
    $scope.resetInvoiceDateFilter = function() {
        angular.element('#invoiceFromDate').children().contents()[0].value = '';
        angular.element('#invoiceToDate').children().contents()[0].value = '';
        $scope.tabDateFilter.invoice.fromDate = '';
        $scope.tabDateFilter.invoice.toDate = '';
        $scope.displayedInvoiceList = angular.copy($scope.originalInvoiceCollection);
        $scope.invoiceList = angular.copy($scope.originalInvoiceCollection);
        $scope.showInvoiceEmptyLabel = $scope.invoiceList.length === 0;
    };
});