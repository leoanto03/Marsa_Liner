'use strict';
app.controller('danaosPurchaseInvoiceEditCtrl', function($scope, $rootScope,sharedProperties, logger,$http,$filter, $location,$stateParams, validationService, toaster) {
        $scope.purchaseInvoiceData = {
               puchaseInvoiceNo :'',
               puchaseInvoiceDate :'',
               partyInvoiceNo :'',
               currency :'',
               description :'',
               supplier :'',
               partyInvoiceDate :'',
               exchangeRate:'',
               bcAmount:'',
               purchaseOrderNo :'',
               dueDate :'',
               company :'',
               tcAmount:'',
               purchaseInvoiceDetail : [],
               pOList:[],
               subAccountCodeList:[]
        };
        $scope.accountListData=[];
        $scope.subAccountListData=[];
        $scope.companyList = [];
        $scope.supplierList = [];
        $scope.purchaseOrderList = [];
        $scope.currencyList =[];
        $scope.supplierCur = [];
        $scope.purchaseCur = [];
        $scope.isEdit =false;
        $scope.isOnChange=false;
        
        // code added for attribute listing
        $scope.voyageList =[];
        $scope.vesselList =[];
        $scope.sectorList = [];
        $scope.employeeList = [];
        $scope.portList = [];
        $scope.departmentList = [];
        $scope.agentList = [];
        $scope.countryList =[];
        $scope.customerList = [];
        $scope.companyList = [];
        $scope.designationList = [];
       


        $('#pi_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        $('#party_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
         $('#du_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd;
        }
        if (mm < 10) {
            mm = '0' + mm;
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
        $scope.purchaseInvoiceData.partyInvoiceDate = today;
        $scope.purchaseInvoiceData.dueDate = today;
        

        $scope.loadTable = function() {
              var table = {};
              table = {
                  siNo: 1,
                  subGrpCode :'',
                  accountHeadCode : '',
                  subAccountCode:'',
                  shortDetail : '',
                  currency : '',
                  exchangeRate : '',
                  bcAmount : '',
                  tcAmount : '',
                  voyageCode : '',
                  vesselCode : '',
                  sectorCode : '',
                  employeeCode :'',
                  portCode :'',
                  portSequence :'',
                  departmentCode :'',
                  agentCode :'',
                  countryCode :'',
                  customerCode:'',
                  supplierCode:'',
                  designationCode:'',
                  costCenter :'',
                  companyCode:'',
                  quantityGO:'',
                  quantityFO:'',
                  isVoyage :false,
                  isVessel :false,
                  isService:false,
                  isEmployee:false,
                  isPort:false,
                  isDepartment:false,
                  isAgent:false,
                  isLocation:false,
                  isCustomer:false,
                  isSupplier:false,
                  isDesignation:false,
                  isCostCenter:false,
                  isCompany:false,
                  isQuantityGO:false,
                  isQuantityFO:false,
                  isPortSequence:false,
                  isSubAccountCode:false,
                  attributeList :[],
                  subAccountCodeList:[]
               };

              $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
              
          }

          $scope.loadTable();


          $scope.addRow = function(purchaseInvoiceDetail) {
              var len = purchaseInvoiceDetail.length;
              var table = {
                      siNo: 1,
                      subGrpCode :'',
                      accountHeadCode : '',
                      subAccountCode:'',
                      shortDetail : '',
                      currency : '',
                      exchangeRate : '',
                      bcAmount : '',
                      tcAmount : '',
                      voyageCode : '',
                      vesselCode : '',
                      sectorCode : '',
                      employeeCode :'',
                      portCode :'',
                      portSequence :'',
                      departmentCode :'',
                      agentCode :'',
                      countryCode :'',
                      customerCode:'',
                      supplierCode:'',
                      designationCode:'',
                      costCenter :'',
                      companyCode:'',
                      quantityGO:'',
                      quantityFO:'',
                      isVoyage :false,
                      isVessel :false,
                      isService:false,
                      isEmployee:false,
                      isPort:false,
                      isDepartment:false,
                      isAgent:false,
                      isLocation:false,
                      isCustomer:false,
                      isSupplier:false,
                      isDesignation:false,
                      isCostCenter:false,
                      isCompany:false,
                      isQuantityGO:false,
                      isQuantityFO:false,
                      isPortSequence:false,
                      isSubAccountCode:false,
                      attributeList :[],
                      subAccountCodeList:[]
                   };
              table.siNo = len+1;
              purchaseInvoiceDetail.push(table);
              
          };


          $scope.removeRow = function(purchaseInvoiceDetail) {
              $scope.tablerow = [];
              angular.forEach(purchaseInvoiceDetail, function(row, index) {
                  var check = row.select;
                  console.log(index);
                  if (check == undefined || check == "") {
                      $scope.tablerow.push(row);
                  } else {

                  }
              });
              $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

          };

        $scope.cancel = function() {
              $location.path("/danaosToSimaMigration/list");
        };


        $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
            debugger;
            if (newValue != '' && newValue != undefined) {
                $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                    $scope.supplierCur = datas;
                    $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                    $http.get('app/commonUtility/getExchangeRate?currencyCode='+$scope.purchaseInvoiceData.currency).success(function(data) {
                        debugger;
                        $scope.purchaseInvoiceData.exchangeRate=data;
                    }).error(function(data) {
                    });
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                $scope.supplierCur = [];
                $scope.purchaseInvoiceData.currency = '';
                $scope.purchaseInvoiceData.exchangeRate = '';
            }
       });

        $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
            debugger;
            if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
                $scope.companyCurrency=datas.CurrencyCode;
                }).error(function(datas) {
            });
            }
       });
        
        // Drop Down Functionality

       $scope.getDropdownvalue = function() {
           
         /*  $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
               $scope.companyList = datas;
               var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
               $scope.purchaseInvoiceData.company=foundItemDest.id;
               }).error(function(datas) {
           });*/
           $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
               $scope.companyList = datas;
               console.log("Kathir Check Data")
               console.log(datas);
               var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
               $scope.purchaseInvoiceData.company=foundItemDest.id;
               }).error(function(datas) {
           });
           
           $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
               $scope.supplierList = datas;
               }).error(function(datas) {
           });
           
           $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
               $scope.purchaseOrderList = datas;
               }).error(function(datas) {
           });

          $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
               $scope.accountList = datas;
               $scope.accountListData.push($scope.accountList);

               }).error(function(datas) {
           });

          $http.get('app/purchaseinvoice/getSubAccountList').success(function(datas) {
              $scope.subAccountList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
              $scope.currencyList = datas;
              }).error(function(datas) {
          });
         

          // code added for attribute dropdown list
          
          $http.get('app/commonUtility/getVoyageList').success(function(datas) {
              $scope.voyageList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getVesselList').success(function(datas) {
              $scope.vesselList = datas;
              }).error(function(datas) {
          });

          $http.get('app/commonUtility/getSectorList').success(function(datas) {
              $scope.sectorList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
              $scope.employeeList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getPortList').success(function(datas) {
              $scope.portList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
              $scope.departmentList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getAgentList').success(function(datas) {
              $scope.agentList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getCountryList').success(function(datas) {
              $scope.countryList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getCustomerList').success(function(datas) {
              $scope.customerList = datas;
              }).error(function(datas) {
          });
          
          $http.get('app/commonUtility/getDesignationList').success(function(datas) {
              $scope.designationList = datas;
              }).error(function(datas) {
          });

       };

       $scope.getDropdownvalue();

       $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
           debugger;
           var totalBCAmount=0.0,totalTCAmount=0.0;
           angular.forEach(purchanceInvoiceDetail, function(row, index) {
               totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
               totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
           });
           $scope.totalTCAmount = totalTCAmount;
           $scope.totalBCAmount = totalBCAmount;
       };

       $scope.amountCalculation= function(localAmount){
           $scope.purchaseInvoiceData.tcAmount = (parseFloat(localAmount, 10) * parseFloat($scope.purchaseInvoiceData.exchangeRate)).toFixed(2);
       }

       $scope.amountLocalCalculation= function(USDAmount){
           $scope.purchaseInvoiceData.bcAmount =  (parseFloat(USDAmount, 10) / parseFloat($scope.purchaseInvoiceData.exchangeRate)).toFixed(2);
       }

       $scope.amountCalculationBCTable= function(bcamount,index,row){
           row.bcAmount =parseFloat(bcamount);
           row.tcAmount = (parseFloat(bcamount, 10) * parseFloat(row.exchangeRate)).toFixed(2);
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }

       $scope.amountCalculationTCTable= function(tcamount,index,row){
           if(tcamount!=undefined && tcamount!=null && tcamount !='' && tcamount!='NaN'){
           row.tcAmount =parseFloat(tcamount);
           row.bcAmount = (parseFloat(tcamount, 10) / parseFloat(row.exchangeRate)).toFixed(2);
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }

       // save functionality

       debugger;
       var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo;
       if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
           $scope.edit=false;
       }else{
           // fetching edit details
           $scope.edit=true;
           $http.get('app/danaostosimamigration/getPurchaseInvoiceDetail?purchaseInvoiceNo='+purchaseInvoiceNo).success(function(data) {
               
               console.log("PIN Data");
               console.log(data);
               debugger;
               $scope.subAccountList=data.subAccountCodeList;
               $scope.purchaseOrderList= data.pOList;
               
               console.log($scope.purchaseOrderList);
               $scope.purchaseInvoiceData = data;
               console.log($scope.purchaseInvoiceData);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }).error(function(data) {
           });
       }
       
       $scope.onSubmit = function(purchaseInvoiceForm,purchaseInvoiceData) {
           console.log($scope.purchaseInvoiceData);
           $scope.purchaseInvoiceData.puchaseInvoiceDate = $('#purchase_invoice_date').val();
           $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
           $scope.purchaseInvoiceData.dueDate = $('#due_date').val();

           if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
               $scope.save();
           } else {
               toaster.pop('error', "Please fill the required fields", 
                       logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
           }
       };
       
       
       $scope.save = function(){
           if(!$scope.edit){
               if(($scope.totalBCAmount==$scope.purchaseInvoiceData.bcAmount)){
                   $http.post('app/danaostosimamigration/savePurInv', $scope.purchaseInvoiceData).success(function(result) {
                   if (result == false) {
                       logger.logError("Purchase Invoice Already Exist");
                   } else {
                       $location.path("/danaosToSimaMigration/list");
                       logger.logSuccess("Purchase Invoice added successfully");
                   }

               }).

               error(function(data) {
                   console.log(data);
               });
               }
               else
                   logger.logError("Amount Should Be Same");
           }else{
               // update
               
               if(($scope.totalBCAmount==$scope.purchaseInvoiceData.bcAmount)){
                   $http.post('app/purchaseinvoice/updatePurchaseInvoice', $scope.purchaseInvoiceData).success(function(result) {
                       if (result == false) {
                           logger.logError("Failed to update");
                       } else {
                           $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                           logger.logSuccess("Purchase Invoice updated successfully");
                       }

                   }).

                   error(function(data) {
                       console.log(data);
                   });
                   }
               else
                   logger.logError("Amount Should Be Same");
           }
       }

});

app.controller('tableCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            
                if(newValue == '10080001'){
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                        debugger;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
                        }).error(function(datas) {
                    });
                }else if(newValue == '20010001'){
                    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList=[];
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=false;
                }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                debugger;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.edit || $scope.isOnChange){
                    
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vesselCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].employeeCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portSequence='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].departmentCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].agentCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].countryCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].customerCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].supplierCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].designationCode='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].costCenter='';
                // commented for inter-company transaction
                /*$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode='';*/
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityGO='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityFO='';
                }
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyage=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVessel=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isService=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployee=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPort=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartment=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgent=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomer=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplier=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignation=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenter=false;
                // commented for inter-company transaction
                /*$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=false;*/
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if(row.attributeName == "Voyage"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
             
                
            angular.forEach($scope.accountList, function(value, indexs) {
                if(newValue == value.accountHeadCode){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=value.currency;
                    // get exchange rate for currency
                    $http.get('app/commonUtility/getExchangeRate?currencyCode='+value.currency).success(function(data) {
                        debugger;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                    }).error(function(data) {
                    });
                    
                }
            });
        }else{
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = [];
        }
    });
    
    /*Voyage On Change...............*/
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {

            angular.forEach($scope.voyageList, function(value, indexs) {
                debugger;
                if(newValue == value.voyageCode){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vesselCode=value.vesselCode;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=value.sectorCode;
                }
            });
        }else{
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vesselCode='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode='';
        }
    });
    
});
