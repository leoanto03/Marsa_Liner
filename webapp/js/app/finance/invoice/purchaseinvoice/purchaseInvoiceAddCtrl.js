'use strict';
app.controller('purchaseInvoiceAddCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller,LocalCurrencyExRate) {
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
               localAmount : '',
               purchaseOrderNo :'',
               dueDate :'',
               isDueDate: false,
               company :'',
               tcAmount:'',
               filename:'',
               purchaseInvoiceDetail : [],
               purInvDueDateDtls:[],
               pOList:[],
               subAccountCodeList:[],
               files:[],
               fileList:[],
               msaFlag : false,
               addblock : false,
               tradeflag:false,
               lockedvoyages:false
      
        };
        $scope.isMultiDueDate=false;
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
        $scope.jvtypeList = [];
        
        
        $('#oprDiv').hide();
        
        $http.post('app/dashboard/getUserObj').success(function(datas) { 
            $scope.userDetails=datas;
        }).error(function(datas) {
        });
        
        var value = new Date().toLocaleDateString('en-GB');

   	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
       
        $rootScope.uploadFile = function(element) {
				const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
            $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
            $scope.excelfile = element.files[0];
            //special character with file name changes //
           
            var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
            $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
           
           
           // $scope.excelfile.name = element.files[0].name.replaceAll("#","_");
        }
        $scope.files=[];
       
        $scope.adduploadfiles = function() {
            var obj = []
            $scope.purchaseInvoiceData.addblock=true;
            if ($scope.checkundefined($scope.excelfile)) {
                logger.logError("Please select the file");
            } else {
                if($scope.purchaseInvoiceData.fileList==null){
                    $scope.purchaseInvoiceData.fileList = [];
                }
                obj = $filter('filter')($scope.purchaseInvoiceData.fileList, {
                    filename : $scope.excelfile.name
                }, true);
            }

            var file = $scope.excelfile.name.split('.').pop();
            var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,eml,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG,EML';
            if (!ext.includes(file)) {
                logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
                $scope.objCBReceipt.files = [];
                $scope.excelfile.name = '';
                $scope.excelfile = '';
            }
            
            if (obj != undefined && obj.length > 0) {
                logger.logError($scope.excelfile.name + " same file already added");
            }else {
                var frmData = new FormData();
                frmData.append("file", $scope.excelfile);
                $.ajax({
                    type: "POST",
                    url: "app/commonUtility/validateFile",
                    data: frmData,
                    contentType: false,
                    processData: false,
                    success: function(result) {
                        if (!result.success) {
                            logger.logError(result.message);
                        } else {
                            $timeout(function() {
                                $scope.files.push($scope.excelfile);
                                $scope.purchaseInvoiceData.fileList.push({
                                    filename: $scope.excelfile.name,
                                    filepath: '',
                                    invoiceno: ''
                                });
                            }, 1000);
                        }
                    }
                });

            }
           
        }
       
        $scope.deleteuploadfiles = function(filelist,filename,index) {
            $scope.tempfiles = [];
            $scope.tempfilename = [];
            $scope.purchaseInvoiceData.filename = filename;
            console.log($scope.purchaseInvoiceData);
            angular.forEach($scope.files, function(row, index) {
                if (filename != row.name) {
                    $scope.tempfiles.push(row);
                }

            });
            
             var myURL = 'app/purchaseinvoice/deleteFile';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.purchaseInvoiceData,
        }).success(function(data) {
            if (data == true) {
                angular.forEach(filelist, function(row, index) {
               if (filename != row.filename) {
                    $scope.tempfilename.push(row);
                }

            });
            }
        })
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
            $scope.files = $scope.tempfiles;
            $scope.purchaseInvoiceData.fileList = $scope.tempfilename;

        }
        $scope.checkundefined = function(value) {
            var invalid = false;
            if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
                invalid = true;
            }
            return invalid;

        }
        

       
        
 /*
     * $("#pi_date").on("dp.change", function(e) { console.log(e) var from =
     * e.date._i.y; if(from<2017){ logger.logError("Account closed for year
     * "+from); $("#purchase_invoice_date").val('');
     *  }
     * 
     * });
     */
        
        $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
        
        if(window.localStorage.getItem('purchaseIv')==$scope.currentURL){
            alert('window ' + $scope.currentURL + ' is already opened');
           // window.focus();
            // window.open($rootScope.currentURL,'_self').close();
          
           // window.close();
           // localStorage.removeItem('purchaseIv');
        }else{
            window.localStorage.setItem('purchaseIv', $scope.currentURL);
            // window.localStorage.removeItem('purchaseIv');
        }
        $(window).unload(function(){
          // debugger;
           // alert("INSIDE UNLOAD")
             localStorage.removeItem('purchaseIv');
           });
        
       /*
         * $scope.getloggedcompany = function(){
         * $http.get('app/cashbankreceipt/getloggedcompany').success(function(data) {
         * $scope.userCompanyCode = data.companyCode; console.log("code"
         * +$scope.userCompanyCode ) //code added to control 2016
         * if($scope.userCompanyCode == 'C0001') {
         * 
         * console.log("Company Code") console.log($scope.userCompanyCode)
         * $("#pi_date").on("dp.change", function(e) { console.log(e) var from =
         * e.date._i.y; if(from<2017){ logger.logError("Account closed for year
         * "+from); $("#purchase_invoice_date").val('');
         *  }
         * 
         * });
         *  } }); } $scope.getloggedcompany();
         * 
         * 
         * 
         */
     /*   $('#purchase_invoice_date').datetimepicker({
            minDate: "01/01/2016",
            format : 'DD/MM/YYYY',
            pickTime: false
        });*/
        
      /*  $(function() {
            var year = (new Date).getFullYear();
            $( "#puchaseInvoiceDate" ).datetimepicker({
                minDate: new Date(year, 0, 1),
                maxDate: new Date(year, 11, 31),
                format : 'DD/MM/YYYY',
            pickTime: false
            });
        });*/
        $('#party_invoice_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        $timeout(function() {
            $("#txtDueDate").datetimepicker({
                minDate: "01/01/2016",
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);

         $scope.getCurrentDate=function(){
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
             /*$scope.checkDatesCL = function(puchaseInvoiceDate){
                 var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                 $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+$scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(datas) {
                     if(datas){
                         logger.logError("Account closed for year "+ res[2]);
                         $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                     }
                 })
             }*/
             
             $scope.$watch('purchaseInvoiceData.company', function(value, oldValue) {
            	 if($scope.userDetails.userId=='E956' && $scope.purchaseInvoiceData.company=='C0028'){
                  	$scope.purchaseInvoiceData.tradeflag=true
                  }
             });
             
             
             $scope.$watch('purchaseInvoiceData.puchaseInvoiceDate', function(value, oldValue) {
                 if (value != '' && value != undefined) {
                	 
                	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
                			    $scope.localCurrencyExRate = datas
                			});

                	 
                     var res = value.split("/");
                      if($scope.purchaseInvoiceData.company!=null && $scope.purchaseInvoiceData.company!='' && $scope.purchaseInvoiceData.company!=undefined){
                             $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.purchaseInvoiceData.puchaseInvoiceDate+"&company="+$scope.purchaseInvoiceData.company).success(function(datas) {
                                 if(datas){
                                     var res =$scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                                     logger.logError("Account closed for year"+'\n'+ res[2]);
                                     $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                                 }else{
                                     
                                     let today = new Date();
                                     let fiveDaysAgo = new Date(today);
                                     fiveDaysAgo.setDate(today.getDate() - 0);
                       
                                     
                                     const formatDate = (date) => {
                                         let day = String(date.getDate()).padStart(2, '0');
                                         let month = String(date.getMonth() + 1).padStart(2, '0');
                                         let year = date.getFullYear();
                                         return `${day}/${month}/${year}`;
                                       };
                                       
                                       let todayFormatted = formatDate(today);
                                       let fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                                     
                                     
                                  
                                       function stringToDate(_date,_format,_delimiter)
                                       {
                                                   var formatLowerCase=_format.toLowerCase();
                                                   var formatItems=formatLowerCase.split(_delimiter);
                                                   var dateItems=_date.split(_delimiter);
                                                   var monthIndex=formatItems.indexOf("mm");
                                                   var dayIndex=formatItems.indexOf("dd");
                                                   var yearIndex=formatItems.indexOf("yyyy");
                                                   var month=parseInt(dateItems[monthIndex]);
                                                   month-=1;
                                                   var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                                   return formatedDate;
                                       }

                                       stringToDate("17/9/2014","dd/MM/yyyy","/");
                                       stringToDate("9/17/2014","mm/dd/yyyy","/")
                                       stringToDate("9-17-2014","mm-dd-yyyy","-")
                                     
                                       var date1 = stringToDate($scope.purchaseInvoiceData.puchaseInvoiceDate, "dd/MM/yyyy", "/");
                                       var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                                       
                                       
                                   /*  if($scope.userDetails.userId != 'E739'){
                                if((date1<date2 || date1>date2) && !$scope.edit){
                                    logger.logError("System will not allow backdated entry.");
                                    $scope.purchaseInvoiceData.puchaseInvoiceDate='';
                                }
                                     }*/
                                     var resd =$scope.purchaseInvoiceData.puchaseInvoiceDate;
                                     var res =$scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                                     var year = (new Date).getFullYear();
                                     if(res[2]>year){
                                         logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                         $scope.purchaseInvoiceData.puchaseInvoiceDate = oldValue;
                                     }
                                 }
                             })
                         }else{
                             $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                                 if(datas){
                                     logger.logError("Account closed for year"+'\n'+ res[2]);
                                     $scope.purchaseInvoiceData.puchaseInvoiceDate= oldValue;
                                 }
                             })
                         } 
                     }
                 
                
                  
             });
         
     }
        
         $scope.getCurrentDate();
        
        /**
         * load Detail Table
         */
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
                  localAmt : '',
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
                  assetCode:'',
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
                  isJvType:false,
                  vatCheck:true,
                  vatOption:'0',
                  vatTaxPercent:'0',
                  vatTaxAcctCode:'10090023',
                  vatTaxAcctName:'AE VAT ZERO',
                  vatTaxExcRate:3.6725,
                  vatTaxAmount:0,
                  vatTaxBcAmount:0,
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
                      localAmt : '',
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
                      companyCode:$scope.purchaseInvoiceData.company,
                      quantityGO:'',
                      quantityFO:'',
                      assetCode:'',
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
                      vatCheck:true,
                      vatOption:'0',
                      vatTaxPercent:'0',
                      vatTaxAcctCode:'10090023',
                      vatTaxAcctName:'AE VAT ZERO',
                      vatTaxExcRate:3.6725,
                      vatTaxAmount:0,
                      vatTaxBcAmount:0,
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
                  }
              });
              $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

          };
          
          $scope.removeRow = function(purchaseInvoiceDetail) {
              $scope.tablerow = [];
              angular.forEach(purchaseInvoiceDetail, function(row, index) {
                  var check = row.select;
                  console.log(index);
                  if (check == undefined || check == "") {
                      $scope.tablerow.push(row);
                  }
              });
              $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

          };

        $scope.cancel = function() {
              $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
        };

        $scope.$watch('purchaseInvoiceData.company', function (newVal) {
            if (newVal) {
                angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function (row) {
                    if (!row.companyCode) {
                        row.companyCode = newVal;
                    }
                });
            }
        });
        
        $scope.isFeederCompanyCurrency=false;
        
        $scope.currencyObj = {fromCurrency:0, toCurrency:0,exchangeRate:0.0}
        
        $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
            debugger;
            if(!$scope.edit){
                if (newValue != '' && newValue != undefined) {
                    $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                        debugger;
                        $scope.supplierCur = datas;
                        $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                        $scope.purchaseInvoiceData.exchangeRate=$scope.supplierCur[0].exchangeRate;
                        $scope.purchaseInvoiceData.fromCurrency=$scope.supplierCur[0].fromCurrency;
                        $scope.purchaseInvoiceData.toCurrency=$scope.supplierCur[0].toCurrency;
                        
                        if($scope.supplierCur[0].isAgent != 'N' && $scope.supplierCur[0].isAgent != '' && $scope.supplierCur[0].isAgent != undefined && $scope.supplierCur[0].isAgent == 'Y' && $scope.isFeederCompanyCurrency)
                            $scope.isCurrencyBlocked=true;
                        else
                            $scope.isCurrencyBlocked=false;
                        
                        if($scope.purchaseInvoiceData.exchangeRate >= $scope.currencyObj.fromCurrency && 
                                $scope.purchaseInvoiceData.exchangeRate <= $scope.currencyObj.toCurrency){
                            logger.logError("Please Enter Exchange Rate Between "+$scope.currencyObj.fromCurrency+" and "+
                                    $scope.currencyObj.toCurrency);
                            $scope.purchaseInvoiceData.exchangeRate='';
                        }                        
                        
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                    $scope.supplierCur = [];
                    $scope.purchaseInvoiceData.currency = '';
                    $scope.purchaseInvoiceData.exchangeRate = '';
                }
            }
       });


        
        
        $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
        	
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
               
            if (newValue != '' && newValue != undefined) {
                
                $scope.company = newValue;
                $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.purchaseInvoiceData.puchaseInvoiceDate+"&company="+$scope.company).success(function(datas) {
                    if(datas){
                        var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                        logger.logError("Account closed for year "+'\n'+ res[2]);
                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                    }
                })
                
                $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
                    $scope.companyCurrency=datas.CurrencyCode;
                    }).error(function(datas) {
                });
            }
           // $scope.purchaseInvoiceData.supplier='';
            if(newValue=="C0001"){
                $scope.isFeederCompanyCurrency=true;
            }else{
                $scope.isFeederCompanyCurrency=false;
            }
       });
        
          $("#purchase_invoice_date").on("dp.change", function(e) {
            var from = $("#purchase_invoice_date").val();
            $("#party_invoice_date").val(from);
          });
        
          $("#txtDueDate").on("dp.change", function(e) {
              $scope.purchaseInvoiceData.dueDate = $('#txtDueDate').val();
          });
          
/*        $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
            if(newValue!="" && newValue!=undefined && newValue!=null){
                
                if($scope.purchaseInvoiceData.purchaseInvoiceDetail[0].currency==''){
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[0].currency=newValue;
                }
                
                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                    if(data.success){
                        
                        $scope.purchaseInvoiceData.fromCurrency=data.fromCurrency;
                        $scope.purchaseInvoiceData.toCurrency=data.toCurrency; 
                        if($scope.purchaseInvoiceData.exchangeRate==0){
                     
                        $scope.purchaseInvoiceData.exchangeRate=parseFloat($scope.purchaseInvoiceData.tcAmount/$scope.purchaseInvoiceData.bcAmount).toFixed(3);
                        }else{
                        	   $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
                        }
                        if($scope.edit && ($scope.purchaseInvoiceData.exchangeRate == 0 || $scope.purchaseInvoiceData.exchangeRate == '' || 
                                $scope.purchaseInvoiceData.exchangeRate == undefined ||  $scope.purchaseInvoiceData.exchangeRate == null)){
                            
                            var tcamount = $scope.purchaseInvoiceData.tcAmount , bcamount = $scope.purchaseInvoiceData.bcAmount;
                            if(bcamount!=undefined && bcamount!=0 && bcamount!='' && tcamount!=undefined && tcamount!=0 && tcamount!=''){
                                    var exg = Number(parseFloat(tcamount) /(parseFloat(bcamount)));
                                    $scope.purchaseInvoiceData.exchangeRate = parseFloat($scope.checkIsNaN(exg)).toFixed(3);
                            }else{
                                $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
                            }
                            
                            $scope.exchageratehdr($scope.purchaseInvoiceData.exchangeRate);
                            
                            $scope.editExgRate = $scope.purchaseInvoiceData.exchangeRate;
                           
                        }else{
                            
                            $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
                            $scope.exchageratehdr(data.exchangeRate);
                        }
                        
                           
                       
                    }else{
                        $scope.purchaseInvoiceData.exchangeRate='';
                        //$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                    }                
                }).error(function(data) {
                });
            }
        });*/
        
        
        $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                // get exchange rate for currency
          /*      $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
                    if(!$scope.edit)
                        $scope.purchaseInvoiceData.exchangeRate=data;
                    else
                        $scope.purchaseInvoiceData.exchangeRate = $scope.editExgRate;
                }).error(function(data) {
                });*/
            	
            	   $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){

                           
                           $scope.purchaseInvoiceData.fromCurrency=data.fromCurrency;
                           $scope.purchaseInvoiceData.toCurrency=data.toCurrency; 
                           
                       }).error(function(data) {
                       });
                
                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
                    if(!$scope.edit){
                        $scope.purchaseInvoiceData.exchangeRate=data;
                        if($scope.purchaseInvoiceData.exchangeRate==0){
                            
                            $scope.purchaseInvoiceData.exchangeRate=parseFloat($scope.purchaseInvoiceData.tcAmount/$scope.purchaseInvoiceData.bcAmount).toFixed(3);
                            }else{
                            	   $scope.purchaseInvoiceData.exchangeRate=data;
                            }
                }
                 else{
                        // edit/copy/draft: keep the exchange rate loaded with the voucher.
                        // The header query aliases the persisted rate as exgRate (not
                        // exchangeRate), so restore from exgRate; fall back to any existing
                        // exchangeRate only if exgRate is missing.
                        $scope.purchaseInvoiceData.exchangeRate = $scope.purchaseInvoiceData.exgRate || $scope.purchaseInvoiceData.exchangeRate;
                 }
                }).error(function(data) {
                });
                
            }
        });
        
     /*   $scope.$watch('purchaseInvoiceData.exchangeRate', function(newValue, oldValue) {
            if(newValue!="" && newValue!=undefined && newValue!=null){
                
                if(!$scope.edit)
                    if($scope.purchaseInvoiceData.purchaseInvoiceDetail[0].exchangeRate==''){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[0].exchangeRate=newValue;
                    }
            }            
        });
        */
        /**
         * Drop Down Functionality
         */

       $scope.getDropdownvalue = function() {
         /*
             * $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
             * $scope.companyList = datas; var foundItemDest =
             * $filter('filter')($scope.companyList, { baseCompany: 1 })[0];
             * $scope.purchaseInvoiceData.company=foundItemDest.id;
             * }).error(function(datas) { });
             */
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
          $http.get('app/commonUtility/getBothVesselList').success(function(datas) {
              $scope.vesselList = datas;
              }).error(function(datas) {
          });
          $http.get('app/commonUtility/getBothSectorList').success(function(datas) {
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
          $http.get('app/jvTariff/getJvPartner').success(function(datas) {
              $scope.jvtypeList = datas.lJvTariffBean;
          }).error(function(data) {
            });
          
          
        
       };

       $scope.getDropdownvalue();

       $scope.checkPartyInv= function(partyInvNo){
           $http.post('app/purchaseinvoice/checkPartyInv',partyInvNo).success(function(datas) {
               if(datas.success){
                   logger.logError("Invoice already generated against this party invoice no:"+datas.purchaseInvoiceNo);
                   $scope.purchaseInvoiceData.partyInvoiceNo='';
               }
           }).error(function(datas) {
           });  
       }
       
       $scope.$watch('purchaseInvoiceData.bcAmount', function(newValue, oldValue) {
           if (newValue != '' && newValue != undefined) {

               $scope.purchaseInvoiceData.localAmount = $scope.calcLocalAmtAed(
                   $scope.purchaseInvoiceData.tcAmount,
                   $scope.purchaseInvoiceData.exchangeRate,
                   $scope.purchaseInvoiceData.currency,
                   newValue);

           }
       
       });
       
       $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].bcAmount', function(newValue, oldValue) {
           debugger;
           console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail)
   		   var dtlRow = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index];
   		   var dtlCur = dtlRow ? dtlRow.currency : $scope.purchaseInvoiceData.currency;
   		   var dtlExr = dtlRow ? dtlRow.exchangeRate : $scope.purchaseInvoiceData.exchangeRate;
   		   var dtlTc  = dtlRow ? dtlRow.tcAmount : undefined;
   		   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].localAmt =
   		       $scope.calcLocalAmtAed(dtlTc, dtlExr, dtlCur, newValue);

       });
       /**
         * Calculation BC, TC and Total Amount on header
         */
     
      // BC to TC Amt on header
       $scope.amountCalculation= function(bcamount){

           if(bcamount!=undefined && bcamount!=0 && bcamount!=''){
               // Preserve the currency-master exchange rate (e.g. AED 3.6725). Do NOT
               // back-calculate it from TC/BC -- that overwrote it with a 3dp value (3.673).
               if($scope.purchaseInvoiceData.exchangeRate!=undefined && $scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
                   var tcAmt = Number((parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate));
                   $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
               }else{
                   $scope.purchaseInvoiceData.exchangeRate=1;
                   var bcAmt =Number((parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate));
                   $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }
               // BC is the entered source -> set Local AED from it directly. Don't rely
               // solely on the bcAmount $watch -- it can fire mid-digest against a stale
               // tcAmount (e.g. right after both fields were cleared and BC re-entered)
               // and never gets a second chance to correct itself.
               $scope.purchaseInvoiceData.localAmount = $scope.calcLocalAmtAed(
                   $scope.purchaseInvoiceData.tcAmount,
                   $scope.purchaseInvoiceData.exchangeRate,
                   $scope.purchaseInvoiceData.currency,
                   bcamount);
           }

       }
       

       // TC to BC Amt on header
       $scope.amountLocalCalculation= function(tcAmount){

           if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
               // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
               // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
               var tcStr = String(tcAmount);
               var dotIdx = tcStr.indexOf('.');
               if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
                   tcAmount = parseFloat(tcAmount).toFixed(2);
                   $scope.purchaseInvoiceData.tcAmount = tcAmount;
               }
               if($scope.purchaseInvoiceData.exchangeRate!=undefined
                       && $scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
                   var bcAmt =Number((parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate));
                   $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }else{
                   $scope.purchaseInvoiceData.exchangeRate=1;
                   var bcAmt = Number((parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate));
                   $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }
               // TC is the entered source -> set Local AED from it directly.
               $scope.purchaseInvoiceData.localAmount = $scope.calcLocalAmtAed(
                   $scope.purchaseInvoiceData.tcAmount,
                   $scope.purchaseInvoiceData.exchangeRate,
                   $scope.purchaseInvoiceData.currency,
                   $scope.purchaseInvoiceData.bcAmount);
           }


       }
       
       $scope.checkIsNaN = function(value){
           if(isNaN(value))
               value = 0
               
           return value;
       }

       /**
        * AED local amount for a line, for ANY transaction currency.
        *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
        *    amount), so the TC and Local-AED columns always agree.
        *  - Otherwise local AED = the displayed/stored BC amount x the fixed AED peg 3.6725 --
        *    deliberately the rounded BC (not the hidden full-precision TC/exchangeRate), so
        *    Local Amount always reconciles with what's shown in the BC column.
        */
       $scope.calcLocalAmtAed = function(tcAmount, exchangeRate, currency, bcAmount){
           var tc = parseFloat(tcAmount);
           if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
               return tc;
           }
           return parseFloat($scope.checkIsNaN(parseFloat(bcAmount))) * 3.6725;
       }
       

        
       /**
         * Calculate bc and tc amount with Exchange Rate
         */
       $scope.exchageratehdr=function(excahgerate){
           debugger;
           if(excahgerate>0){
               if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
                   logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                           $scope.purchaseInvoiceData.toCurrency);       
                   $scope.purchaseInvoiceData.exchangeRate=0;
               }else{
                   if(isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))){                   
                       if(isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))){
                           var bcAmt = Math.floor(((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate))*100)/100;
                           var tcAmt = Math.floor(((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate))*100)/100;
                           
                           $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                           $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                       }else{
                           var tcAmt = Math.floor(((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate))*100)/100;
                           $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }
                   }else {
                       var bcAmt = Math.floor(((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate))*100)/100;
                       $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                   }
               } 
           }else{
               excahgerate=0;
               if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
                   logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                           $scope.purchaseInvoiceData.toCurrency);       
                   excahgerate=0;
               }else{
                   $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
               }             
           }           
        }
       
       
       $scope.vatAccountList = [{id:"10090022",text:"AE VAT STANDARD"},{id:"10090023",text:"AE VAT ZERO"},{id:"10090026",text:"VAT - Out of Scope"},{id:"10090027",text:"AE VAT Reverse Charge"}];
       
       // vatOption is the dropdown's own selector ('0','5','OOS', or '' for Blank).
       // vatTaxPercent (sent to the server as a number) is always derived from it
       // below -- never bind the select directly to vatTaxPercent, it is a double
       // on the backend bean and would fail to deserialize a non-numeric option.
       $scope.calculateVatTax = function(vatOption,index){
           var detail = $scope.purchaseInvoiceData.purchaseInvoiceDetail[index];
           detail.vatOption = vatOption;

           // Blank: no VAT line at all -- no account code, no amount, nothing posted.
           if(vatOption === '' || vatOption === null || vatOption === undefined){
               detail.vatTaxAcctCode="";
               detail.vatTaxAcctName="";
               detail.vatCheck=false;
               detail.vatTaxPercent=0;
               detail.vatTaxExcRate=3.6725;
               detail.vatTaxBcAmount=0;
               detail.vatTaxAmount=0;
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               return;
           }

           // VAT account is derived from the VAT option:
           // 5% -> AE VAT STANDARD, Out of Scope -> VAT - Out of Scope, 0% -> AE VAT ZERO
           var percent;
           if(vatOption=="OOS"){
               detail.vatTaxAcctCode="10090026";
               detail.vatTaxAcctName="VAT - Out of Scope";
               percent=0;
           }else if(parseInt(vatOption)==5){
               detail.vatTaxAcctCode="10090022";
               detail.vatTaxAcctName="AE VAT STANDARD";
               percent=5;
           }else{
               detail.vatTaxAcctCode="10090023";
               detail.vatTaxAcctName="AE VAT ZERO";
               percent=0;
           }
           detail.vatTaxPercent=percent;

           // Always post a VAT row: 5% → standard (10090022), 0% → zero-rated (10090023),
           // Out of Scope → 10090026.
           detail.vatCheck=true;
           detail.vatTaxExcRate=3.6725;

           if(parseFloat(detail.bcAmount)>0 && percent>0){
               detail.vatTaxBcAmount=((parseFloat(detail.bcAmount)/100)*percent).toFixed(2);
               detail.vatTaxAmount=(detail.vatTaxBcAmount*3.6725).toFixed(2);
           }else{
               detail.vatTaxBcAmount=0;
               detail.vatTaxAmount=0;
           }

           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }
       
       $scope.blurVatTC = function(val,index){
           if(parseFloat(val)<=0 || isNaN(parseFloat(val))){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=0;
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }
       
       $scope.blurVatBC = function(val,index){
           if(parseFloat(val)<=0 || isNaN(parseFloat(val))){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount=0;
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }
       
       /**
         * amount calculation on detail table
         */
       
       $scope.calcVatBCAmount = function(obj,index){
           
           if(obj.bcAmount>0){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount=((parseFloat(obj.bcAmount)/100)*$scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxPercent).toFixed(2);
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=($scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount*3.6725).toFixed(2);
           }else{
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount=0;
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=0;
           }
               
       }
       
       // BC to TC, exgRate on detail
       $scope.amountCalculationBCTable= function(bcAmount,index,row){
         
           if(row.vatCheck)
               $scope.calcVatBCAmount(row,index);
           
           
           if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
               // Preserve the row's currency-master rate (e.g. AED 3.6725). Do NOT
               // back-calculate it from TC/BC -- that rounded it to 3dp (3.672).
               if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                   var tcAmount = Number((parseFloat(bcAmount) * row.exchangeRate));
                   row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }else{
                   row.exchangeRate=1;
                   var tcAmt = Number((parseFloat(bcAmount) * row.exchangeRate));
                   row.tcAmount = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               // BC is the entered source -> set Local AED from it directly.
               row.localAmt = $scope.calcLocalAmtAed(row.tcAmount, row.exchangeRate, row.currency, bcAmount);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }

       }
       
       $scope.calcVatTCAmount = function(obj,index){

           
           if(obj.bcAmount>0){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount=((parseFloat(obj.bcAmount)/100)*$scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxPercent).toFixed(2);
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=($scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount*3.6725).toFixed(2);
           }else{
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount=0;
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=0;
           }
           console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[index]);
               
       }
       
      
       $scope.changeTCAmount=function(val,index){
         
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }
       
       $scope.changeBCAmount=function(val,index){
         
           
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }

       
       
       // tc to bc amt on detail
       $scope.amountCalculationTCTable= function(tcAmount,index,row){
           // row.bcAmount = Math.floor((parseFloat(tcamount, 10) /
            // parseFloat(row.exchangeRate))*100)/100
           // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);

           // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
           // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
           if (tcAmount != undefined && tcAmount != '') {
               var tcStr = String(tcAmount);
               var dotIdx = tcStr.indexOf('.');
               if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
                   tcAmount = parseFloat(tcAmount).toFixed(2);
                   row.tcAmount = tcAmount;
               }
           }

           if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
               if(row.exchangeRate!=undefined
                       && row.exchangeRate!=0 && row.exchangeRate!=""){
                   var bcAmt = Number((parseFloat(tcAmount) / row.exchangeRate));
                   row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                   if(row.vatCheck)
                       $scope.calcVatTCAmount(row,index);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }else{
                   row.exchangeRate=1;
                   var bcAmt = Number((parseFloat(tcAmount) / row.exchangeRate));
                   row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                   if(row.vatCheck)
                       $scope.calcVatTCAmount(row,index);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               // TC is the entered source -> set Local AED from it directly.
               row.localAmt = $scope.calcLocalAmtAed(tcAmount, row.exchangeRate, row.currency, row.bcAmount);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }else{
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount=0;
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].bcAmount=0;
           }
           
           
           
           
       /*
         * if(row.exchangeRate!=0 && row.exchangeRate!=""){ var bcAmt =
         * Math.floor((parseFloat(tcAmount) / row.exchangeRate)*100)/100;
         * row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         * else{ row.exchangeRate=1.0; var bcAmt =
         * Math.floor((parseFloat(tcAmount) / row.exchangeRate)*100/100);
         * row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         */
           
       }

    
       
       
       
       
       $scope.amountCalculationexchange= function(exchagerate,index,row){
           if(exchagerate>0){
               if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                   if(!$scope.edit){
                   logger.logError("Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency);      
                   row.exchangeRate=0; 
                   }
               }else{
                   if(isNaN(parseFloat(row.tcAmount, 10))){
                       if(isNaN(parseFloat(row.bcAmount, 10))){
                           var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate))*100)/100;
                           var tcAmt =  Math.floor(((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate))*100)/100;
                           
                           row.bcAmount = parseFloat(bcAmt).toFixed(2);
                           row.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }else{
                           var tcAmt =  Math.floor(((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate))*100)/100;
                           row.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }
                   }else {
                       var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate))*100)/100;
                       row.bcAmount = parseFloat(bcAmt).toFixed(2);
                   }
                
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               
           }else{
               row.bcAmount = 0;
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }
       
      
       
       $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
           var totalBCAmount=0.0,totalTCAmount=0.0,totalVatBCAmount=0.0,totalVatTCAmount=0.0,totalLocalAmount=0.0;
           angular.forEach(purchanceInvoiceDetail, function(row, index) {
               totalBCAmount = totalBCAmount+(parseFloat(row.bcAmount)||0);
               totalTCAmount = totalTCAmount+(parseFloat(row.tcAmount)||0);

               totalLocalAmount = totalLocalAmount+(parseFloat(row.localAmt)||0);
//               if(row.vatCheck){
                   totalVatBCAmount+=(parseFloat(row.vatTaxBcAmount)||0);
                   totalVatTCAmount+=(parseFloat(row.vatTaxAmount)||0);
//               }

           });
           // Sub Total (pre-tax)
           $scope.subTotalLocalAmount = totalLocalAmount.toFixed(2);
           $scope.subTotalTCAmount = totalTCAmount.toFixed(2);
           $scope.subTotalBCAmount = totalBCAmount.toFixed(2);
           // vatTaxAmount ("Vat TC") is already computed off the fixed 3.6725 AED peg
           // (see calculateVatTax/calcVatBCAmount/calcVatTCAmount above), i.e. it IS the
           // tax's local-AED amount -- vatTaxBcAmount is the USD amount and belongs in
           // the BC column only. Local/Grand totals must sum totalVatTCAmount, not
           // totalVatBCAmount, or the AED tax total silently reports the USD figure.
           $scope.taxTotalLocalAmount = totalVatTCAmount.toFixed(2);
           $scope.taxTotalTCAmount = totalVatTCAmount.toFixed(2);
           $scope.taxTotalBCAmount = totalVatBCAmount.toFixed(2);
           $scope.grandTotalLocalAmount = (totalLocalAmount+totalVatTCAmount).toFixed(2);
           // totalTCAmount/totalBCAmount kept as the grand totals (also read elsewhere)
           $scope.totalTCAmount = (totalTCAmount+totalVatTCAmount).toFixed(2);
           $scope.totalBCAmount = (totalBCAmount+totalVatBCAmount).toFixed(2);
           $scope.totalLocalAmount = totalLocalAmount.toFixed(2);
       };

       // TC amount must match header-vs-detail only when header currency and every
       // detail row's currency are all the same. If any detail row is in a different
       // currency than the header, TC amounts naturally won't tie up, so skip that check.
       //
       // VAT TC is always AED, so adding it to TC can mix currencies on non-AED invoices.
	// Skip the TC check when VAT exists; the BC check still validates the invoice total.
       $scope.shouldValidateTCAmount = function() {
           var headerCurrency = $scope.purchaseInvoiceData.currency;
           var allCurrenciesMatch = true;
           var hasVat = false;
           if ($scope.purchaseInvoiceData.purchaseInvoiceDetail && $scope.purchaseInvoiceData.purchaseInvoiceDetail.length > 0) {
               angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row) {
                   if (row.currency && row.currency != headerCurrency) {
                       allCurrenciesMatch = false;
                   }
                   if (parseInt(row.vatTaxPercent) > 0
                           || (parseFloat(row.vatTaxAmount) || 0) > 0
                           || (parseFloat(row.vatTaxBcAmount) || 0) > 0) {
                       hasVat = true;
                   }
               });
           }
           return allCurrenciesMatch && !hasVat;
       };

       /**
         * Normalise VAT fields on edit/draft load so the Vat % dropdown patches
         * (option values are strings) and vatCheck drives the VAT total.
         */
       $scope.normalizeEditVat = function(detailList){
           if(!detailList) return;
           var vatAccts = ['10090022','10090023','10090026','10090027'];
           // Pair each VAT GL line with the expense line immediately before it in
           // sl_no order -- that's the only order save/post ever writes them in
           // (the expense row is inserted, then its VAT GL row right after, at
           // sl_no = expense.sl_no + 1). Matching by shortDetail narration instead
           // let a zero-rated line inherit "5% VAT" from an unrelated taxable line
           // elsewhere on the invoice that happens to share the same narration.
           for(var i=0; i<detailList.length; i++){
               if(String(detailList[i].accountHeadCode)=='10090022' && detailList[i-1])
                   detailList[i-1].__hasStdVat = true;
               if(String(detailList[i].accountHeadCode)=='10090026' && detailList[i-1])
                   detailList[i-1].__hasOOSVat = true;
               if(String(detailList[i].accountHeadCode)=='10090023' && detailList[i-1])
                   detailList[i-1].__hasZeroVat = true;
           }
           for(var i=detailList.length-1; i>=0; i--){
               if(vatAccts.indexOf(String(detailList[i].accountHeadCode))>-1)
                   detailList.splice(i,1);
           }
           angular.forEach(detailList, function(row, idx){
               // The currency cell's ng-if uses row.subAccountCode.startsWith('V') and
               // (row.isSubAccountCode==false||==true). On edit these frontend-only flags
               // are undefined (and subAccountCode may be null), so no currency branch
               // renders. Give them safe defaults so the Currency field shows.
               if(row.subAccountCode == null) row.subAccountCode = '';
               if(row.isSubAccountCode == null) row.isSubAccountCode = (row.subAccountCode !== '');
               if(row.isCurrencyBlocked == null) row.isCurrencyBlocked = false;
               // VAT applies if the expense line carries VAT inline OR its own VAT GL
               // line (matched by position, not narration) was the standard 5% one.
               var isVat = (parseInt(row.vatTaxPercent)==5)
                       || (parseFloat(row.vatTaxAmount)||0) > 0
                       || (parseFloat(row.vatTaxBcAmount)||0) > 0
                       || row.__hasStdVat === true;
               var isOOS = row.__hasOOSVat === true;
               var isZero = row.__hasZeroVat === true;
               // No paired VAT GL line of any kind found -> nothing was posted for
               // this row, i.e. Blank. Only a matched 10090023 line counts as an
               // explicit 0% (Zero-Rated) selection -- don't default to it blindly.
               row.vatOption = isVat ? '5' : (isOOS ? 'OOS' : (isZero ? '0' : ''));
               delete row.__hasStdVat;
               delete row.__hasOOSVat;
               delete row.__hasZeroVat;
               row.siNo = idx+1;
               // Recompute vatCheck, VAT account and VAT amounts from the line's BC
               // amount (the stored vat_amount column may be 0/empty on edit load).
               $scope.calculateVatTax(row.vatOption, idx);
           });
           $scope.calculateTotalAmount(detailList);
       };

       /**
         * validate Exchange Rate on Save
         */
       $scope.logValidExgRateErrorMessage = "";
       
       $scope.validateExchangeRate = function(purchaseInvoiceData){
           debugger;
           var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
           if(parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency 
                   || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency){
               HdrLogErrMessage="Header: Please Enter Exchange Rate Between "+purchaseInvoiceData.fromCurrency+" and "+
                       purchaseInvoiceData.toCurrency+"<br><br>";      
               purchaseInvoiceData.exchangeRate=0;
               isFlag = false;
             
           }
           var pinLength= purchaseInvoiceData.purchaseInvoiceDetail.length;
           if(pinLength>0){
               angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail,function(row,index){
               
                   if(parseFloat(row.exchangeRate) < row.fromCurrency 
                           || parseFloat(row.exchangeRate) > row.toCurrency){
                       if(DtlLogErrMessage==""){
                           DtlLogErrMessage = "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency+"<br>";      
                  
                           row.exchangeRate=0;
                           
                       }else{
                           DtlLogErrMessage += "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency;
                           
                           row.exchangeRate=0;                           
                       }                       
                   }
               });   
               loggerMsg = HdrLogErrMessage+DtlLogErrMessage;
               if(loggerMsg !=""){
                   isFlag = false;
                   $scope.logValidExgRateErrorMessage = loggerMsg;                   
               }                   
           }         
          
           
           return isFlag;
       }

       /**
         * Edit functionality
         */
       $scope.isEdit1 = false;
       debugger;
       var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo; 
       if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
           $scope.edit=false;
       }else{
           // fetching edit details
           $scope.edit=true;
           $scope.editExgRate = 0;
           $http.get('app/purchaseinvoice/getPurchaseInvoiceDetail?purchaseInvoiceNo='+purchaseInvoiceNo).success(function(data) {
               $scope.isEdit1 = true;
               $scope.subAccountList=data.subAccountCodeList;
               $scope.purchaseOrderList= data.pOList;
               $scope.purchaseInvoiceData.files=data.fileList;
               $scope.purchaseInvoiceData = data;
               $scope.purchaseInvoiceData.partyInvoiceNo='';
               $scope.editExgRate = $scope.purchaseInvoiceData.exchangeRate;
               // Recompute from the just-loaded TC/BC/currency rather than trusting
               // whatever localAmount was persisted (can be stale from before a fix).
               $scope.purchaseInvoiceData.localAmount = $scope.calcLocalAmtAed(
                   $scope.purchaseInvoiceData.tcAmount,
                   $scope.purchaseInvoiceData.exchangeRate,
                   $scope.purchaseInvoiceData.currency,
                   $scope.purchaseInvoiceData.bcAmount);
               console.log("$scope.purchaseInvoiceDatacopy");
               console.log($scope.purchaseInvoiceData);
               $scope.normalizeEditVat($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }).error(function(data) {
           });
       }

       /* edit and draft functionality */
       debugger;

       var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo1;
       debugger;

       if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
           debugger;

           // Draft param (purchaseInvoiceNo1) is absent. Only force edit=false for a
           // genuine new-entry (Add). Do NOT clobber the edit/copy block above (keyed
           // on $stateParams.purchaseInvoiceNo), which already set edit=true -- otherwise
           // the async load resolves with edit=false and the detail-row watches re-derive
           // currency/rate/voyage from account defaults (currency->USD, rate->1) instead
           // of the loaded voucher values.
           if($stateParams.purchaseInvoiceNo == undefined || $stateParams.purchaseInvoiceNo == null || $stateParams.purchaseInvoiceNo ==""){
               $scope.edit=false;
           }
       }else{
           // fetching edit details
           $scope.edit=true;
           $http.get('app/purchaseinvoice/getPurchaseInvoiceDetailDraft?purchaseInvoiceNo='+purchaseInvoiceNo).success(function(data) {
               console.log(data);   
               $scope.draft=true;   
               $scope.isEdit1 = true;   
               if(data.isEdit == false){logger.isEdit("Please try again");} 
               else{console.log("Edit data of TEMP PIN")    
                   console.log(data)    
                   $scope.purchaseInvoiceData=angular.copy(data);   
               $scope.purchaseInvoiceData.tables=[];    
                   }
               $scope.subAccountList=data.subAccountCodeList;
               $scope.purchaseOrderList= data.pOList;
               $scope.purchaseInvoiceData.files=data.fileList;
               $scope.purchaseInvoiceData = data;
               // Recompute from the just-loaded TC/BC/currency rather than trusting
               // whatever localAmount was persisted (can be stale from before a fix).
               $scope.purchaseInvoiceData.localAmount = $scope.calcLocalAmtAed(
                   $scope.purchaseInvoiceData.tcAmount,
                   $scope.purchaseInvoiceData.exchangeRate,
                   $scope.purchaseInvoiceData.currency,
                   $scope.purchaseInvoiceData.bcAmount);
               console.log("$scope.purchaseInvoiceDatadraft");
               console.log($scope.purchaseInvoiceData);
               $scope.normalizeEditVat($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }).error(function(data) {
           });
       }
       /**
         * save and update functionality
         * 
         * validation submit -
         * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
         */
       
       $scope.savePIN = function(purchaseInvoiceData) {
           console.log($scope.purchaseInvoiceData);
           // $scope.purchaseInvoiceData.puchaseInvoiceDate =
            // $('#purchase_invoice_date').val();
           $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
           $http.post('app/purchaseinvoice/checkPartyInv',purchaseInvoiceData.partyInvoiceNo).success(function(datas) {
               if(datas.success){
                   logger.logError("Invoice already generated against this party invoice no:"+datas.purchaseInvoiceNo);
                   $scope.purchaseInvoiceData.partyInvoiceNo='';
               }else{
           $scope.purchaseInvoiceData.dueDate = $('#txtDueDate').val();
           if($scope.purchaseInvoiceData.fileList!=null){
               if ($scope.purchaseInvoiceData.fileList.length > 0) {
                   if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
                       $scope.save();
                   } else {
                       toaster.pop('error', "Please fill the required fields", 
                               logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
                   }
               }else{
                   logger.logError("The Supporting file is not uploaded.");
               }  
           }else{
               logger.logError("The Supporting file is not uploaded.");
           }
          }
           }).error(function(datas) {
           });  
           
       };
       
       /**
         * save and update functionality
         * 
         * after validation submit -
         * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
         */
       $scope.calculateTotalAmountOnDialog = function(purInvDueDateDtls){
           debugger;
           var totalBCAmount=0.0,totalTCAmount=0.0;
           angular.forEach(purInvDueDateDtls, function(row, index) {
               totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
               totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
           });
           $scope.totalTCAmount = totalTCAmount.toFixed(2);
           $scope.totalBCAmount = totalBCAmount.toFixed(2);
       };
       $scope.calculateTotalAmountOnDialogwithoutdue = function(purInvDueDateDtls){
           debugger;
           var totalBCAmount=0.0,totalTCAmount=0.0,totalVatBCAmount=0.0,totalVatTCAmount=0.0;
           angular.forEach(purInvDueDateDtls, function(row, index) {
               totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
               totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
//               if(row.vatCheck){
                   totalVatBCAmount+=parseFloat(row.vatTaxBcAmount);
                   totalVatTCAmount+=parseFloat(row.vatTaxAmount);
//               }
           });
           $scope.totalTCAmount = (parseFloat(totalTCAmount)+totalVatTCAmount).toFixed(2);
           $scope.totalBCAmount = (parseFloat(totalBCAmount)+totalVatBCAmount).toFixed(2);
       };
       
       $scope.calculateTotalAmountOnDialogwithdue = function(purInvDueDateDtls){
           debugger;
           var totalBCAmount=0.0,totalTCAmount=0.0,totalVatBCAmount=0.0,totalVatTCAmount=0.0;
           angular.forEach(purInvDueDateDtls, function(row, index) {
               totalBCAmount = totalBCAmount+parseFloat(row.dueBcamount);
               totalTCAmount = totalTCAmount+parseFloat(row.dueTcamount);
               if(row.vatCheck){
                   totalVatBCAmount+=parseFloat(row.vatTaxBcAmount);
                   totalVatTCAmount+=parseFloat(row.vatTaxAmount);
               }
           });
           
           $scope.totalTCAmount = (parseFloat(totalTCAmount)+totalVatTCAmount).toFixed(2);
           $scope.totalBCAmount = (parseFloat(totalBCAmount)+totalVatBCAmount).toFixed(2);
       };
       
       
       // DRAFT FUNCTIONALITY
       $scope.saveDraftPIN = function(purchaseInvoiceData) {
           debugger;
           console.log($scope.purchaseInvoiceData);
           $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
           $scope.purchaseInvoiceData.dueDate = $('#txtDueDate').val();
           if($scope.purchaseInvoiceData.fileList!=null){
               if ($scope.purchaseInvoiceData.fileList.length > 0) {
                   if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
                       $scope.saveDraft();
                   } else {
                       toaster.pop('error', "Please fill the required fields", 
                               logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
                   }
                   }else{
                       logger.logError("The Supporting file is not uploaded.");
                   }
           }else{
               logger.logError("The Supporting file is not uploaded.");
           }
       };
      
       
       $scope.save = function(){
           var surveyfeeaccountcheck1=false;
           var accountcheck1,accountchecks2;
           for(var i=0;i<$scope.purchaseInvoiceData.purchaseInvoiceDetail.length;i++){
               var accountcheck=$scope.purchaseInvoiceData.purchaseInvoiceDetail[0].accountHeadCode
               if($scope.purchaseInvoiceData.purchaseInvoiceDetail.length>1){
               accountcheck1=$scope.purchaseInvoiceData.purchaseInvoiceDetail[1].accountHeadCode
               }
               if($scope.purchaseInvoiceData.purchaseInvoiceDetail.length>2){
               accountchecks2=$scope.purchaseInvoiceData.purchaseInvoiceDetail[2].accountHeadCode
               }
               if ($scope.userDetails.userId != 'E959') {
	               if((($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode=='50110001' && accountcheck1!=undefined && accountcheck1!='50110001') || (accountcheck=='50110001' && accountcheck1!='50110001' && $scope.totalBCAmount>=500) 
	                       || ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accounttype=='P' && accountcheck!='50110001' && $scope.totalBCAmount>=500) || ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accounttype=='P' && accountcheck=='50110001' && accountcheck1=='50110001' && accountchecks2!='50110001' && $scope.totalBCAmount>=500))){
	                   surveyfeeaccountcheck1=true;
	               }
               }
               
               
              /* if((accountcheck=='50110001' && accountcheck1=='50110001') ||
                       ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accounttype=='P' && accountcheck!='50110001'&& $scope.totalBCAmount>=100)){
                   surveyfeeaccountcheck1=true;
               }*/
               }
           var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
           if(isExgRateValid){
                   console.log("$scope.purchaseInvoiceData:::::::::SAVE:::::::::::::::::");
                   console.log($scope.purchaseInvoiceData);
                   if($scope.purchaseInvoiceData.purInvDueDateDtls == null || $scope.purchaseInvoiceData.purInvDueDateDtls.length==0){
                       $scope.calculateTotalAmountOnDialogwithoutdue($scope.purchaseInvoiceData.purchaseInvoiceDetail);

                       
                   }else{
                       $scope.calculateTotalAmountOnDialogwithdue($scope.purchaseInvoiceData.purInvDueDateDtls);

                   }
                   debugger;
                   if (parseFloat($scope.totalBCAmount) !=0 && parseFloat($scope.purchaseInvoiceData.bcAmount) !=0){
                   if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){
                   var tcCheckNeeded = $scope.shouldValidateTCAmount();
                   if (!tcCheckNeeded || (parseFloat($scope.totalTCAmount)==parseFloat($scope.purchaseInvoiceData.tcAmount))){

                       // Removed Operational Validation on 03/04/2026 - Shail - Petra Sync Whatsapp Grp
/*                       if ($scope.purchaseInvoiceData.description.includes('Surveyor Confirmation')) {
*/                           var checkaccountTypeResult = true;
                     /*  } else {
                           var checkaccountTypeResult = $scope.checkaccountType($scope.purchaseInvoiceData,surveyfeeaccountcheck1);                           
                       }*/
                      if(checkaccountTypeResult){
                       
                       $scope.length = 0;
                       if($scope.purchaseInvoiceData.purInvDueDateDtls == null || $scope.purchaseInvoiceData.purInvDueDateDtls == undefined){
                           $scope.length = 0; 
                       }else{
                           $scope.length = $scope.purchaseInvoiceData.purInvDueDateDtls.length;
                       }
                       if($scope.length>0 && $scope.purchaseInvoiceData.purchaseInvoiceDetail.length==1){
                           debugger;
                           if($scope.purchaseInvoiceData.purchaseInvoiceDetail[0].bcAmount==0 && $scope.purchaseInvoiceData.purchaseInvoiceDetail[0].tcAmount==0){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[0].bcAmount=$scope.purchaseInvoiceData.bcAmount;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[0].tcAmount=$scope.purchaseInvoiceData.tcAmount;
                           }
                          }
                   $http.post('app/purchaseinvoice/savePurInv', $scope.purchaseInvoiceData).success(function(result) {
                           
                           if (result.success) {
                               
                               result.code = result.purchaseInvoiceNo;
                               if ($scope.files.length > 0) {
                                   
                                   angular.forEach($scope.files, function(files, index) {
                                       var frmData = new FormData();
                                       frmData.append("file", files);
                                       frmData.append("quotation", result.code);
                                       $.ajax({
                                           type : "POST",
                                           url : "app/Quotation/saveuploadfile",
                                           data : frmData,
                                           contentType : false,
                                           processData : false,
                                           success : function(result) {
                                               logger.logSuccess("Created successfully!");
                                               $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                                           }
                                       });
                                   });
   
                               }
                               
                               
                               
                               
                               
                               console.log(result)
                               $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                               logger.logSuccess("Purchase Invoice added successfully");
                               
                               var purchaseInvoiceNo = result.purchaseInvoiceNo;
                               $timeout(function() {
                                   var url = 'app/purchaseinvoice/print?purInvNo=' + purchaseInvoiceNo;
                                   var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                   wnd.print();
                               }, 1000);
                           } else {
                               if(result.message != null && result.message != ''){
                                   logger.logError(result.message);
                               }
                           }
        
                       }).error(function(data) {
                           console.log(data);
                       });
                        
                      }
                      else{
                          logger.logError($scope.logValidAccountTypeErrorMessage);
                      } 

                   }
                   else{
                       logger.logError("TC Amount Should Be Same");
                   }
                   }
                   else{
                       logger.logError("Amount Should Be Same");
                   }
                   }else {
                       logger.logError("Amount is not to be zero!..");
                       $('#addBtn,#updateBtn').attr('disabled', false);
                   }
                   
           }else{
               logger.logError($scope.logValidExgRateErrorMessage);
           }
           
       }
       
       

       
       
       
       $scope.logValidAccountTypeErrorMessage = "";
             
             $scope.checkaccountType = function(purchaseInvoiceDatas,surveyfeeaccountcheck1){
                 debugger;
                 var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag1=true;
                 $scope.company1="";
                
                var pinLength= purchaseInvoiceDatas.purchaseInvoiceDetail;
                if(pinLength.length>0){
                     angular.forEach(purchaseInvoiceDatas.purchaseInvoiceDetail,function(row,index){
                         
                         debugger;
                         
                         if(row.accounttype=='P' && row.accountHeadCode.startsWith('5')){
                             isFlag1 = false;
                             if(row.companyCode=='C0028'){
                                 $scope.company1="C0028-MARSALINER-SIN"
                             }
                             else if(row.companyCode=='C0029'){
                                 $scope.company1="C0029-MARSALINER-MALAYSIA" 
                             }
                         }
                         

                   });  
                    // if ($scope.userDetails.userId != 'E959') {
                      if(isFlag1 == false){
                         $scope.logValidAccountTypeErrorMessage =$scope.company1+" Account Code is Operation Related Type. Please proceed with Save as Draft";                  
                     }  
                    // }
                }  
                 
                 
                 return isFlag1;
             }
       
          // save Draft //
             
             $scope.saveDraft = function(){
                 var bcamount=0;
                 console.log("$scope.purchaseInvoiceData:::::::::SAVEDraft:::::::::::::::::");
                 console.log($scope.purchaseInvoiceData);     
                 /*
                     * angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail,
                     * function(row, index) { if(row.vatTaxBcAmount == undefined ||
                     * row.vatTaxBcAmount == null){ row.vatTaxBcAmount=0; }
                     * bcamount = bcamount+parseFloat(row.bcAmount)+
                     * parseFloat(row.vatTaxBcAmount);
                     * 
                     * });
                     */
                 var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
               if(isExgRateValid){
                 var surveyfeeaccountcheck=false;
                 var companycheck,companycheck1,accountcheck,accountchecks,accountchecks2,accountypecheck;
                 for(var i=0;i<$scope.purchaseInvoiceData.purchaseInvoiceDetail.length;i++){
                     accountchecks=$scope.purchaseInvoiceData.purchaseInvoiceDetail[0].accountHeadCode
                     if($scope.purchaseInvoiceData.purchaseInvoiceDetail.length>1){
                         accountcheck=$scope.purchaseInvoiceData.purchaseInvoiceDetail[1].accountHeadCode
                         }
                     if($scope.purchaseInvoiceData.purchaseInvoiceDetail.length>2){
                     accountchecks2=$scope.purchaseInvoiceData.purchaseInvoiceDetail[2].accountHeadCode
                     }
                     companycheck1=$scope.purchaseInvoiceData.purchaseInvoiceDetail[i].companyCode
                     if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].companyCode=='C0001'){
                         companycheck=$scope.purchaseInvoiceData.purchaseInvoiceDetail[i].companyCode
                     }
                     accountypecheck=$scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accounttype
                     
             
                  /*   if ($scope.userDetails.userId != 'E959') { 
	                     if(!surveyfeeaccountcheck){
	                     if(($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode=='50110001' && accountcheck==undefined && $scope.totalBCAmount<=500) 
	                             || ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode=='50110001' && accountcheck=='50110001' && accountchecks=='50110001' && accountchecks2=='50110001')){
	                         logger.logError("Row "+ $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].siNo + " - A/C head is 50110001 - SURVEY FEES. Please save direct PIN.");
	                        
	                         surveyfeeaccountcheck=true;
	                     }
	                     
	                     }
                     } */
                     }
             /*    if ($scope.userDetails.userId != 'E959' && $scope.userDetails.userId != 'E739') {
	                 if(($scope.totalBCAmount >= 500 && accountypecheck=='P')){
	                     logger.logError("The Account Code is Operation Related Type and amount in USD is greater than $500");
	                     
	                     surveyfeeaccountcheck=true; 
	                 }
                 }*/
                 let hasLockedVoyage = $scope.purchaseInvoiceData.purchaseInvoiceDetail.some(item => item.lockedvoyages === true);

                 if(hasLockedVoyage==true && parseFloat($scope.totalBCAmount).toFixed(2)>500){
                	 surveyfeeaccountcheck=true
                 }
                 if(!surveyfeeaccountcheck){
                 if((parseFloat($scope.totalBCAmount).toFixed(2)==parseFloat($scope.purchaseInvoiceData.bcAmount).toFixed(2))){
                 var tcCheckNeeded = $scope.shouldValidateTCAmount();
                 if (!tcCheckNeeded || (parseFloat($scope.totalTCAmount).toFixed(2)==parseFloat($scope.purchaseInvoiceData.tcAmount).toFixed(2))){
                         $http.post('app/purchaseinvoice/savePurInvDraft', $scope.purchaseInvoiceData).success(function(result) {
                               
                               if(result.success){
                                   result.code = result.purchaseInvoiceNoForDraft;
                                   if ($scope.files.length > 0) {
                                       
                                       angular.forEach($scope.files, function(files, index) {
                                           var frmData = new FormData();
                                           frmData.append("file", files);
                                           frmData.append("quotation", result.code);
                                           $.ajax({
                                               type : "POST",
                                               url : "app/Quotation/saveuploadfile",
                                               data : frmData,
                                               contentType : false,
                                               processData : false,
                                               success : function(result) {
                                                   logger.logSuccess("Created successfully!");
                                                   $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                                               }
                                           });
                                       });
       
                                   }
                                logger.logSuccess("Purchase Invoice Draft added successfully");
                                $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                               }else{
                                   if(result.message !=''){
                                       logger.logError(result.message);
                                   }else{
                                   logger.logError("Purchase Invoice Draft not saved");
                                   }
                               }
                                var purchaseInvoiceNo = result.purchaseInvoiceNo;
         
                        }).error(function(data) {
                            console.log(data);
                        });
                    }
                    else
                        logger.logError("TC Amount Should Be Same");
                }
                    else
                        logger.logError("Amount Should Be Same");
               }else{
            	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500");
               }
             }
        }
           
        // save Draft//
       
       /**
         * purchaseInvoiceData = { puchaseInvoiceNo
         */
       $scope.showMultiDueDateDialog = function(isMultiDueDate){
           if($scope.purchaseInvoiceData.exchangeRate != "" || $scope.purchaseInvoiceData.exchangeRate != undefined){
               if($scope.purchaseInvoiceData.exchangeRate >0){
                   ngDialog.open({
                       scope : $scope,
                       template : 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceMultiDueDateDialog',
                       controller : $controller('purchaseInvoiceMultiDueDateCtrl', {
                           $scope : $scope,
                           purchaseObject : $scope.purchaseInvoiceData
                       }),
                       className : 'ngdialog-theme-plain',
                       showClose : false,
                       closeByDocument : false,
                       closeByEscape : false,
                       preCloseCallback : $scope.getList
                   });
               }else{
                   logger.logError("Please Enter Exchange Rate..");
               }
              
           }else{
               logger.logError("Please Enter Exchange Rate..");
           }
               
       }
       
       $scope.isOwner = false;
       $scope.checkOwner = function(){
           $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
                   console.log("owner")
                   console.log(data)
                   $scope.isOwner = data;
           });
       }
       $scope.checkOwner();
       
     

       });

app.controller('purchaseInvoiceMultiDueDateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,purchaseObject,ngDialog, $timeout) {
    
    /**
     * load Detail Table
     */
   
    $scope.loadTable = function() {
          var table = {};
          table = {
              slNo: 1,
              multiDueDate : '', dueBcamount : 0.0, dueTcamount :0.0           
           };
          purchaseObject.purInvDueDateDtls.push(table);
          
          $timeout(function() {
              $("#multiDueDates0").datetimepicker({
                  format : 'DD/MM/YYYY',
                  pickTime: false,
                  onSelect: function(dateText) {
                      debugger;
                      var mdlAttr = $(this).attr('ng-model').split(".");
                      debugger;
                      if (mdlAttr.length > 1) {
                          var objAttr = mdlAttr[mdlAttr.length-1];
                          var s = scope[mdlAttr[0]];

                          for (var i=0; i < mdlAttr.length-2; i++) {
                              s = s[mdlAttr[i]];
                          }

                          s[objAttr] = dateText;
                      } else {
                          scope[mdlAttr[0]] = dateText;
                      }
                      scope.$apply();
                  }
              });
          }, 500);
      }
    
    /*
     * $("#multiDueDates0").on("dp.change", function(e) { debugger; var id =
     * this.firstElementChild.id;
     * this.firstElementChild.attributes['ng-model'].value=$("#"+id).val();
     * 
     * });
     */
      
    $scope.onLoadTable=function(){
        debugger;
        debugger;
        if(purchaseObject.purInvDueDateDtls==null || purchaseObject.purInvDueDateDtls == undefined){
            
            purchaseObject.purInvDueDateDtls =[];
        }
        var len=purchaseObject.purInvDueDateDtls.length;
        if(len==0){
            $scope.loadTable();  
        }  
                 
    }
    $scope.onLoadTable();
            
      $scope.addMultiDueDateRow = function(purchaseInvoiceDetail) {
          var len = purchaseInvoiceDetail.length;
          var table = {
                  slNo: 1, multiDueDate : '', dueBcamount : '', dueTcamount : ''
          };
          table.slNo = len+1;
          purchaseInvoiceDetail.push(table);
          $timeout(function() {
              $("#multiDueDates" + len).datetimepicker({
                  format : 'DD/MM/YYYY',
                  pickTime : false
              })
          }, 500);
      };

      $scope.removeMultiDueDateRow = function(purchaseInvoiceDetail) {
          $scope.tablerow = [];
          angular.forEach(purchaseInvoiceDetail, function(row, index) {
              var check = row.select;
              console.log(index);
              if (check == undefined || check == "") {
                  $scope.tablerow.push(row);
              } 
          });

          angular.forEach($scope.tablerow, function(key,index){
              key.slNo = index+1;
          });
          $scope.purchaseInvoiceData.purInvDueDateDtls = $scope.tablerow;
          $scope.calculateTotalAmountOnDialog($scope.purchaseInvoiceData.purInvDueDateDtls);
      };
    
      
      
     /**
         * calculation
         */ 
      
    // BC to TC, exgRate on detail
      $scope.BCtoTCamountCalcOnDialog= function(bcAmount,index,row){
          if(bcAmount>0){
              if(purchaseObject.exchangeRate!=0 && purchaseObject.exchangeRate!=""){
                  purchaseObject.exchangeRate =(row.dueTcamount/parseFloat(bcAmount)).toFixed(3);
                  
                 $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
              }if(row.dueTcamount==0){
                  purchaseObject.exchangeRate=1;
                  row.dueTcamount = Math.floor((parseFloat(bcAmount) * purchaseObject.exchangeRate)*100)/100;
                     $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
              }
              else{
                  // purchaseObject.exchangeRate = 1.0;
                  // purchaseObject.exchangeRate =
                    // (row.tcAmount/parseFloat(bcAmount)).toFixed(3);
                    $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
              }
          }else{
              // do nothing here...
          }
      }

      
      
      // tc to bc amt on detail
      $scope.TCtoBCamountCalcOnDialog= function(tcAmount,index,row){
          row.dueBcamount = Math.floor((parseFloat(tcAmount, 10) / parseFloat(purchaseObject.exchangeRate))*100)/100
          $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
          if(purchaseObject.exchangeRate!=0 && purchaseObject.exchangeRate!=""){
              var bcAmt = Math.floor((parseFloat(tcAmount) / purchaseObject.exchangeRate)*100)/100;
              row.dueBcamount = parseFloat(bcAmt).toFixed(2);
              $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
          }
          else{
              purchaseObject.exchangeRate=1.0;
              var bcAmt  = Math.floor((parseFloat(tcAmount) / purchaseObject.exchangeRate)*100/100);
              row.dueBcamount = parseFloat(bcAmt).toFixed(2);
             $scope.calculateTotalAmountOnDialog(purchaseObject.purInvDueDateDtls);
          }
      }
      
      $scope.calculateTotalAmountOnDialog = function(purInvDueDateDtls){
          debugger;
          var totalBCAmount=0.0,totalTCAmount=0.0;
          angular.forEach(purInvDueDateDtls, function(row, index) {
              totalBCAmount = totalBCAmount+parseFloat(row.dueBcamount);
              totalTCAmount = totalTCAmount+parseFloat(row.dueTcamount);
          });
          $scope.totalTCAmount = totalTCAmount.toFixed(2);
          $scope.totalBCAmount = totalBCAmount.toFixed(2);
      };
      
      
      /**
         * save on dialog with validation
         */
      $scope.submitMutiDueDateOption = function(purInvDueDateDtls,purchaseInvoiceDueDateForm){
          debugger;
          angular.forEach(purInvDueDateDtls,function(row,index){
              if($('#txtMultiDueDate' + index).val()!="" && $('#txtMultiDueDate' + index).val()!=undefined)
                  row.multiDueDate = $('#txtMultiDueDate' + index).val();              
          });
          
          if (new validationService().checkFormValidity(purchaseInvoiceDueDateForm)) {
              debugger;
                  purchaseObject.isDueDate=true;
                  purchaseObject.dueDate = '';
                  purchaseObject.bcAmount = $scope.totalBCAmount;
                  purchaseObject.tcAmount = $scope.totalTCAmount;
                  purchaseObject.purInvDueDateDtls = purInvDueDateDtls;
                      
                  ngDialog.close();              
          } else {
              console.log(purInvDueDateDtls);
              debugger;
              toaster.pop('error', "Please fill the required fields", 
                      logger.getErrorHtmlNew(purchaseInvoiceDueDateForm.$validationSummary), 5000, 'trustedHtml');
          }
          
         
      }
      
    $scope.cancelng = function(){
        // $scope.purchaseInvoiceData.purInvDueDateDtls = [];
        ngDialog.close();
        if(purchaseObject.purInvDueDateDtls.length>0){
            
        }else{
            $scope.purchaseInvoiceData.purInvDueDateDtls = [];
        }
    }
    
});

app.controller('purchaseInvoiceViewCtrl', function($scope, $rootScope,sharedProperties,
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,$state) {

    $scope.purchaseTable = false;

    // Attach additional supporting files to an already-posted invoice.
    $scope.viewUploadBlock = false;
    $scope.viewUploadFile = function(element) {
        if (!element.files || element.files.length === 0) {
            return;
        }
        var maxSizeBytes = 12 * 1024 * 1024;
        if (element.files[0].size > maxSizeBytes) {
            logger.logError("File size exceeds 12MB. Please upload a smaller file.");
            element.value = '';
            return;
        }
        var blob = element.files[0].slice(0, element.files[0].size, '');
        $scope.viewExcelFile = new File([blob], element.files[0].name.replaceAll("#", "_"), {type: ''});
        element.value = '';
    };

    $scope.addViewUploadFile = function() {
        if (!$scope.viewExcelFile) {
            logger.logError("Please select the file");
            return;
        }
        var ext = $scope.viewExcelFile.name.split('.').pop();
        var allowedExt = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,eml,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG,EML';
        if (allowedExt.indexOf(ext) === -1) {
            logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.viewExcelFile.name + '\'');
            $scope.viewExcelFile = null;
            return;
        }
        var invoiceNo = $scope.purchaseInvoiceData && $scope.purchaseInvoiceData.puchaseInvoiceNo;
        if (!invoiceNo) {
            logger.logError("Invoice not loaded yet");
            return;
        }
        if ($scope.purchaseInvoiceData.files && $filter('filter')($scope.purchaseInvoiceData.files, {filename: $scope.viewExcelFile.name}, true).length > 0) {
            logger.logError($scope.viewExcelFile.name + " same file already added");
            return;
        }

        $scope.viewUploadBlock = true;
        var frmData = new FormData();
        frmData.append("file", $scope.viewExcelFile);
        frmData.append("quotation", invoiceNo);
        $http.post('app/Quotation/saveuploadfile', frmData, {
            transformRequest: angular.identity,
            headers: {'Content-Type': undefined}
        }).success(function() {
            if (!$scope.purchaseInvoiceData.files) {
                $scope.purchaseInvoiceData.files = [];
            }
            $scope.purchaseInvoiceData.files.push({
                filename: $scope.viewExcelFile.name,
                filepath: '',
                invoice: invoiceNo
            });
            $scope.viewExcelFile = null;
            $scope.viewUploadBlock = false;
            logger.logSuccess("File uploaded successfully");
        }).error(function() {
            $scope.viewUploadBlock = false;
            logger.logError("File upload failed");
        });
    };
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo;
    if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
        $scope.edit=false;
    }
    // fetching edit details
    else{
        $scope.edit=true;
        debugger;
        $http.get('app/purchaseinvoice/getViewData?purInvNo='+purchaseInvoiceNo).success(function(data) {
            debugger;
       	 LocalCurrencyExRate.getLoggedCompany(data.puchaseInvoiceDate).success(function(datas) {
    		    $scope.localCurrencyExRate = datas
    		});
            console.log('--------------',data);
            $scope.purchaseInvoiceData = data;
            $scope.normalizeEditVat($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }).error(function(data) {
        });
    }

    var purchaseInvoiceNo1=$stateParams.purchaseInvoiceNo1;
    if(purchaseInvoiceNo1 == undefined || purchaseInvoiceNo1 == null || purchaseInvoiceNo1 ==""){
        $scope.edit=false;
    }
    else{
        $scope.purchaseTable = true;
        $scope.edit=true;
        $http.get('app/purchaseinvoice/getViewData?purInvNo='+purchaseInvoiceNo1).success(function(data) {
            $scope.purchaseInvoiceData = data;
            $scope.normalizeEditVat($scope.purchaseInvoiceData.purchaseInvoiceDetail);

          	 LocalCurrencyExRate.getLoggedCompany(data.puchaseInvoiceDate).success(function(datas) {
       		    $scope.localCurrencyExRate = datas
       		});
            console.log('--------------',data);
        }).error(function(data) {
        });
    }

    $scope.cancel = function() {
          $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
    };
    
    $scope.cancel1 = function() {
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
    };
    
    /**
     * print PIN...
     */
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
     }

    $scope.calculateVatTax = function(percent, index){
        if(parseInt(percent)==5){
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctCode="10090022";
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctName="AE VAT STANDARD";
        } else {
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctCode="10090023";
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctName="AE VAT ZERO";
        }
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatCheck = true;
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxExcRate = 3.6725;
        var bcAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[index].bcAmount)||0;
        var pct = parseInt(percent)||0;
        var vatBc = parseFloat((bcAmt * pct / 100).toFixed(2));
        var vatTc = parseFloat((vatBc * 3.6725).toFixed(2));
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount = vatBc;
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount = vatTc;
    };

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
        var totalBCAmount=0.0,totalTCAmount=0.0,totalVatBCAmount=0.0,totalVatTCAmount=0.0,totalLocalAmount=0.0;
        angular.forEach(purchanceInvoiceDetail, function(row){
            totalBCAmount += (parseFloat(row.bcAmount)||0);
            totalTCAmount += (parseFloat(row.tcAmount)||0);
            totalLocalAmount += (parseFloat(row.localAmt)||0);
            if(row.vatCheck){
                totalVatBCAmount += (parseFloat(row.vatTaxBcAmount)||0);
                totalVatTCAmount += (parseFloat(row.vatTaxAmount)||0);
            }
        });
        $scope.subTotalLocalAmount = totalLocalAmount.toFixed(2);
        $scope.subTotalTCAmount = totalTCAmount.toFixed(2);
        $scope.subTotalBCAmount = totalBCAmount.toFixed(2);
        // vatTaxAmount ("Vat TC") is the tax's local-AED amount; vatTaxBcAmount is the
        // USD amount and belongs in the BC column only. Local/Grand totals must sum
        // totalVatTCAmount, or the AED tax total silently reports the USD figure.
        $scope.taxTotalLocalAmount = totalVatTCAmount.toFixed(2);
        $scope.taxTotalTCAmount = totalVatTCAmount.toFixed(2);
        $scope.taxTotalBCAmount = totalVatBCAmount.toFixed(2);
        $scope.grandTotalLocalAmount = (totalLocalAmount+totalVatTCAmount).toFixed(2);
        $scope.totalTCAmount = (totalTCAmount+totalVatTCAmount).toFixed(2);
        $scope.totalBCAmount = (totalBCAmount+totalVatBCAmount).toFixed(2);
        $scope.totalLocalAmount = totalLocalAmount.toFixed(2);
    };

    $scope.normalizeEditVat = function(detailList){
        if(!detailList) return;
        var vatAccts = ['10090022','10090023','10090026','10090027'];
        // Pair each VAT GL line with the expense line immediately before it in
        // sl_no order -- that's the only order save/post ever writes them in
        // (the expense row is inserted, then its VAT GL row right after, at
        // sl_no = expense.sl_no + 1). Matching by shortDetail narration instead
        // let a zero-rated line inherit "5% VAT" from an unrelated taxable line
        // elsewhere on the invoice that happens to share the same narration.
        for(var i=0; i<detailList.length; i++){
            if(String(detailList[i].accountHeadCode)=='10090022' && detailList[i-1])
                detailList[i-1].__hasStdVat = true;
            if(String(detailList[i].accountHeadCode)=='10090026' && detailList[i-1])
                detailList[i-1].__hasOOSVat = true;
            if(String(detailList[i].accountHeadCode)=='10090023' && detailList[i-1])
                detailList[i-1].__hasZeroVat = true;
        }
        for(var i=detailList.length-1; i>=0; i--){
            if(vatAccts.indexOf(String(detailList[i].accountHeadCode))>-1)
                detailList.splice(i,1);
        }
        angular.forEach(detailList, function(row, idx){
            if(row.subAccountCode == null) row.subAccountCode = '';
            if(row.isSubAccountCode == null) row.isSubAccountCode = (row.subAccountCode !== '');
            if(row.isCurrencyBlocked == null) row.isCurrencyBlocked = false;
            // VAT applies if the expense line carries VAT inline OR its own VAT GL
            // line (matched by position, not narration) was the standard 5% one.
            var isVat = (parseInt(row.vatTaxPercent)==5)
                    || (parseFloat(row.vatTaxAmount)||0) > 0
                    || (parseFloat(row.vatTaxBcAmount)||0) > 0
                    || row.__hasStdVat === true;
            var isOOS = row.__hasOOSVat === true;
            var isZero = row.__hasZeroVat === true;
            row.vatTaxPercent = isVat ? '5' : '0';
            // No paired VAT GL line of any kind found -> nothing was posted for this
            // row, i.e. Blank. Only a matched 10090023 line counts as an explicit
            // 0% (Zero-Rated) selection -- don't default to it blindly.
            row.vatOption = isVat ? '5' : (isOOS ? 'OOS' : (isZero ? '0' : ''));
            delete row.__hasStdVat;
            delete row.__hasOOSVat;
            delete row.__hasZeroVat;
            row.siNo = idx+1;
            // View is read-only: show the VAT amount exactly as posted (row.vatTaxAmount /
            // row.vatTaxBcAmount, already fetched from the DB by the view query) instead of
            // recalculating it from bcAmount * percent. That recompute belongs to the
            // Add/Edit screens, where the user can change the percent live -- on a View
            // screen it just overwrites the real ledger figures with a fresh guess, which
            // silently disagrees with the database whenever the two don't round the same way.
            row.vatCheck = isVat || isOOS || isZero;
            row.vatTaxAcctCode = row.vatOption=='5' ? '10090022' : (row.vatOption=='OOS' ? '10090026' : (row.vatOption=='0' ? '10090023' : ''));
            row.vatTaxAcctName = row.vatOption=='5' ? 'AE VAT STANDARD' : (row.vatOption=='OOS' ? 'VAT - Out of Scope' : (row.vatOption=='0' ? 'AE VAT ZERO' : ''));
            var vatExRate = parseFloat(row.exchangeRate) || 0;
            row.vatTaxTcAmount = vatExRate > 0
                ? parseFloat((parseFloat(row.vatTaxBcAmount || 0) * vatExRate).toFixed(2))
                : parseFloat(row.vatTaxBcAmount || 0);
        });
        $scope.calculateTotalAmount(detailList);
    };

});

// PendingView

app.controller('purinvPendingViewCtrl',function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService,ngDialog, toaster, $window,$state,$timeout)  {
    
    $scope.purchaseInvoiceData = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            approveDate :'',
            partyInvoiceNo :'',
            currency :'',
            description :'',
            supplier :'',
            partyInvoiceDate :'',
            exchangeRate:'',
            bcAmount:'',
            purchaseOrderNo :'',
            dueDate :'',
            isDueDate: false,
            company :'',
            tcAmount:'',
            purchaseInvoiceDetail : [],
            purInvDueDateDtls:[],
            pOList:[],
            subAccountCodeList:[],
            files:[],
            addblock:false
     };
   
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
	console.log('User ID',datas);
        $scope.userDetails=datas; 
    }).error(function(datas) {
    });
        
    var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo;
    if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
        $scope.edit=false;
    }else{
        // fetching edit details
        $http.post('app/dashboard/getUserObj').success(function(datas) { 
        	console.log('User ID',datas);
                $scope.userDetails=datas; 
            }).error(function(datas) {
            });
        $scope.edit=true;
        debugger;
        $http.get('app/purchaseinvoice/getPendingViewData?purchaseInvoiceNo='+purchaseInvoiceNo).success(function(data) {
	        console.log('data',data);
	        
            $scope.isEdit1 = true;
            $scope.subAccountList=data.subAccountCodeList;
            $scope.purchaseOrderList= data.pOList;
            $scope.userId = data.userId;
            $scope.approvChk = data.createdCode === $scope.userDetails.userId;
            console.log('App Chk',$scope.approvChk)
            $scope.purchaseInvoiceData = data;
            console.log("$scope.purchaseInvoiceDatadraft");
            console.log($scope.purchaseInvoiceData);
            $scope.normalizeEditVat($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }).error(function(data) {
        });
    }
   /*
     * var purchaseInvoiceNo1=$stateParams.purchaseInvoiceNo1;
     * if(purchaseInvoiceNo1 == undefined || purchaseInvoiceNo1 == null ||
     * purchaseInvoiceNo1 ==""){ $scope.edit=false; } else{ $scope.purchaseTable =
     * true; $scope.edit=true;
     * $http.get('app/purchaseinvoice/getPurchaseInvoiceDetail?purchaseInvoiceNo=='+purchaseInvoiceNo1).success(function(data) {
     * $scope.purchaseInvoiceData = data;
     * console.log($scope.purchaseInvoiceData); }).error(function(data) { }); }
     */
    $scope.cancel = function() {
        $location.path('invoice/purchaseinvoice/PurchaseInvoicePendingList');
    }
    
    $scope.cancelNoAccessUser = function() {
        $location.path('/invoice/purchaseinvoice/PurchaseInvoicePendingList');
    }
    
// UPLOAD STARTS
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
        //special character with file name changes //
       
        var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
        $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
       
       // $scope.excelfile.name = element.files[0].name.replaceAll("#","_");
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.purchaseInvoiceData.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.purchaseInvoiceData.fileList, {
                filename : $scope.excelfile.name
            }, true);
        }

       
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        }

        else {
            var frmData = new FormData();
            frmData.append("file", $scope.excelfile);
            $.ajax({
                type: "POST",
                url: "app/commonUtility/validateFile",
                data: frmData,
                contentType: false,
                processData: false,
                success: function(result) {
                    if (!result.success) {
                        logger.logError(result.message);
                    } else {
                        $timeout(function() {
                            $scope.files.push($scope.excelfile);
                            $scope.purchaseInvoiceData.fileList.push({
                                filename: $scope.excelfile.name,
                                filepath: '',
                                invoiceno: ''
                            });
                         }, 1000);
                    }
                }
            });

        }
    }
    $scope.deleteuploadfiles = function(filename) {
        
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });
        
       var myURL = 'app/purchaseinvoice/deleteFile';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.purchaseInvoiceData,
        }).success(function(data) {
            if (data == true) {
                angular.forEach(filelist, function(row, index) {
               if (filename != row.filename) {
                    $scope.tempfilename.push(row);
                }

            });
            }
        })
        
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
        $scope.files = $scope.tempfiles;
        $scope.purchaseInvoiceData.fileList = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    //END
    
    
    $scope.pendingApprove = function() {
        
        if($scope.purchaseInvoiceData.fileList.length > 0) {
            
            ngDialog.close();
            ngDialog.open({
                template : 'PurchaseapprovalNew',
                scope : $scope
            });
            $scope.getCurrentDate = function(){
                var today = new Date();
                var dd = today.getDate();
                var mm = today.getMonth() + 1;

                var yyyy = today.getFullYear();
                if (dd < 10) { dd = '0' + dd }
                if (mm < 10) { mm = '0' + mm }
                var today = dd + '/' + mm + '/' + yyyy;
                $scope.purchaseInvoiceData.approveDate  = today;
            }
                $scope.getCurrentDate();
            
        }else{
            logger.logError("The Supporting file is not uploaded.");
        }
        
        
    };
    
    $scope.closeDialog = function() {
        ngDialog.close();
    };

    // popup ok button
    
    $scope.chkInvApproved = false;
    $scope.confirmDialog  = function() {
    
     var year = (new Date).getFullYear();
        var approvadate=$scope.purchaseInvoiceData.approveDate;
        var apr=approvadate.split("/");
        
        if(year<apr[2]){
           
            logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
            $scope.purchaseInvoiceData.approveDate='';
      
        }else{
            
        
            $scope.purchaseInvoiceData.approveDate;
            $http.get('app/purchaseinvoice/approveInvoiceMain?purchaseInvoiceNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo + '&approveDate=' + $scope.purchaseInvoiceData.approveDate).success(function(result) {
                     
                   if (result.success) {
                             
                             result.code = result.purchaseInvoiceNo;
                             if ($scope.files.length > 0) {
                                 
                                 angular.forEach($scope.files, function(files, index) {
                                     var frmData = new FormData();
                                     frmData.append("file", files);
                                     frmData.append("quotation", result.code);
                                     $.ajax({
                                         type : "POST",
                                         url : "app/Quotation/saveuploadfile",
                                         data : frmData,
                                         contentType : false,
                                         processData : false,
                                         success : function(result) {
                                             logger.logSuccess("Created successfully!");
                                             $location.path("/invoice/purchaseinvoice/PurchaseInvoicePendingList");
                                         }
                                     });
                                 });
 
                             }
                             
                             logger.logSuccess("Approve Record Successfully!");
                             console.log("result")
                             ngDialog.close();

                            // $scope.pendingApprove1 = function() {
                                 $location.path("/invoice/purchaseinvoice/PurchaseInvoicePendingList");
                         // };
                           
                           
                          // alert(result.purchaseInvoiceNo);
                             var purchaseInvoiceNo = result.purchaseInvoiceNo;
                             $timeout(function() {
                                 var url = 'app/purchaseinvoice/print?purInvNo=' + result.purchaseInvoiceNo;
                                 var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                 wnd.print();
                             }, 1000);
                             
                             
                             
                            

                             
                             
                         
                   } else if (result.message.includes('Account Closed') || result.message.includes('voyage')) {
                       logger.logError(result.message);
                       $scope.purchaseInvoiceData.approveDate = '';
                   } else {

                       logger.logError("Approve Record Un Successfull");
                       ngDialog.close();
                       // $location.path("/transaction/creditnotehdr/pendingApprovalList");
                       $scope.getPendingApprovalList(formCodeID);
                         }
                     }).error(function(data) {
                         console.log("data" + data);
                     });
                     }

}

    $scope.calculateVatTax = function(percent, index){
        if(parseInt(percent)==5){
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctCode="10090022";
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctName="AE VAT STANDARD";
        } else {
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctCode="10090023";
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAcctName="AE VAT ZERO";
        }
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatCheck = true;
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxExcRate = 3.6725;
        var bcAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[index].bcAmount)||0;
        var pct = parseInt(percent)||0;
        var vatBc = parseFloat((bcAmt * pct / 100).toFixed(2));
        var vatTc = parseFloat((vatBc * 3.6725).toFixed(2));
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxBcAmount = vatBc;
        $scope.purchaseInvoiceData.purchaseInvoiceDetail[index].vatTaxAmount = vatTc;
    };

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
        var totalBCAmount=0.0,totalTCAmount=0.0,totalVatBCAmount=0.0,totalVatTCAmount=0.0,totalLocalAmount=0.0;
        angular.forEach(purchanceInvoiceDetail, function(row){
            totalBCAmount += (parseFloat(row.bcAmount)||0);
            totalTCAmount += (parseFloat(row.tcAmount)||0);
            totalLocalAmount += (parseFloat(row.localAmt)||0);
            totalVatBCAmount += (parseFloat(row.vatTaxBcAmount)||0);
            totalVatTCAmount += (parseFloat(row.vatTaxAmount)||0);
        });
        $scope.subTotalLocalAmount = totalLocalAmount.toFixed(2);
        $scope.subTotalTCAmount = totalTCAmount.toFixed(2);
        $scope.subTotalBCAmount = totalBCAmount.toFixed(2);
        // vatTaxAmount ("Vat TC") is the tax's local-AED amount; vatTaxBcAmount is the
        // USD amount and belongs in the BC column only. Local/Grand totals must sum
        // totalVatTCAmount, or the AED tax total silently reports the USD figure.
        $scope.taxTotalLocalAmount = totalVatTCAmount.toFixed(2);
        $scope.taxTotalTCAmount = totalVatTCAmount.toFixed(2);
        $scope.taxTotalBCAmount = totalVatBCAmount.toFixed(2);
        $scope.grandTotalLocalAmount = (totalLocalAmount+totalVatTCAmount).toFixed(2);
        $scope.totalTCAmount = (totalTCAmount+totalVatTCAmount).toFixed(2);
        $scope.totalBCAmount = (totalBCAmount+totalVatBCAmount).toFixed(2);
    };

    $scope.normalizeEditVat = function(detailList){
        if(!detailList) return;
        var vatAccts = ['10090022','10090023','10090026','10090027'];
        // Pair each VAT GL line with the expense line immediately before it in
        // sl_no order -- that's the only order save/post ever writes them in
        // (the expense row is inserted, then its VAT GL row right after, at
        // sl_no = expense.sl_no + 1). Matching by shortDetail narration instead
        // let a zero-rated line inherit "5% VAT" from an unrelated taxable line
        // elsewhere on the invoice that happens to share the same narration.
        for(var i=0; i<detailList.length; i++){
            if(String(detailList[i].accountHeadCode)=='10090022' && detailList[i-1])
                detailList[i-1].__hasStdVat = true;
            if(String(detailList[i].accountHeadCode)=='10090026' && detailList[i-1])
                detailList[i-1].__hasOOSVat = true;
            if(String(detailList[i].accountHeadCode)=='10090023' && detailList[i-1])
                detailList[i-1].__hasZeroVat = true;
        }
        for(var i=detailList.length-1; i>=0; i--){
            if(vatAccts.indexOf(String(detailList[i].accountHeadCode))>-1)
                detailList.splice(i,1);
        }
        angular.forEach(detailList, function(row, idx){
            if(row.subAccountCode == null) row.subAccountCode = '';
            if(row.isSubAccountCode == null) row.isSubAccountCode = (row.subAccountCode !== '');
            if(row.isCurrencyBlocked == null) row.isCurrencyBlocked = false;
            // VAT applies if the expense line carries VAT inline OR its own VAT GL
            // line (matched by position, not narration) was the standard 5% one.
            var isVat = (parseInt(row.vatTaxPercent)==5)
                    || (parseFloat(row.vatTaxAmount)||0) > 0
                    || (parseFloat(row.vatTaxBcAmount)||0) > 0
                    || row.__hasStdVat === true;
            var isOOS = row.__hasOOSVat === true;
            var isZero = row.__hasZeroVat === true;
            row.vatTaxPercent = isVat ? '5' : '0';
            // No paired VAT GL line of any kind found -> nothing was posted for this
            // row, i.e. Blank. Only a matched 10090023 line counts as an explicit
            // 0% (Zero-Rated) selection -- don't default to it blindly.
            row.vatOption = isVat ? '5' : (isOOS ? 'OOS' : (isZero ? '0' : ''));
            delete row.__hasStdVat;
            delete row.__hasOOSVat;
            delete row.__hasZeroVat;
            row.siNo = idx+1;
            // View is read-only: show the VAT amount exactly as posted (row.vatTaxAmount /
            // row.vatTaxBcAmount, already fetched from the DB by the view query) instead of
            // recalculating it from bcAmount * percent. That recompute belongs to the
            // Add/Edit screens, where the user can change the percent live -- on a View
            // screen it just overwrites the real ledger figures with a fresh guess, which
            // silently disagrees with the database whenever the two don't round the same way.
            row.vatCheck = isVat || isOOS || isZero;
            row.vatTaxAcctCode = row.vatOption=='5' ? '10090022' : (row.vatOption=='OOS' ? '10090026' : (row.vatOption=='0' ? '10090023' : ''));
            row.vatTaxAcctName = row.vatOption=='5' ? 'AE VAT STANDARD' : (row.vatOption=='OOS' ? 'VAT - Out of Scope' : (row.vatOption=='0' ? 'AE VAT ZERO' : ''));
            var vatExRate = parseFloat(row.exchangeRate) || 0;
            row.vatTaxTcAmount = vatExRate > 0
                ? parseFloat((parseFloat(row.vatTaxBcAmount || 0) * vatExRate).toFixed(2))
                : parseFloat(row.vatTaxBcAmount || 0);
        });
        $scope.calculateTotalAmount(detailList);
    };

 });

app.controller('purinvtableCtrl', function($scope,$http, $filter,logger,$timeout){
    var type;
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(!$scope.isEdit1)
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = '';
            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCode
            // = '';
                
            $http.get('app/purchaseinvoice/getAccountListNew?CompanyCode='+newValue).success(function(datas) {
                $scope.accountListData = [];
                $scope.accountList = datas;
                $scope.accountListData.push($scope.accountList);
            }).error(function(datas) {
            });
        }
        
        $http.get('app/commonUtility/getBothVesselListCompany?CompanyCode='+newValue).success(function(datas) {
            $scope.vesselList = datas;
            }).error(function(datas) {
        });
    });
  

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].bcAmount', function(newValue, oldValue) {
        debugger;
        console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail)
		   var dtlRow = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index];
		   var dtlCur = dtlRow ? dtlRow.currency : $scope.purchaseInvoiceData.currency;
		   var dtlExr = dtlRow ? dtlRow.exchangeRate : $scope.purchaseInvoiceData.exchangeRate;
		   var dtlTc  = dtlRow ? dtlRow.tcAmount : undefined;
		   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].localAmt =
		       $scope.calcLocalAmtAed(dtlTc, dtlExr, dtlCur, newValue);
        $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
    });
    
     $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].companyCode', function(newValue, oldValue) {
        debugger;
        type =newValue;
        /*if (newValue != '' && newValue != undefined && newValue =='C0028') {
            $http.get('app/commonUtility/getVoyageList').success(function(datas) {
                $scope.voyageList = datas;
                }).error(function(datas) {
            });
            }*/
         if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                });
       
        }
         
         if($scope.userDetails.userId=='E956' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode=='C0028'){
           	$scope.purchaseInvoiceData.tradeflag=true
           }
    });
     
     
     $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
    	 
    	 if (newValue != '' && newValue != undefined) {
    		 
    		   $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode).success(function(datas) {
                  if(datas.success==true){
                   //logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
    			   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].lockedvoyages=true;
                	 // $scope.purchaseInvoiceData.lockedvoyages=true;
                  }else{
	               $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].lockedvoyages=false;
	
                    }
                  
                  
                  // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                   }).error(function(datas) {
               });
    		 
    	 }
    	 
     });
    
    debugger;
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        

        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vesselCode=datas.vesselCode;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                    }).error(function(datas) {
                });
       
        }
    });
    
    
    $scope.isoperation=false;
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger;
        if ($scope.userDetails.userId != 'E739' && $scope.userDetails.userId != 'E849') {
            
            if(newValue !='50010005' ){
              $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                  
              if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5'))
                      && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                  
                  $http.get('app/commonUtility/voyageListByCompany?company='+type).success(function(datas) {
                      $scope.voyageList = datas;
                      }).error(function(datas) {
                  });
                    $scope.isoperation=true;
                    
               // alert("Inside isoperation" +$scope.isoperation);
                    $('#noramlDiv').hide();
                    $('#oprDiv').show();
                    
                }
              
              else{
                    $scope.isoperation=false;
                    $('#noramlDiv').show();
                    $('#oprDiv').hide();
                // alert("Outside" +$scope.isoperation);

                }
         }).error(function(response) {
         });
            }
        }
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                // Trade Debitors
                if(newValue == '10080001'){
                    $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                      if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                              && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                            isSubAccountCode =false;
                            
                        }
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
                    $http.get('app/commonUtility/getonlypayer').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });  
                    
                });
                }
                else if (newValue == '20050015') {
                    $http.get("app/purchaseinvoice/getaccounttype?accountType=" + newValue).success(function(response) {
                        $http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode = true;
                        }).error(function(datas) {
                        });

                    });


                }
                
                
                else if (newValue == '10070002' || newValue == '10120001' || newValue == '20010001' || newValue == '10090017'  || newValue == '10040007' || newValue == '10040008' || newValue == '10040004')
                {
                    $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                      //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                      if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                                  && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                            isSubAccountCode =false;
                            
                        }
                
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
                    $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    }); 
                   });
                
                }
                
                else if(newValue =='20020006'){ 
                    $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                        //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                        if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                                && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                            isSubAccountCode = false;
                            
                        }else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;;
                            $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                      
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                            
                    });
                }
                        
                    });
                }
               
               /* }).error(function(response) {
                });*/
                
                
               /*
                 * else if(newValue == '20010001' || newValue == '10090017' ||
                 * newValue == '10050001' || newValue == '10050002'){
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode
                 * =true;
                 * $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList =
                 * datas; }).error(function(datas) { }); }
                 */
              /*
                 * else if(newValue=='10120001' || newValue=='10070004'||
                 * newValue=='10070002'){
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                 * $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList =
                 * datas; }).error(function(datas) { }); }
                 */else if(newValue == '10070001'){
                     $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                         $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                       //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                         if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                                 && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                             isSubAccountCode =false;
                             
                         }else{
                    if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0003')
                        $scope.currencyList = [{id:'SGD',text:'SGD'}];
                    
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                    $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode).success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });   
                }
                 });
        }else if(newValue == '20010004'){
            $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
              //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                        && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                    isSubAccountCode =false;
                    
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                    $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });
                }
            });
                }else if(newValue == '20010002'){
                    $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                     // if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                        if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                                && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                            isSubAccountCode =false;
                            
                        }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                    $http.get('app/commonUtility/getAgentList').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });   
                }
                    });
                }
                
                else if (newValue == '10050001' || newValue == '10050002' || newValue == '10050006' || newValue == '10050007' || newValue == '50020002' || newValue == '50020001' || newValue == '10070004') {
                    $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accounttype=response.accountType;
                      //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                        if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                                && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                            isSubAccountCode =false;
                            
                        }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;

                    $http.get('app/commonUtility/getVessel').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                    });
                }
                    });
                }
             /*
                 * else if(newValue == '10050001'){
                 * 
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                 * 
                 * $http.get('app/commonUtility/getVessel').success(function(datas) {
                 * console.log("sub acct 6") console.log(datas)
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList =
                 * datas; }).error(function(datas) { }); }
                 */
                else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList=[];
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=false;
                }
                
                if(!$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode&&$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode!=undefined){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCode='';
                }
            
                if(newValue.substring(0, 4)=='1000'){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAsset=true;
                    $http.get('app/commonUtility/getassetList').success(function(datas) {
                        debugger;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].assetList = datas;
                        }).error(function(datas) {
                    });
                }
                
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if((!$scope.edit || $scope.isOnChange) && !$scope.isEdit1){
                    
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
                /* $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode=''; */
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityGO='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityFO='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].jvType='';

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
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvType=false;

                // commented for inter-company transaction
                /* $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=false; */
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=false;
                
                // code added for mandatory
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyageMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVesselMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isServiceMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployeeMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartmentMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgentMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocationMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomerMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplierMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignationMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenterMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGOMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFOMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequenceMan=false;
             
                

                angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    
                    
                    if(row.attributeName == "Voyage"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyage=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode != 'C0002'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyageMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVessel=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode != 'C0002'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVesselMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode != 'C0002'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isServiceMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployee=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployeeMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployeeMan=true;
                        }
                    }else if(row.attributeName == "Port"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPort=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortMan=true;
                        }
                    }else if(row.attributeName == "Department"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartment=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartmentMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartmentMan=true;
                        }
                    }else if(row.attributeName == "Agent"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgent=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgentMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgentMan=true;
                        }
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocationMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocationMan=true;
                        }
                    }else if(row.attributeName == "Customer"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomer=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomerMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomerMan=true;
                        }
                    }else if(row.attributeName == "Supplier"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplier=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplierMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplierMan=true;
                        }
                    }else if(row.attributeName == "Designation"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignation=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignationMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignationMan=true;
                        }
                    }else if(row.attributeName == "Cost Center"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenter=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenterMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenterMan=true;
                        }
                    }else if(row.attributeName == "Company"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompanyMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompanyMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGOMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGOMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFOMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFOMan=true;
                        }
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequenceMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequenceMan=true;
                        }
                    }else if(row.attributeName == "From Date"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isFromDate=true;
                    }else if(row.attributeName == "To Date"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isToDate=true;
                    }else if(row.attributeName == "JV Type"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvType=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvTypeMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvTypeMan=true;
                        }
                    }
                    });
                }).error(function(datas) {
            });    
                
                $timeout(function() {
                    var len=$scope.$index;
                    if( $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isFromDate==true){
                    $('#toDate' + len).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime: false
                    })
                    $('#fromDate' + len).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime: false
                    })
                   
                    
                    $("#toDate" + len).on("dp.change", function(e) {
                        var from = $("#txtfromDate" + len).val();
                        var date = from.split("/");
                        from = new Date(date[2], date[1] - 1, date[0]);
                        var to = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid To greater then  Valid From");
                            $("#txttoDate" + len).val('')
                        }else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toDate = $("#txttoDate" + len).val();
                        }

                    });
                    
                    $("#fromDate" + len).on("dp.change", function(e) {
                        var to = $("#txttoDate" + len).val();
                        var date = to.split("/");
                        to = new Date(date[2], date[1] - 1, date[0]);

                        var from = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid From less then  Valid To");
                            $("#txtfromDate" + len).val('')
                        }else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromDate = $("#txtfromDate" + len).val(); 
                        }

                    });
                    }
                    }, 500);
                
        //    if($scope.$index !=0){
                debugger;
                angular.forEach($scope.accountList, function(value, indexs) {
                    if(newValue == value.accountHeadCode){
                        if(!$scope.edit){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=value.currency;
                        }
                        // get exchange rate for currency
                        $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+value.currency).success(function(data) {
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                            if(!$scope.edit){
                                if(data.success){
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency=data.fromCurrency;
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency=data.toCurrency;
                                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+value.currency+'&invoicedate='+$scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) 
                                    {
                                      if(!$scope.edit)
                                       $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                                        else
                                        	$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate =  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate;
                                    }).error(function(data) {
                                    });
                                }else{
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency='';
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency='';
                                }
                            }
                            
                        }).error(function(data) {
                        });                        
                    }
                });
        //    } 
           /*
             * }else{ debugger; if(
             * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode
             * !='') logger.logError("Please select Company First");
             * 
             * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=''; }
             */
            console.log("accountCode="+newValue+"&supplierCode="+$scope.purchaseInvoiceData.supplier);
            if(!$scope.edit){
           $http.get("app/purchaseinvoice/getVatTax?accountCode="+newValue+"&supplierCode="+$scope.purchaseInvoiceData.supplier+"&company="+$scope.purchaseInvoiceData.company).success(function(response){
            debugger;
               console.log(response);
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatCheck=response.success;
               if(response.success){
                  
                   // VAT applies for this account; default the VAT % to 0%.
                   // calculateVatTax derives the VAT account (AE VAT ZERO) and zeroes the VAT amounts.
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxExcRate=response.purchaseInvoiceDetailBean.vatTaxExcRate;
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatOption='0';
                   $scope.calculateVatTax('0',$scope.$index);

               } else {
                   /*$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxAcctCode="";
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxAcctName="";
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxPercent="";
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxExcRate="";*/
               }
           });
            }
        }else{
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCode='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = [];
       // alert("ELSE isoperation" +isoperation);
         // alert("ELSE isoperationOnload" +isoperationOnload);
            $scope.isoperation=false;
            // $scope.isoperationOnload=true;
        }
        });
    
    /* Voyage On Change............... */
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.voyageList, function(value, indexs) {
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
    
  //Voyage based PORT display //
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
            $http.post('app/commonUtility/getPortByVoyage?voyageId='+newValue).success(function(datas) {
                $scope.portList = datas.portList;
            }); 
        }
        else{
            $http.get('app/commonUtility/getPortList').success(function(datas) {
                $scope.portList = datas;
                }).error(function(datas) {
            });  
        }
    })
   //Voyage based PORT display //
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].subAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20010001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '10070002' ||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10120001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10090017' ||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20010002' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10070004' ||
                     $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10040008' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20010004' ||
                     $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10040004' ||  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050015'){
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                    if(data.success){
                    	 if(!$scope.edit){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=data.currencyCode;
                    	 }else if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency==''){
                    		 $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=data.currencyCode;	 
                    	 }
                        if(data.isAgent =='Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001')
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                        else
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                    }else{
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                    }
                }).error(function(data) {
                });
            }else{
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
            }
        }else{
            
        }
    }); 
    
    // COMMENTED - SHAKTHI
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].vatTaxAcctCode', function(newValue, oldValue) {
        debugger;
       if(newValue != '' && newValue != undefined) {
// var draftpin =$scope.purchaseInvoiceData.purchaseDraftNo;
// if(draftpin.indexOf("DPI")>-1){
// $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatTaxPercent='0';
// }
//
// else
               if(newValue == '10090022'){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatOption='5';
           }else if(newValue == '10090026'){
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatOption='OOS';
           }else{
               $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatOption='0';
           }
           $scope.calculateVatTax($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vatOption,$scope.$index);
       }
    });
    
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger;
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency=data.fromCurrency;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency=data.toCurrency;
                  }).error(function(data) {
        });
            /*  $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) */
/*      
                  /*   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data.exchangeRate;
                    var tcAmount = Number((parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount)*parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate)));
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                    $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail)
                    if(!$scope.edit){
                  
                }
                    if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate == 0 || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate == '' || 
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate == undefined ||  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate == null){
                        
                        var tcamount = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount , bcamount = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount;
                        if(bcamount!=undefined && bcamount!=0 && bcamount!='' && tcamount!=undefined && tcamount!=0 && tcamount!=''){
                                var exg = Number(parseFloat(tcamount) /(parseFloat(bcamount)));
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = parseFloat($scope.checkIsNaN(exg)).toFixed(3);
                        }else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data.exchangeRate;
                        }
                        
                        
                        $scope.amountCalculationexchange(data.exchangeRate,[$scope.$index],$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                    }else{
                        $scope.amountCalculationexchange($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate,[$scope.$index],$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                    }
                   
                    
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                }                
          */
            
            $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
            	
            	if(!$scope.edit){
                	$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                } else if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate==''){
                	$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                }
                else{
                	 $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate =  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate;
                }
            	
            	 if(parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate) > 0) {
                     if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount != undefined && 
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount != '' && 
                        parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount) > 0) {
                         $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount = parseFloat($scope.checkIsNaN(Number(parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount) * parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate)))).toFixed(2);
                     }
                     else if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount != undefined && 
                             $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount != '' && 
                             parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount) > 0) {
                         $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].bcAmount = parseFloat($scope.checkIsNaN(Number(parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].tcAmount) / parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate)))).toFixed(2);
                     }
                 }

                 $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            	
            }).error(function(data) {
            });
        }
    });
});







app.controller('purinvtableCtrlView', function($scope,$http, $filter,logger){
    
    debugger;
   
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].vesselCode=datas.vesselCode;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                    }).error(function(datas) {
                });
       
        }
    });
    

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                if(newValue == '10080001'){
                    $http.get('app/commonUtility/getonlypayer').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
                        }).error(function(datas) {
                    });
                }
                
                else if (newValue == '10070002' || newValue == '10120001' || newValue == '20010001' || newValue == '10090017'  || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
                    $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });                                              
                }
                /*
                 * else if(newValue=='10120001'){
                 * $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList =
                 * datas;
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                 * }).error(function(datas) { }); }
                 */
                /*
                 * else if(newValue == '20010001' || newValue == '10090017'){
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode
                 * =true;
                 * $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList =
                 * datas;
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                 * }).error(function(datas) { }); }
                 */             
                else if(newValue == '10070001'){
                    $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }else if(newValue == '20010004'){
                    $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }else if(newValue == '20010002'){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;
                    $http.get('app/commonUtility/getAgentList').success(function(datas) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                        }).error(function(datas) {
                    });   
                }
                else if (newValue == '10070004' || newValue == '10050001' || newValue == '10050002' || newValue == '10050006' || newValue == '10050007' || newValue == '50020002' || newValue == '50020001') {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=true;

                    $http.get('app/commonUtility/getVessel').success(function(datas) {

                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                    });
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList=[];
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode=false;
                }
            
                if(newValue.substring(0, 4)=='1000'){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAsset=true;
                    $http.get('app/commonUtility/getassetList').success(function(datas) {
                        debugger;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].assetList = datas;
                        }).error(function(datas) {
                    });
                }
                
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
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
                /* $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode=''; */
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityGO='';
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].quantityFO='';
                }                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].jvType='';

                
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
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvType=false;

                // commented for inter-company transaction
                /* $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=false; */
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=false;
                
                // code added for mandatory
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyageMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVesselMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isServiceMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployeeMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartmentMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgentMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocationMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomerMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplierMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignationMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenterMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGOMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFOMan=false;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequenceMan=false;
             
                angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if(row.attributeName == "Voyage"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyage=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVessel=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployee=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isEmployeeMan=true;
                        }
                    }else if(row.attributeName == "Port"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPort=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortMan=true;
                        }
                    }else if(row.attributeName == "Department"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartment=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDepartmentMan=true;
                        }
                    }else if(row.attributeName == "Agent"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgent=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isAgentMan=true;
                        }
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocationMan=true;
                        }
                    }else if(row.attributeName == "Customer"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomer=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCustomerMan=true;
                        }
                    }else if(row.attributeName == "Supplier"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplier=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSupplierMan=true;
                        }
                    }else if(row.attributeName == "Designation"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignation=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isDesignationMan=true;
                        }
                    }else if(row.attributeName == "Cost Center"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenter=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCostCenterMan=true;
                        }
                    }else if(row.attributeName == "Company"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompany=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCompanyMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGO=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityGOMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFO=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isQuantityFOMan=true;
                        }
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequence=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode == 'C0001'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isPortSequenceMan=true;
                        }
                    }else if(row.attributeName == "JV Type"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvType=true;
                        if(row.isMandatory == 'Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvTypeMan=false;
                            else
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJvTypeMan=true;
                        }
                    }
                    });
                }).error(function(datas) {
            });             
                     
        }else{
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAccountCodeList = [];
        }
    });
    
    /* Voyage On Change............... */
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.voyageList, function(value, indexs) {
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

app.directive('formatNumber', function($filter) {
    return {
        require: 'ngModel',
        link: function(scope, element, attrs, ngModelCtrl) {
            function formatViewValue(value) {
                return value ? $filter('number')(parseFloat(value), 2) : ''; // Ensure it's a valid float
            }

            // Hard-cap at 2 decimal places -- money fields must never accept a 3rd
            // decimal digit (e.g. 348.536). Strip it live as the user types/pastes so
            // the value is never even entered, not just rounded on blur.
            function capTwoDecimals(raw) {
                if (raw == null || raw === '') { return raw; }
                var str = String(raw);
                var neg = str.charAt(0) === '-';
                if (neg) { str = str.substring(1); }
                // keep only digits, comma group separators, and a single dot
                var dot = str.indexOf('.');
                if (dot >= 0) {
                    var intPart = str.substring(0, dot);
                    var decPart = str.substring(dot + 1).replace(/[^0-9]/g, '').substring(0, 2);
                    str = intPart + '.' + decPart;
                }
                return (neg ? '-' : '') + str;
            }

            element.bind('input', function() {
                var current = element.val();
                var capped = capTwoDecimals(current);
                if (capped !== current) {
                    element.val(capped);
                    ngModelCtrl.$setViewValue(capped);
                }
            });

            // Convert formatted value back to number when updating model
            ngModelCtrl.$parsers.push(function(value) {
                return value ? parseFloat(capTwoDecimals(value).replace(/,/g, '')) : null; // Convert back to clean number
            });

            // Format the value when loading data
            ngModelCtrl.$formatters.push(function(value) {
                return formatViewValue(value);
            });

            // Format on blur
            element.bind('blur', function() {
                var formattedValue = formatViewValue(ngModelCtrl.$modelValue);
                element.val(formattedValue);
            });

            // Remove formatting when user focuses on input
            element.bind('focus', function() {
                element.val(ngModelCtrl.$modelValue);
            });
        }
    };
});

// Coerce the bound model to a string for the view so a static <select> with
// string <option value=".."> matches even when the server sends a number
// (e.g. vatTaxPercent comes back as an integer on edit/draft load).
app.directive('stringModel', function() {
    return {
        require: 'ngModel',
        link: function(scope, element, attrs, ngModelCtrl) {
            ngModelCtrl.$formatters.push(function(value) {
                return (value === null || value === undefined) ? value : String(value);
            });
        }
    };
});
