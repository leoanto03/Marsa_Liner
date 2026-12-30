'use strict';
app.controller('journalVoucherCtrlAdd', function($templateCache,$injector, $scope, $timeout,$filter, $rootScope, 
        $http, logger, $log, ngDialog, $modal, $location,sharedProperties,$stateParams,$state,toaster,validationService,LocalCurrencyExRate) {

  //$scope.tables = [];
    $scope.account = [];
    $scope.subGropList = [];
    $scope.subVoyageList = [];
    $scope.accountList = [];
    $scope.jvtypeList = [];
    $scope.activeList = [];
    $scope.isEdit =false;
    
    $scope.journalVoucher = {
            jvDate : '', jvNumber : '', narration : '',company : 'C0001', companyCode : 'C0001', companyLocation: '',dataOfIssue : '',approveDate : '',autoFlag : 'false',
            tables : [],files : [],userId : '',addblock : false,tradeflag : false,viewDisable : false,lockedvoyages:false,otherCostModule:false
        }
    
    
    $scope.activeList = [ {
        id : 'true',
        text : 'Yes'
    }, {
        id : 'false',
        text : 'No'
    } ];
	
	$scope.userId = '';
    
    var value = new Date().toLocaleDateString('en-GB');

  	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
  	 
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas; 
     	$scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    $rootScope.uploadFile = function(element) {
	const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	}
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.journalVoucher.addblock=false;
            }, 100);
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.journalVoucher.addblock=true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            if($scope.journalVoucher.files==null){
                $scope.journalVoucher.files = [];
            }
            obj = $filter('filter')($scope.journalVoucher.files, {
                filename : $scope.excelfile.name
            }, true);
        }


		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.objCBReceipt.files = [];
			$scope.excelfile.name = '';
			$scope.excelfile = '';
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
                            if ($scope.journalVoucher.files == undefined) {
                                $scope.journalVoucher.files = [];
                            }
                            $scope.journalVoucher.files.push({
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
    $scope.agentviewonly = false;

    

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        /// changed To remove Upload Mandatory for SRIKANT- Sedu Advise
        if (datas.userId == 'E498') {
            $scope.agentviewonly = false;

        }
        else if(datas.agent && datas.userId != 'E498'){
            $scope.agentviewonly = true;
        }
        $scope.journalVoucher.userId = datas.userId;
		$scope.userId = datas.userId;
        $scope.companyCode = datas.companyCode;
    }).error(function(datas) {
    });
    console.log($scope.userId);
    
 
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.journalVoucher.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.journalVoucher.addblock=false;
            }, 100);
        
        $scope.files = $scope.tempfiles;
        $scope.journalVoucher.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
    
    
    
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('jv')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
         setTimeout(window.close(),5000);
        // window.open('', '_self', '');
        // window.close();
         //window.open($rootScope.currentURL,'_self').close();
        // window.close();
     }else{
         window.localStorage.setItem('jv', $scope.currentURL);
     }
    $(window).unload(function(){
        localStorage.removeItem('jv');
          });
    $scope.draft = false;
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;

    /*$('.datetimepick').datetimepicker({
        minDate: "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime: false
    });*/
    $('#datetimepick').datetimepicker({
        minDate: "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
   /* $(function() {
        var year = (new Date).getFullYear();
        $( "#dataOfIssue" ).datetimepicker({
            minDate: new Date(year, 0, 1),
            maxDate: new Date(year, 11, 31),
            format : 'DD/MM/YYYY',
        pickTime: false
        });
    });*/
/*   $("#datetimepick").on("dp.change", function(e) {    console.log(e)             
          var from = e.date._i.y;
          if(from<2017){
              logger.logError("Account closed for year "+from);
              $("#calendar").val('');
            
          }
       
    });*/
    var totCountDeb = 0;
    var totCountDebUsd = 0;
    var totCountCre = 0;
    var totCountCreUsd = 0;
//    
//    $scope.getloggedcompany = function(){
//        $http.get('app/cashbankreceipt/getloggedcompany').success(function(data) {
//            $scope.userCompanyCode  = data.companyCode; 
//            console.log("code" +$scope.userCompanyCode  )
//          //code added to control 2016          
//               if($scope.userCompanyCode == 'C0001' || $scope.userCompanyCode == 'C0002')   
//                   {                     
//                   console.log("Company Code")                       
//                   console.log($scope.userCompanyCode)
//                   
//                   $("#datetimepick").on("dp.change", function(e) {    console.log(e)             
//                       var from = e.date._i.y;
//                       if(from<2017){
//                           logger.logError("Account closed for year "+from);
//                           $("#calendar").val('');
//                         
//                       }
//                    
//                 });
//                   $("#pi_date").on("dp.change", function(e) {    console.log(e)             
//                       var from = e.date._i.y;
//                       if(from<2017){
//                           logger.logError("Account closed for year "+from);
//                           $("#purchase_invoice_date").val('');
//                           $("#calendar").val('');
//                         
//                       }
//                    
//                 });
//                   
//                   }    
//        });
//    }
//    $scope.getloggedcompany();
    
    /*$scope.$watch('journalVoucher.dataOfIssue', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.journalVoucher.dataOfIssue = '';
                }
            })
        }
    });*/  
    

   
       $scope.getDropDownList = function() {
        
        $http.get('app/journalVoucher/getAccountHeadList').success(function(datas) {
            $scope.accountHeadList = datas;
            }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
        
        $http.get('app/journalVoucher/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
            }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
        
        $http.get('app/journalVoucher/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
            $scope.journalVoucher.company=foundItemDest.id;
            }).error(function(datas) {
        });
        
        /*$http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
            $scope.subAccountCodeList = datas.commonUtilityBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
        

        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
            }).error(function(datas) {
            logger.logError("Error Please Try Again");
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
        
        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvtypeList = datas.lJvTariffBean;
        }).error(function(data) {
          });
        
    }
    
    $scope.getDropDownList();
    
   /* $scope.$watch('journalVoucher.company', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.journalVoucher.dataOfIssue = '';
                }
            })
        $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
            $scope.companyCurrency=datas.CurrencyCode;
            }).error(function(datas) {
        });
        }
   });*/
    
   $scope.loadJVTable = function() {
        var jvtableRow = {};
        jvtableRow = {
            slNo : 1,
            subGropAccount : '',
            accountCode : '',
            subAccountCode :'',
            draftMode : '',
            jvDraftNumber : '',
            narration : '',
            currency : '',
            exchangeRate  : 1.0,
            bcDebitAmount : 0,
            tcDebitAmount : 0,
            bcCreditAmount: 0,
            tcCreditAmount: 0,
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
            fromCurrency: 0.0,
            toCurrency: 0.0,
            supplierCode:'',
            designationCode:'',
            costCenter :'',
            companyCode:$scope.journalVoucher.company,
            quantityGO:'',
            quantityFO:'',
            assetCode:'',
            isVoyage :false,
            isJvType :false,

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
            
            
        };
        $scope.journalVoucher.tables.push(jvtableRow);
        $scope.addRow($scope.journalVoucher.tables);
    }

    $scope.addRow = function(tables) {
        var len = tables.length;
        var table = {
                slNo : 1,
                subGropAccount : '',
                accountCode : '',
                subAccountCode :'',
         
                narration : '',
                currency : '',
                exchangeRate  : 1.0,
                bcDebitAmount : 0,
                tcDebitAmount : 0,
                bcCreditAmount: 0,
                tcCreditAmount: 0,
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
                fromCurrency: 0.0,
                toCurrency: 0.0,
                supplierCode:'',
                designationCode:'',
                costCenter :'',
                companyCode:$scope.journalVoucher.company,
                quantityGO:'',
                quantityFO:'',
                assetCode:'',
                isVoyage :false,
                isVessel :false,
                isJvType :false,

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
                attributeList :[]
            };
        table.slNo=len+1;
        $scope.journalVoucher.tables.push(table);
      };
    
      $scope.loadJVTable();
      
      $scope.removeRow = function(tables) {
          debugger;
          $scope.tablerow = [];
          angular.forEach(tables, function(row, index) {
              debugger;
              var check = row.select;
              if (check == undefined || check == "") {
                  $scope.tablerow.push(row);
              }
          });
          $scope.journalVoucher.tables = $scope.tablerow;   
          $scope.totalCalculation();
      };
    

    $scope.onChangeTcDebit = function(row,table) {
        debugger;
        row.bcDebitAmount =(parseFloat(row.tcDebitAmount)/parseFloat(row.exchangeRate)).toFixed(2);
        $scope.totalCalculation();
    }
    
    $scope.onChangeBcDebit = function(row,table) {
        debugger;
        row.tcDebitAmount =(parseFloat(row.bcDebitAmount)*parseFloat(row.exchangeRate)).toFixed(2);
        $scope.totalCalculation();
    }
    
    /**
     * tc to bc amount calculation on detail table
     */
    $scope.TCtoBCAmountCalculationForPartyAccountDetTbl= function(tcDebitAmount,trIndex,row){
        debugger;

       /* if( row.accountCode != '80000001' && row.accountCode != '70000002'){

            if(row.exchangeRate!=0 && row.exchangeRate!=""){
                var bcDebitAmount = Number(parseFloat(tcDebitAmount) / parseFloat(row.exchangeRate));
                row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
                $scope.totalCalculation();
            }
            else{
                row.exgRate=1.0;
                //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
                var bcDebitAmount = Number(parseFloat(tcDebitAmount) / row.exchangeRate);
                row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
                $scope.totalCalculation();
            }
        }else{*/

            if($scope.journalVoucher.autoFlag == "true" ){
                $scope.totalCalculation();
            }else{
                // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up
                // to 2 decimals is left untouched so this doesn't fight the cursor.
                var tcStr = String(tcDebitAmount);
                var dotIdx = tcStr.indexOf('.');
                if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
                    tcDebitAmount = parseFloat(tcDebitAmount).toFixed(2);
                    row.tcDebitAmount = tcDebitAmount;
                }
                if(row.exchangeRate!=0 && row.exchangeRate!=""){
                    var bcDebitAmount = Number(parseFloat(tcDebitAmount) / parseFloat(row.exchangeRate));
                    row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
                    $scope.totalCalculation();
                }
                else{
                    row.exgRate=1.0;
                    //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
                    var bcDebitAmount = Number(parseFloat(tcDebitAmount) / row.exchangeRate);
                    row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
                    $scope.totalCalculation();
                }
                // TC is the entered source -> set Local AED from it directly (3.6725).
                row.localDebitAmount = $scope.jvLocalAmtAed(tcDebitAmount, row.bcDebitAmount, row.currency);
                $scope.totalCalculation();
            }
       /* }*/

    }
    
    //tc to bc credit amount calculation on detail table
    $scope.TCtoBCAmountCalculation = function(tcCreditAmount,trIndex,row){
        debugger;
       /* if( row.accountCode != '80000001' && row.accountCode != '70000002'){
            if(row.exchangeRate!=0 && row.exchangeRate!=""){
                var bcCreditAmount = Number(parseFloat(tcCreditAmount) / parseFloat(row.exchangeRate));              
                row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                $scope.totalCalculation();
            }
            else{
                row.exgRate=1.0;              
                //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
                var bcCreditAmount = Number(parseFloat(tcCreditAmount) / row.exchangeRate);
                row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                $scope.totalCalculation();
            }
        }else{*/
            
            if($scope.journalVoucher.autoFlag == "true" ){
                $scope.totalCalculation();
            }else{
                // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up
                // to 2 decimals is left untouched so this doesn't fight the cursor.
                var tcStr = String(tcCreditAmount);
                var dotIdx = tcStr.indexOf('.');
                if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
                    tcCreditAmount = parseFloat(tcCreditAmount).toFixed(2);
                    row.tcCreditAmount = tcCreditAmount;
                }
                if(row.exchangeRate!=0 && row.exchangeRate!=""){
                    var bcCreditAmount = Number(parseFloat(tcCreditAmount) / parseFloat(row.exchangeRate));
                    row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                    $scope.totalCalculation();
                }
                else{
                    row.exgRate=1.0;
                    //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
                    var bcCreditAmount = Number(parseFloat(tcCreditAmount) / row.exchangeRate);
                    row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                    $scope.totalCalculation();
                }
                // TC is the entered source -> set Local AED from it directly (3.6725).
                row.localCreditAmount = $scope.jvLocalAmtAed(tcCreditAmount, row.bcCreditAmount, row.currency);
                $scope.totalCalculation();

            }

        /*}*/
    }
    
    /**
     * bc to tc amount calculation on detail table
     */
    $scope.BCtoTCAmountCalculationForPartyAccountDetTbl = function(bcDebitAmount,trIndex,row){
        /*if(row.exchangeRate!=0 && row.exchangeRate!=""){
            var bcDebitAmount = Number(parseFloat(bcDebitAmount) / parseFloat(row.exchangeRate));              
            row.tcDebitAmount = parseFloat(bcDebitAmount).toFixed(3);
            $scope.totalCalculation();
        }
        else{
            row.exgRate=1.0;              
            //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
            var bcDebitAmount = Number(parseFloat(bcDebitAmount) / row.exchangeRate);
            row.tcDebitAmount = parseFloat(bcDebitAmount).toFixed(3);
            $scope.totalCalculation();
        }*/
        
        /*if( row.accountCode != '80000001' && row.accountCode != '70000002'){
            if(bcDebitAmount!=undefined && bcDebitAmount!=0 && bcDebitAmount!=''){
                if(row.tcDebitAmount!=undefined && row.tcDebitAmount!=0 && row.tcDebitAmount!=""){
                    var tcDebitAmount = Number((parseFloat(row.tcDebitAmount)/parseFloat(bcDebitAmount)));
                    row.exchangeRate = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
                    $scope.totalCalculation();
                }
                else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                    var tcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
                    row.tcDebitAmount = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
                    $scope.totalCalculation();
                }else{
                    row.exchangeRate=1;
                    var bcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
                    row.tcDebitAmount = parseFloat($scope.checkIsNaN(bcDebitAmount)).toFixed(3);
                    $scope.totalCalculation();
                }
            }
        }else{*/
            
            if($scope.journalVoucher.autoFlag == "true" ){
                $scope.totalCalculation();
            }else{

                if(bcDebitAmount!=undefined && bcDebitAmount!=0 && bcDebitAmount!=''){
                    if(row.tcDebitAmount!=undefined && row.tcDebitAmount!=0 && row.tcDebitAmount!=""){
//                        var tcDebitAmount = Number((parseFloat(row.tcDebitAmount)/parseFloat(bcDebitAmount)));
//                        row.exchangeRate = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
                        var tcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
                        row.tcDebitAmount = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }
                    else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                        var tcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
                        row.tcDebitAmount = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }else{
                        row.exchangeRate=1;
                        var bcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
                        row.tcDebitAmount = parseFloat($scope.checkIsNaN(bcDebitAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }
                    // BC is the entered source -> set Local AED from it directly (3.6725).
                    // Use row.bcDebitAmount (the stored field), not the bcDebitAmount
                    // parameter -- it gets reassigned above to the TC result.
                    row.localDebitAmount = $scope.jvLocalAmtAed(row.tcDebitAmount, row.bcDebitAmount, row.currency);
                    $scope.totalCalculation();
                }

            }
       /* }*/
    }

    /**
     * bc to tc credit amount calculation on detail table
     */
    $scope.BCtoTCAmountCalculation = function(bcCreditAmount,trIndex,row){
        /*debugger;
        if(row.exchangeRate!=0 && row.exchangeRate!=""){
            var bcCreditAmount = Number(parseFloat(bcCreditAmount) / parseFloat(row.exchangeRate));              
            row.tcCreditAmount = parseFloat(bcCreditAmount).toFixed(3);
            $scope.totalCalculation();
        }
        else{
            row.exgRate=1.0;              
            //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.exgRate)*100/100);
            var bcCreditAmount = Number(parseFloat(bcCreditAmount) / row.exchangeRate);
            row.tcCreditAmount = parseFloat(bcCreditAmount).toFixed(3);
            $scope.totalCalculation();
        }*/
        
        /*if( row.accountCode != '80000001' && row.accountCode != '70000002'){
            
            if(bcCreditAmount!=undefined && bcCreditAmount!=0 && bcCreditAmount!=''){
                if(row.tcCreditAmount!=undefined && row.tcCreditAmount!=0 && row.tcCreditAmount!=""){
                    var tcDebitAmount = Number((parseFloat(row.tcCreditAmount)/parseFloat(bcCreditAmount)));
                    row.exchangeRate = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
                    $scope.totalCalculation();
                }
                else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                    var tcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
                    row.tcCreditAmount = parseFloat($scope.checkIsNaN(tcCreditAmount)).toFixed(3);
                    $scope.totalCalculation();
                }else{
                    row.exchangeRate=1;
                    var bcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
                    row.tcCreditAmount = parseFloat($scope.checkIsNaN(bcCreditAmount)).toFixed(3);
                    $scope.totalCalculation();
                }
            }
        }else{*/
            
            if($scope.journalVoucher.autoFlag == "true" ){
                $scope.totalCalculation();
            }else{
               
                if(bcCreditAmount!=undefined && bcCreditAmount!=0 && bcCreditAmount!=''){
                    if(row.tcCreditAmount!=undefined && row.tcCreditAmount!=0 && row.tcCreditAmount!=""){
//                        var tcDebitAmount = Number((parseFloat(row.tcCreditAmount)/parseFloat(bcCreditAmount)));
//                        row.exchangeRate = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
                        var tcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
                        row.tcCreditAmount = parseFloat($scope.checkIsNaN(tcCreditAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }
                    else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                        var tcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
                        row.tcCreditAmount = parseFloat($scope.checkIsNaN(tcCreditAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }else{
                        row.exchangeRate=1;
                        var bcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
                        row.tcCreditAmount = parseFloat($scope.checkIsNaN(bcCreditAmount)).toFixed(2);
                        $scope.totalCalculation();
                    }
                    // BC is the entered source -> set Local AED from it directly (3.6725).
                    // Use row.bcCreditAmount (the stored field), not the bcCreditAmount
                    // parameter -- it gets reassigned above in the last branch.
                    row.localCreditAmount = $scope.jvLocalAmtAed(row.tcCreditAmount, row.bcCreditAmount, row.currency);
                    $scope.totalCalculation();
                }
            }

       /* }*/
    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0

        return value;
    }

    /**
     * AED local amount for a JV detail row (Debit or Credit side), for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = the displayed/stored BC amount x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT $scope.localCurrencyExRate, which the server can return
     * imprecise, causing Local-Amount mismatches).
     */
    $scope.jvLocalAmtAed = function(tcVal, bcVal, currency){
        var tc = parseFloat(tcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return tc;
        }
        return parseFloat($scope.checkIsNaN(parseFloat(bcVal))) * 3.6725;
    };

    /**
     * exchange rate calculation and fetch into bc amount,tc amount on detail table
     */
    $scope.calculationExchangeRateForDebit= function(exchagerate,index,row){
        if(exchagerate>0){
            if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);       
                //row.exgRate=0;
            }else{
                if(isNaN(parseFloat(row.tcDebitAmount, 10))){
                    if(isNaN(parseFloat(row.bcDebitAmount, 10))){
//                        var bcDebitAmount = Math.floor(((isNaN(parseFloat(row.tcDebitAmount, 10))?0:row.tcDebitAmount) * parseFloat(exchagerate))*100)/100;
//                        var tcDebitAmount =  Math.floor(((isNaN(parseFloat(row.bcDebitAmount, 10))?0:row.bcDebitAmount) / parseFloat(exchagerate))*100)/100;
                        
                        var bcDebitAmount = Math.floor(((isNaN(parseFloat(row.tcDebitAmount, 10))?0:row.tcDebitAmount) / parseFloat(exchagerate))*100)/100;
                        var tcDebitAmount =  Math.floor(((isNaN(parseFloat(row.bcDebitAmount, 10))?0:row.bcDebitAmount) * parseFloat(exchagerate))*100)/100;
                        
                        row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
                        row.tcDebitAmount = parseFloat(tcDebitAmount).toFixed(2);
                    }else{
//                        var tcDebitAmount =  Math.floor(((isNaN(parseFloat(row.bcDebitAmount, 10))?0:row.bcDebitAmount) / parseFloat(exchagerate))*100)/100;
                        var tcDebitAmount =  Math.floor(((isNaN(parseFloat(row.bcDebitAmount, 10))?0:row.bcDebitAmount) * parseFloat(exchagerate))*100)/100;
                        row.tcDebitAmount = parseFloat(tcDebitAmount).toFixed(2);
                    }
                }else if(isNaN(parseFloat(row.tcCreditAmount, 10))){
                    if(isNaN(parseFloat(row.bcCreditAmount, 10))){
//                        var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) * parseFloat(exchagerate))*100)/100;
//                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) / parseFloat(exchagerate))*100)/100;
                        
                        var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) / parseFloat(exchagerate))*100)/100;
                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) * parseFloat(exchagerate))*100)/100;
                        
                        row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                        row.tcCreditAmount = parseFloat(tcCreditAmount).toFixed(2);
                    }else{
//                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) / parseFloat(exchagerate))*100)/100;
                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) * parseFloat(exchagerate))*100)/100;
                        row.tcCreditAmount = parseFloat(tcCreditAmount).toFixed(2);
                    }
                }else {
//                    var bcDebitAmount = Math.floor(((isNaN(parseFloat(row.tcDebitAmount, 10))?0:row.tcDebitAmount) * parseFloat(exchagerate))*100)/100;
                    var bcDebitAmount = Math.floor(((isNaN(parseFloat(row.tcDebitAmount, 10))?0:row.tcDebitAmount) / parseFloat(exchagerate))*100)/100;
                    row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
//                    var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) * parseFloat(exchagerate))*100)/100;
                    var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) / parseFloat(exchagerate))*100)/100;
                    row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                }              
                $scope.totalCalculation();
            }
           
        }else{
            row.bcDebitAmount = 0;
            row.bcCreditAmount = 0;
            $scope.totalCalculation();
        }
    }
    
    
    /**
     * exchange rate credit calculation 
     */
    $scope.calculationExchangeRateForCredit = function(exchagerate,index,row){
        
        if(exchagerate>0){
            if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);       
                //row.exgRate=0;
            }else{
                if(isNaN(parseFloat(row.tcCreditAmount, 10))){
                    if(isNaN(parseFloat(row.bcCreditAmount, 10))){
                        var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) / parseFloat(exchagerate))*100)/100;
                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) * parseFloat(exchagerate))*100)/100;
                        
                        row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                        row.tcCreditAmount = parseFloat(tcCreditAmount).toFixed(2);
                    }else{
                        var tcCreditAmount =  Math.floor(((isNaN(parseFloat(row.bcCreditAmount, 10))?0:row.bcCreditAmount) * parseFloat(exchagerate))*100)/100;
                        row.tcCreditAmount = parseFloat(tcCreditAmount).toFixed(2);
                    }
                }else {
                    var bcCreditAmount = Math.floor(((isNaN(parseFloat(row.tcCreditAmount, 10))?0:row.tcCreditAmount) / parseFloat(exchagerate))*100)/100;
                    row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
                }
                $scope.totalCalculation();
            }
           
        }else{
            row.bcCreditAmount = 0;
            $scope.totalCalculation();
        }
    }
    
    
    $scope.onChangeTcCredit = function(row,table) {
        debugger;
        row.bcCreditAmount = (parseFloat(row.tcCreditAmount)/parseFloat(row.exchangeRate)).toFixed(2);
        $scope.totalCalculation();
    }

    $scope.onChangeBcCredit = function(row,table) {
        row.tcCreditAmount = (parseFloat(row.bcCreditAmount)*parseFloat(row.exchangeRate)).toFixed(2);
        $scope.totalCalculation();
    }
    
    $scope.amountCalculationExchangeRate=function(exchangeRate,trIndex,row){
        if(exchangeRate>0){
            if(parseFloat(exchangeRate) < row.fromCurrency || parseFloat(exchangeRate) > row.toCurrency){
                logger.logError("Row "+(trIndex+1)+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);       
                row.exchangeRate=0;
            }else{               
                    row.bcCreditAmount = (parseFloat(row.tcCreditAmount)/parseFloat(exchangeRate)).toFixed(2);    
                    row.tcCreditAmount = (parseFloat(row.bcCreditAmount)*parseFloat(exchangeRate)).toFixed(2);
                    row.tcDebitAmount =(parseFloat(row.bcDebitAmount)*parseFloat(exchangeRate)).toFixed(2);
                    row.bcDebitAmount =(parseFloat(row.tcDebitAmount)/parseFloat(exchangeRate)).toFixed(2);
                    $scope.totalCalculation();               
            }
            
        }else{
            //row.bcAmount = 0;
            //$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }
    
    $scope.totalCalculation = function(){
        $scope.totaltcDebit = 0.0;
        $scope.totalbcDebit =0.0;
        $scope.totaltcCredit =0.0;
        $scope.totalbcCredit =0.0;
        
        $scope.totallocalDebit =0.0;
        $scope.totallocalCredit =0.0;
        angular.forEach($scope.journalVoucher.tables, function(row, rowindex) {
            $scope.totaltcDebit = (parseFloat($scope.totaltcDebit)+parseFloat(row.tcDebitAmount)).toFixed(2);
            $scope.totalbcDebit = (parseFloat($scope.totalbcDebit)+parseFloat(row.bcDebitAmount)).toFixed(2);
            $scope.totaltcCredit =(parseFloat($scope.totaltcCredit)+parseFloat(row.tcCreditAmount)).toFixed(2);
            $scope.totalbcCredit =(parseFloat($scope.totalbcCredit)+parseFloat(row.bcCreditAmount)).toFixed(2);
            
            $scope.totallocalDebit = ((parseFloat($scope.totallocalDebit) || 0) + (parseFloat(row.localDebitAmount) || 0)).toFixed(2);
            $scope.totallocalCredit = ((parseFloat($scope.totallocalCredit) || 0) + (parseFloat(row.localCreditAmount) || 0)).toFixed(2);

    });
    }

    // TC debit/credit totals must match only when every detail row (debit and
    // credit lines) is in the same currency. If rows carry different currencies,
    // TC totals naturally won't tie up, so skip that check and rely on BC only.
    $scope.shouldValidateTCAmount = function() {
        var rows = $scope.journalVoucher.tables;
        if (!rows || rows.length === 0) return true;
        var firstCurrency = rows[0].currency;
        var allCurrenciesMatch = true;
        angular.forEach(rows, function(row) {
            if (row.currency && row.currency != firstCurrency) {
                allCurrenciesMatch = false;
            }
        });
        return allCurrenciesMatch;
    }

    $scope.allowNumberCheck = function(row) {

        var newValue = row.journalDebit;
        var arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[2] == '-' || arr[2] === '.'))
            return;

        else if ((newValue != undefined && newValue != '' && isNaN(newValue))) {
            $scope.row.journalDebit = oldValue;
        }

    }

    $scope.numberCheck = function(row) {
        if (isNaN(row.tcDebitAmount)) {
            row.tcDebitAmount = 0;
        }else if(isNaN(row.bcDebitAmount)) {
            row.bcDebitAmount = 0;
        }else if(isNaN(row.tcCreditAmount)) {
            row.tcCreditAmount = 0;
        }else if(isNaN(row.bcCreditAmount)) {
            row.bcCreditAmount = 0;
        }

    }
    
    //jouneral start
    $scope.onSubmitpopup = function() {
      
    	 if (new validationService().checkFormValidity($scope.journalVoucherForm)) {

      if($scope.journalVoucher.files.length>0){
            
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
                    $scope.journalVoucher.jvDate  = $scope.journalVoucher.dataOfIssue;
                }
                    $scope.getCurrentDate();
            
     }else{
            
        logger.logError("The Supporting file is not uploaded.");
        
     }
      
    	 } else {
    		 
    		 function handleError(type, title, body, timeout, bodyOutputType) {
     		    // Toaster error
     		    toaster.pop(type, title, body, timeout, bodyOutputType);

     		 
     		}

     		// Usage
     		handleError(
     		    'error',
     		    "Please fill the required fields",
     		    logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary),
     		    5000,
     		    'trustedHtml'
     		);

    		/* toaster.pop('error', "Please fill the required fields", 
    	              logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary), 5000, 'trustedHtml');*/
      }
        
    };
    
    $scope.closeDialog = function() {
        ngDialog.close();
    };

    // popup ok button
    
    $scope.$watch('journalVoucher.jvDate', function(value, oldValue) {
        $scope.selectedrow = [];
        
     	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
 		    $scope.localCurrencyExRate = datas
 		});
     	 
        var invdate,approvadate,check1;
        angular.forEach($rootScope.displayedCollection, function(row, index) {
            var check = row.isSelected;
            if (check == true) {
              //  invdate=row.dataOfIssue;
                check1 = row.isSelected;
                // alert("hiiiiii");
                delete row['select'];
                $scope.selectedrow.push(row);
               
            } else {

            }
           // break;
        });
        
       
        var year = (new Date).getFullYear();
        approvadate=$scope.journalVoucher.jvDate
    //    var resd =invdate;
    //    var res =invdate.split("/");
        var apr=approvadate.split("/");
        
        if(year<apr[2]){
           
            logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
            $scope.journalVoucher.jvDate=''; 
        } else {
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
                if (datas) {
                    logger.logError("Account closed for year " + apr[2]);
                    $scope.journalVoucher.jvDate  = $scope.journalVoucher.dataOfIssue;
                }
            })
        }
    });
    
   /* var invdate,dataOfIssue,check1,oldalert,apr,oldcheck;
    
    // popup ok button
    if($stateParams.jvNumber1!=''){
    $scope.$watch('journalVoucher.dataOfIssue', function(value, oldValue) {
        $scope.selectedrow = [];
        
        angular.forEach($rootScope.displayedCollection, function(row, index) {
            var check = row.isSelected;
            if (check == true) {
              //  invdate=row.dataOfIssue;
                check1 = row.isSelected;
                // alert("hiiiiii");
                delete row['select'];
                $scope.selectedrow.push(row);
               
            } else {

            }
           // break;
        });
        
       
        var year = (new Date).getFullYear();
        dataOfIssue=$scope.journalVoucher.dataOfIssue

        apr=dataOfIssue.split("/");
        
        if(year<apr[2]){
      
            oldalert="System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.";
            oldcheck=true
        } else {
 
            
            for(var i=0;i<$scope.journalVoucher.tables.length;i++){
                if($scope.journalVoucher.tables[i].companyCode!=null && $scope.journalVoucher.tables[i].companyCode!='' && $scope.journalVoucher.tables[i].companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.journalVoucher.dataOfIssue+"&company="+$scope.journalVoucher.tables[i].companyCode).success(function(datas) {
                        if(datas){
                            var res = $scope.journalVoucher.dataOfIssue.split("/");
                          //  logger.logError("Account closed for year"+'\n'+ res[2]);
                            oldalert="Accounting period is closed. The draft JV date is " +  $scope.journalVoucher.dataOfIssue;
                            oldcheck=true
                        }else{
                            var resd =$scope.journalVoucher.dataOfIssue;
                            var res =$scope.journalVoucher.dataOfIssue.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                            //    logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                oldalert="System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.";
                                oldcheck=true
                               
                            }
                        }
                    })
                }
                }
        }
    });
    }*/
    
    $scope.chkInvApproved = false;
    $scope.confirmDialog  = function() {

    	 $scope.journalVoucher.viewDisable=true;
        ngDialog.close();
            $scope.journalVoucher.jvDate; 
          if($scope.journalVoucher.jvDate!=undefined){
               
                if($location.search().ledgerNo != undefined){
                    $scope.journalVoucher.ledgerNo=$location.search().ledgerNo;
                }
               // $scope.journalVoucher.dataOfIssue = $('#calendar').val();
                debugger;
             
                var isExgRateValid = $scope.validateExchangeRate($scope.journalVoucher);
             //   if(!oldcheck){
                if(isExgRateValid){
                    $scope.journalVoucher.totalbcDebit = $scope.totalbcDebit;
                    $scope.journalVoucher.totalbcCredit = $scope.totalbcCredit;
                    var formCode = "F0015";
                    $scope.journalVoucher.formCode = formCode;
                    if ($scope.totalbcDebit ==$scope.totalbcCredit) {
                    var tcCheckNeeded = $scope.shouldValidateTCAmount();
                    if (!tcCheckNeeded || $scope.totaltcDebit == $scope.totaltcCredit) {
                        console.log("test")
                        console.log($scope.journalVoucher);
                        if($scope.isEdit===false){
                           $http.post('app/journalVoucher/add', $scope.journalVoucher).success(function(result) {                    
                                if (result.success) {
                                    result.code = result.journalNo;
                                    if ($scope.files.length > 0) {
                                        //if($scope.journalVoucher.userId == "M001" || $scope.journalVoucher.userId == "M001" ||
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
                                                    $location.path("/transaction/journalvoucher/list");
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Journal Voucher added successfully..!");
                                    $location.path('transaction/journalvoucher/list');
                                    
                                    var journalNo = result.journalNo;
                                    var url = 'app/journalVoucher/print?journalNo=' + journalNo;
                                    var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                    wnd.print();                       
                                } else {
                                    if(result.message != null)
                                        logger.logError(result.message);
                                    else
                                        logger.logError("Journal Voucher unable to add..!");  
                                    $scope.journalVoucher.viewDisable=false;
                                }
                            }).error(function(data) {
                                console.log("data" + data);
                            });                          
                        }else{
                            console.log("$scope.journalVoucher:::::::::UPDATE::::::::::::::");    
                            console.log($scope.journalVoucher);
                                $http.post('app/journalVoucher/update', $scope.journalVoucher).success(function(result) {                        
                                    if(result) {
                                        logger.logSuccess("Journal Voucher updated successfully");
                                        $location.path('transaction/journalvoucher/list');        
                                    } else {
                                        logger.logError("Unable to update");
                                    }
                                }).error(function(data) {
                                   
                                });
                        }
                    } else {
                        logger.logError("Total TC Debit and Total TC Credit should be equal");
                        $scope.journalVoucher.viewDisable=false;
                    }
                    } else {
                        logger.logError("Total BC Debit and Total BC Credit should be equal");
                        $scope.journalVoucher.viewDisable=false;
                    }
                }else{
                    logger.logError($scope.logValidExgRateErrorMessage);
                    $scope.journalVoucher.viewDisable=false;
                }
    }else{
    	logger.logError("Please select the approve date to proceed...");
    }
                
             //   }else{
            //        logger.logError(oldalert);
           //     }
               
               // logger.logErrorHtml(errors);
            
               
}
  
    $scope.cancel = function() {
        $state.go('app.finance.transaction.journalvoucher.list');
    };
     
    
    /**
     * copy and edit functionality
     * 
     * get data and fetch into ui
     */
     $scope.isEdit=false;
     var rowCount=0;
     
     $scope.isEdit1 = false;
     var jvNumber=$stateParams.jvNumber;  
     
     if(jvNumber == undefined || jvNumber=="" || jvNumber==null){
         $scope.isEdit=false;
     }
     else{     
         
         var locationurl =$location.url();
         if(locationurl.indexOf("copyJournalVoucher") > -1){
             $scope.isEdit=false; 
         } else{             
             $scope.isEdit=true;
             
         }
     
       $http.get('app/journalVoucher/getJournalVoucherEditData?jvNumber='+jvNumber).success(function(data) {
console.log("edit data")
console.log(data)
$scope.isEdit1=true;
         if (data.isEdit == false) {
             logger.logError("Please Try Again");
         } else {
             $scope.journalVoucher=angular.copy(data); 
             $scope.journalVoucher.files=data.fileList;
             $scope.journalVoucher.tables=[];
             angular.forEach(data.tables, function(row, rowindex) {
                 $scope.journalVoucher.tables.push(row);
             });
             $scope.totalCalculation();
         }
        $scope.draft = true;
        
        }).error(function(data) {
       });
   }

   //draft method
     var jvNumber1=$stateParams.jvNumber1;  
     $scope.draft = false;
     if(jvNumber1 == undefined || jvNumber1=="" || jvNumber1==null){
         $scope.isEdit=false;
     }
     else{ 
        $http.get('app/journalVoucher/getJournalVoucherEditDataDraft?jvNumber='+jvNumber1).success(function(data) {
            console.log("Draft data")
            console.log(data)
            $scope.draft = true;
            $scope.isEdit1 = true;
            if('Y'== data.autoFlag){
                data.autoFlag='true';
            }else{
                data.autoFlag='false';
            }
           
         if (data.isEdit == false) {
             logger.logError("Please Try Again");
         } else {
             debugger;
             // Re-attach the Trade Creditors (20010001) invoice allocation held in
             // jv_creditor_inv_dtl_temp to its rows (jvSeqNo = row position in the draft),
             // so re-saving the draft keeps it instead of silently dropping it.
             angular.forEach(data.tables, function(draftRow, draftIndex) {
                 if (draftRow.accountCode == '20010001') {
                     draftRow.cbCBPInvoiceDtl = [];
                     angular.forEach(data.jvCreditorInvoiceDtl, function(alloc) {
                         if (alloc.jvSeqNo == draftIndex) {
                             draftRow.cbCBPInvoiceDtl.push({
                                 invoiceNo : alloc.invoice,
                                 invoiceAmount : alloc.invoiceAmt,
                                 paidTCAmount : alloc.payAmtLocal,
                                 paidBCAmount : alloc.payAmtUsd
                             });
                         }
                     });
                 }
             });
             console.log("Edit data of TEMP jV")
             console.log(data)
             $scope.journalVoucher=angular.copy(data);  
             $scope.journalVoucher.files=data.fileList;
             $scope.journalVoucher.tables=[];
             angular.forEach(data.tables, function(row, rowindex) {
                 $scope.journalVoucher.tables.push(row);
             });
             $scope.totalCalculation();
         }
        }).error(function(data) {
       });
   }
     
     
     if(jvNumber1!=''){
    	    $scope.$watch('journalVoucher.dataOfIssue', function(value, oldValue) {
    	        if (value != '' && value != undefined) {
    	         	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
    	     		    $scope.localCurrencyExRate = datas
    	     		});
    	            var res = value.split("/");
    	            for(var i=0;i<$scope.journalVoucher.tables.length;i++){
    	                if($scope.journalVoucher.tables[i].companyCode!=null && $scope.journalVoucher.tables[i].companyCode!='' && $scope.journalVoucher.tables[i].companyCode!=undefined){
    	                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.journalVoucher.dataOfIssue+"&company="+$scope.journalVoucher.tables[i].companyCode).success(function(datas) {
    	                        if(datas){
    	                            var res = $scope.journalVoucher.dataOfIssue.split("/");
    	                            logger.logError("Account closed for year"+'\n'+ res[2]);
    	                            $scope.journalVoucher.dataOfIssue = '';
    	                        }else{
    	                            
    	                           /* let today = new Date();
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
    	                            
    	                              var date1 = stringToDate($scope.journalVoucher.dataOfIssue, "dd/MM/yyyy", "/");
    	                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
    	                              
    	                              
    	                            
    	                       if(date1<date2 || date1>date2){
    	                           logger.logError("System will not allow backdated entry.");
    	                           $scope.journalVoucher.dataOfIssue='';
    	                       }*/
    	                            
    	                            
    	                            
    	                            
    	                            var resd =$scope.journalVoucher.dataOfIssue;
    	                            var res =$scope.journalVoucher.dataOfIssue.split("/");
    	                            var year = (new Date).getFullYear();
    	                            if(res[2]>year){
    	                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
    	                                $scope.journalVoucher.dataOfIssue = '';
    	                            }
    	                        }
    	                    })
    	                }else{
    	                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
    	                        if(datas){
    								var res = $scope.journalVoucher.dataOfIssue.split("/");
    	                            logger.logError("Account closed for year"+'\n'+res[2]);
    	                             $scope.journalVoucher.dataOfIssue = '';
    	                        }else{
    	                            var resd =$scope.journalVoucher.dataOfIssue;
    	                            var res =$scope.journalVoucher.dataOfIssue.split("/");
    	                            var year = (new Date).getFullYear();
    	                            if(res[2]>year){
    	                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
    	                                $scope.journalVoucher.dataOfIssue = '';
    	                            }
    	                        }
    	                    })
    	                } 
    	            }
    	         }
    	    });
    	    }

     //draft method
     $scope.logValidExgRateErrorMessage = "";
    /***
     * save and update functionality ********************************************************
     */
    
     $scope.onSubmit = function(journalVoucherForm,journalVoucherData,tables) {
    	 $scope.journalVoucher.viewDisable=true;
    	 logger.clearNew();
         if (new validationService().checkFormValidity($scope.journalVoucherForm)) {
             
             /*if(tables!=null && tables!='' && tables!=undefined){
             angular.forEach(tables, function(tables, index) {
                 if (tables.isSubAccountCode && tables.isSubAccountCodeCHA && tables.subAccountCode==''){
                     logger.logError("Sub account code Field is Requerird");
                 }
                 });
             }
            
             if($scope.journalVoucher.files!=null){ // Only Purpose for Copy JV
                  if($scope.journalVoucher.files.length > 0){
                      $scope.save();
                  }else{
                    logger.logError("The Supporting file is not uploaded.");
                  }
             }*/
             var subaccountcheck=false;
             if($scope.journalVoucher.files.length>0){
                 angular.forEach(tables, function(tables, index) {
                     if (tables.isSubAccountCode && tables.isSubAccountCodeCHA && tables.subAccountCode==''){
                     subaccountcheck=true;
                     }
                 });
             }
             if($scope.journalVoucher.files.length == 0){
                 logger.logError("The Supporting file is not uploaded.");
                 $scope.journalVoucher.viewDisable=false;
             }else if(subaccountcheck){
                         logger.logError("Sub account code Field is Required");
                         $scope.journalVoucher.viewDisable=false;
                 }else{
                     $scope.save();
                 }
             
             
             
             /*else{
                logger.logError("The Supporting file is not uploaded.");
             }*/
         } else {
           /* toaster.pop('error', "Please fill the required fields", 
              logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary), 5000, 'trustedHtml');*/
            
        
        	
        	 function handleError(type, title, body, timeout, bodyOutputType) {
        		    // Toaster error
        		    toaster.pop(type, title, body, timeout, bodyOutputType);

        		    /*// Log error
        		    logger.logErrorNew(type, title, body, timeout, bodyOutputType);*/
        		}

        		// Usage
        		handleError(
        		    'error',
        		    "Please fill the required fields",
        		    logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary),
        		    5000,
        		    'trustedHtml'
        		);

            $scope.journalVoucher.viewDisable=false;
         }

     };
     
     /*$scope.onSubmit = function(journalVoucherForm,journalVoucherData) {
         if (new validationService().checkFormValidity($scope.journalVoucherForm)) {
             if($scope.journalVoucher.files!=null){ // Only Purpose for Copy JV
                  if($scope.journalVoucher.files.length > 0){
                      $scope.save();
                  }else{
                    logger.logError("The Supporting file is not uploaded.");
                  }
             }else{
                logger.logError("The Supporting file is not uploaded.");
             }
         } else {
            toaster.pop('error', "Please fill the required fields", 
              logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary), 5000, 'trustedHtml');
         }
     };*/
      
    $scope.save = function() {
    	
      
       
   
        if($location.search().ledgerNo != undefined){
            $scope.journalVoucher.ledgerNo=$location.search().ledgerNo;
        }
        var amountcheck=false;
       // $scope.journalVoucher.dataOfIssue = $('#calendar').val();
        debugger;
        for(var i=0;i<$scope.journalVoucher.tables.length;i++){
            if($scope.journalVoucher.tables[i].tcDebitAmount==0 && $scope.journalVoucher.tables[i].bcDebitAmount==0 && $scope.journalVoucher.tables[i].tcCreditAmount==0 && $scope.journalVoucher.tables[i].bcCreditAmount==0){
                amountcheck=true;  
            }
        }
        var isExgRateValid = $scope.validateExchangeRate($scope.journalVoucher);
      
        if (($scope.totalbcDebit !=0 && $scope.totalbcCredit!=0) && !amountcheck) {
        if(isExgRateValid){
            $scope.journalVoucher.totalbcDebit = $scope.totalbcDebit;
            $scope.journalVoucher.totalbcCredit = $scope.totalbcCredit;
            $scope.journalVoucher.formCode = $('#form_code_id').val();
            if ($scope.totalbcDebit ==$scope.totalbcCredit) {
            var tcCheckNeeded = $scope.shouldValidateTCAmount();
            if (!tcCheckNeeded || $scope.totaltcDebit == $scope.totaltcCredit) {
                console.log("test")
                console.log($scope.journalVoucher);
                if($scope.isEdit===false){
                   $http.post('app/journalVoucher/add', $scope.journalVoucher).success(function(result) {                    
                        if (result.success) {
                            result.code = result.journalNo;
                            if ($scope.files.length > 0) {
                                //if($scope.journalVoucher.userId == "M001" || $scope.journalVoucher.userId == "M001" ||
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
                                            $location.path("/transaction/journalvoucher/list");
                                        }
                                    });
                                });

                            }
                            logger.logSuccess("Journal Voucher added successfully..!");
                            $location.path('transaction/journalvoucher/list');
                            
                            var journalNo = result.journalNo;
                            var url = 'app/journalVoucher/print?journalNo=' + journalNo;
                            var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                            wnd.print();                       
                        } else {
                            if(result.message != null)
                                logger.logError(result.message);
                            else
                                logger.logError("Journal Voucher unable to add..!");     
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });                          
                }else{
                    console.log("$scope.journalVoucher:::::::::UPDATE::::::::::::::");    
                    console.log($scope.journalVoucher);
                        $http.post('app/journalVoucher/update', $scope.journalVoucher).success(function(result) {                        
                            if(result) {
                                logger.logSuccess("Journal Voucher updated successfully");
                                $location.path('transaction/journalvoucher/list');        
                            } else {
                                logger.logError("Unable to update");
                            }
                        }).error(function(data) {
                           
                        });
                }
            } else {
                logger.logError("Total TC Debit and Total TC Credit should be equal");
                $scope.journalVoucher.viewDisable=false;
            }
            } else {
                logger.logError("Total BC Debit and Total BC Credit should be equal");
                $scope.journalVoucher.viewDisable=false;
            }
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
        }else {
            logger.logError("Amount is not to be zero!..");
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
       
       // logger.logErrorHtml(errors);
    };

    $scope.saveDraft = function(journalVoucherForm,journalVoucherData,tables) {  
    	 $scope.journalVoucher.viewDisable=true;
    	 var lockedclosevoyages=false;
        if (new validationService().checkFormValidity($scope.journalVoucherForm)) {
            
            var subaccountcheck=false;
            if($scope.journalVoucher.files.length>0){
                angular.forEach(tables, function(tables, index) {
                    if (tables.isSubAccountCode && tables.isSubAccountCodeCHA && tables.subAccountCode==''){
                    subaccountcheck=true;
                    }
                });
            }
            
            if($scope.journalVoucher.files.length == 0){
                logger.logError("The Supporting file is not uploaded.");
                $scope.journalVoucher.viewDisable=false;
            }else if(subaccountcheck){
                logger.logError("Sub account code Field is Required");
                $scope.journalVoucher.viewDisable=false;
        }else{   
                let hasLockedVoyage = $scope.journalVoucher.tables.some(item => item.lockedvoyages === true);
    
				if (hasLockedVoyage == true && $scope.totalbcDebit > 500 && $scope.totalbcCredit > 500) {
					lockedclosevoyages = true;
				}
				if ($scope.journalVoucher.closermodule === 'Y') {
					lockedclosevoyages = false;
				}
                   if(!lockedclosevoyages){
                   var isExgRateValid = $scope.validateExchangeRate($scope.journalVoucher);
                   if(isExgRateValid){
                   console.log("inside draft save")
                   //$scope.journalVoucher.dataOfIssue = $('#calendar').val();
                   console.log("JV")   
                   console.log($scope.journalVoucher);  
                   $scope.journalVoucher.formCode = $('#form_code_id').val();
                   if ($scope.totalbcDebit ==$scope.totalbcCredit) {
                   var tcCheckNeeded = $scope.shouldValidateTCAmount();
                   if (!tcCheckNeeded || $scope.totaltcDebit == $scope.totaltcCredit) {
                             $http.post('app/journalVoucher/addDraft', $scope.journalVoucher).success(function(result) {
                                   if (result.success) {
                                	   $scope.journalVoucher.viewDisable=false;
                                       result.code = result.journalNo;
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
                                                       $location.path("/transaction/journalvoucher/list");
                                                   }
                                               });
                                           });

                                       }
                                       logger.logSuccess("Journal Voucher Draft added successfully..!");
                                        $location.path('transaction/journalvoucher/list');                           
                                       var journalNo = result.journalNo;                     
                                   } else {
                                       if(result.message != null)
                                           logger.logError(result.message);
                                       else
                                           logger.logError("Journal Voucher unable to add..!");        
                                   }
                               }).error(function(data) {
                                   console.log("data" + data);
                               });
                   } else {
                	   $scope.journalVoucher.viewDisable=false;
                       logger.logError("Total TC Debit and Total TC Credit should be equal");
                   }
                   } else {
                	   $scope.journalVoucher.viewDisable=false;
                       logger.logError("Total BC Debit and Total BC Credit should be equal");
                   }

                  // logger.logErrorHtml(errors);
                   }  else{
                	   $scope.journalVoucher.viewDisable=false;
                       logger.logError($scope.logValidExgRateErrorMessage);
                   }
                  }else{
                	   logger.logError($scope.journalVoucher.message); 
                	   $scope.journalVoucher.viewDisable=false;
                   }
                   
        }
                   
        } else {
         /*    toaster.pop('error', "Please fill the required fields", 
               logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary), 5000, 'trustedHtml');*/
        	
        	
        	 function handleError(type, title, body, timeout, bodyOutputType) {
     		    // Toaster error
     		    toaster.pop(type, title, body, timeout, bodyOutputType);

     		    /*// Log error
     		    logger.logErrorNew(type, title, body, timeout, bodyOutputType);*/
     		}

     		// Usage
     		handleError(
     		    'error',
     		    "Please fill the required fields",
     		    logger.getErrorHtmlNew($scope.journalVoucherForm.$validationSummary),
     		    5000,
     		    'trustedHtml'
     		);
             $scope.journalVoucher.viewDisable=false;
        }
    };
    
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";
    
    $scope.validateExchangeRate = function(journalVoucher){
        debugger;
        var DtlLogErrMessage = "",loggerMsg="", isFlag=true;
        
        var jvLength= journalVoucher.tables.length;
        if(jvLength>0){
            angular.forEach(journalVoucher.tables,function(row,index){
                if(parseFloat(row.exchangeRate) < row.fromCurrency 
                        || parseFloat(row.exchangeRate) > row.toCurrency){
                    if(DtlLogErrMessage==""){
                        DtlLogErrMessage = "Row "+(index+1)+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency+"<br>";      
               
                        row.exchangeRate=0;                        
                    }else{
                        DtlLogErrMessage += "Row "+(index+1)+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency;
                        
                        row.exchangeRate=0;                           
                    }                       
                }
            });   
            loggerMsg = DtlLogErrMessage;
            if(loggerMsg !=""){
                isFlag = false;
                $scope.logValidExgRateErrorMessage = loggerMsg;                   
            }                   
        }        
        return isFlag;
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
app.controller('journalVoucherViewCtrl', function($templateCache,$injector, $scope, $timeout,$filter, $rootScope,
        $http, logger, $log, ngDialog, $modal, $location,sharedProperties,$stateParams,$state,toaster,validationService) {

    $scope.showInvoiceDetails = false;
    $scope.toggleInvoiceDetails = function() {
        $scope.showInvoiceDetails = !$scope.showInvoiceDetails;
    };

    var jvNumber=$stateParams.jvNumber;  
    
    if(jvNumber == undefined || jvNumber=="" || jvNumber==null){
        $scope.viewJv=false;
    }
    else{       
      $scope.viewJv=true;
      $http.get('app/journalVoucher/getJournalVoucherViewData?journalNo='+jvNumber).success(function(data) {
        if (data.viewJv == false) {
            logger.logError("Please Try Again");
        } else {
            $scope.journalVoucher=angular.copy(data);  
            console.log($scope.journalVoucher);
            $scope.totalCalculation();
        }
       }).error(function(data) {
      });
  }
    
    var jvNumbe1r=$stateParams.jvNumber1;  
    $scope.journalTable = false;
    if(jvNumbe1r == undefined || jvNumbe1r=="" || jvNumbe1r==null){
        $scope.viewJv=false;
    }
    else{       
      $scope.viewJv=true;
      $scope.journalTable = true;
      $http.get('app/journalVoucher/getJournalVoucherViewData?journalNo='+jvNumbe1r).success(function(data) {
        if (data.viewJv == false) {
            logger.logError("Please Try Again");
        } else {
            $scope.journalVoucher=angular.copy(data);  
            console.log($scope.journalVoucher);
            $scope.totalCalculation();
        }
       }).error(function(data) {
      });
  }

    $scope.totalCalculation = function(){
        $scope.totaltcDebit = 0.0;
        $scope.totalbcDebit =0.0;
        $scope.totaltcCredit =0.0;
        $scope.totalbcCredit =0.0;
        
        $scope.totallocalDebit =0.0;
        $scope.totallocalCredit =0.0;
        angular.forEach($scope.journalVoucher.tables, function(row, rowindex) {
            $scope.totaltcDebit = (parseFloat($scope.totaltcDebit)+parseFloat(row.tcDebitAmount)).toFixed(2);
            $scope.totalbcDebit = (parseFloat($scope.totalbcDebit)+parseFloat(row.bcDebitAmount)).toFixed(2);
            $scope.totaltcCredit =(parseFloat($scope.totaltcCredit)+parseFloat(row.tcCreditAmount)).toFixed(2);
            $scope.totalbcCredit =(parseFloat($scope.totalbcCredit)+parseFloat(row.bcCreditAmount)).toFixed(2);
            
            $scope.totallocalDebit = ((parseFloat($scope.totallocalDebit) || 0) + (parseFloat(row.localDebitAmount) || 0)).toFixed(2);
            $scope.totallocalCredit = ((parseFloat($scope.totallocalCredit) || 0) + (parseFloat(row.localCreditAmount) || 0)).toFixed(2);
    });
    }
    /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        //var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    $scope.cancel = function() {
        $state.go('app.finance.transaction.journalvoucher.list');
    };
    
    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };
    
    // FILE UPLOAD VIEW SCREEN STARTS
    
    $scope.upload = false;
    $scope.viewInvoiceHeader = {
            
            files : [] 
 
    };

    $rootScope.uploadFile = function(element) {
	   
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    
    $scope.adduploadfiles = function() {
//      alert(1);
      var obj = []

      if ($scope.checkundefined($scope.excelfile)) {
          logger.logError("Please select the file");
      } else {
          obj = $filter('filter')($scope.viewInvoiceHeader.files, {
              filename : $scope.excelfile.name
          }, true);
      }

      var file = $scope.excelfile.name.split('.').pop();
      var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
      if (!ext.includes(file)) {
          logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
          $scope.objCBReceipt.files = [];
          $scope.excelfile.name = '';
          $scope.excelfile = '';
      }
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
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
                            $scope.viewInvoiceHeader.files.push({
                                filename: $scope.excelfile.name,
                                filepath: '',
                                viewInvoiceHeader: ''
                            });
                            $scope.excelfile
                        }, 1000);
                    }
                }
            });

        }




    }
    
    $scope.deleteuploadfiles = function(filename) {
//      alert(2);
      $scope.tempfiles = [];
      $scope.tempfilename = [];
      angular.forEach($scope.files, function(value, index) {
          if (filename != value.name) {
              $scope.tempfiles.push(value);
          }

      });

      angular.forEach($scope.viewInvoiceHeader.files, function(value, index) {
          if (filename != value.filename) {
              $scope.tempfilename.push(value);
          }

      });
      $scope.files = $scope.tempfiles;
      $scope.viewInvoiceHeader.files = $scope.tempfilename;

  }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
     $scope.upload = function() {
        
        if ($scope.files.length > 0) {

            angular.forEach($scope.files, function(files, index) {
                var frmData = new FormData();
                frmData.append("file", files);
                frmData.append("quotation",  $stateParams.jvNumber);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        logger.logSuccess("Upload successfully!");
                        $location.path("/transaction/journalvoucher/list");
                    }
                });
            });

        }
        
       else{
            logger.logError("Please choose a file and click add(+) button")
        }
    
    }
    
    
});
app.controller('tableCtrlJV', function($scope,$http, $filter,logger,$stateParams,ngDialog,$controller){
	$scope.journalVoucher.list=[];
    /*$scope.$watch('journalVoucher.tables[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if($scope.isEdit1==false){
               
                $scope.journalVoucher.tables[$scope.$index].accountCode = '';
                $scope.journalVoucher.tables[$scope.$index].voyageCode='';
                $scope.journalVoucher.tables[$scope.$index].vesselCode='';
                $scope.journalVoucher.tables[$scope.$index].sectorCode='';
                $scope.voyageList=[];
            }
                 
        }
    });*/
	 if($stateParams.jvNumber1==''){
    $scope.$watch('journalVoucher.tables[trIndex].companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            if(!$scope.isEdit1)
                $scope.journalVoucher.tables[$scope.$index].accountCode = '';
           // $scope.journalVoucher.tables[$scope.$index].voyageCode='';
           // $scope.journalVoucher.tables[$scope.$index].vesselCode='';
            //$scope.journalVoucher.tables[$scope.$index].sectorCode='';
            $scope.voyageList=[];
            $scope.company = newValue;
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.journalVoucher.dataOfIssue+"&company="+$scope.company).success(function(datas) {
                if(datas){
                    var res = $scope.journalVoucher.dataOfIssue.split("/");
                    logger.logError("Account closed for year"+'\n'+ res[2]);
                    $scope.journalVoucher.dataOfIssue = '';
                }
            })
        }
        
    	 if($scope.journalVoucher.userId=='E956' && $scope.journalVoucher.tables[$scope.$index].companyCode=='C0028'){
          	$scope.journalVoucher.tradeflag=true
          }
    	 
     });
	 }
    
        $scope.$watch('journalVoucher.tables[trIndex].voyageCode', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                    $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    	if($scope.journalVoucher.draftMode!='D'){
                        $scope.journalVoucher.tables[$scope.$index].vesselCode=datas.vesselCode;
                        $scope.journalVoucher.tables[$scope.$index].sectorCode=datas.sectorCode;
                    	}
                        }).error(function(datas) {
                    });
                    
                    
          /*          $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.journalVoucher.tables[$scope.$index].accountCode).success(function(datas) {
                        if(datas.success==true){
                      //   logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
          			   //$scope.journalVoucher.tables[$scope.$index].voyageCode='';
                        	$scope.journalVoucher.lockedvoyages=true;
                        	$scope.journalVoucher.tables[$scope.$index].lockedvoyages=true;
                        	var lockedselectedrow=$scope.journalVoucher.tables[$scope.$index].slNo;
                        	$scope.journalVoucher.list.push(lockedselectedrow);
                        	var lockedrows=$scope.journalVoucher.list.join(',');
                        	$scope.journalVoucher.message="The Rows "+lockedrows+" selected voyage is already closed in WPR, and the total amount exceeds $500."
                        }else{
	                         $scope.journalVoucher.tables[$scope.$index].lockedvoyages=false;
	                     }
                        
                        // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                         }).error(function(datas) {
                     });*/
           
            }
        });
    
    $scope.$watch('journalVoucher.tables[trIndex].accountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
         /*   if($scope.journalVoucher.tables[$scope.$index].companyCode !='' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0028' && response.accountType != 'P') {
                $http.get('app/commonUtility/getVoyageList').success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
                
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    type=response.accountType;
                    if(response.accountType == 'P'){
                        $scope.voyageList=[];
                        $http.get('app/commonUtility/voyageListByCompany?company='+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                        $scope.voyageList = datas;
                        }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                    }
                }).error(function(response) {
                });
                
                
                
                
                }*/
                if($scope.journalVoucher.tables[$scope.$index].companyCode !='' && response.accountType == 'P') {
                    debugger;
                   $scope.voyageList=[];
                    $http.get('app/commonUtility/voyageListByCompany?company='+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
               }
                else{
                    $scope.voyageList=[];
                    $http.get('app/commonUtility/voyageListByCompany?company='+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
                
                } 
            }).error(function(response) {
            });
          /*  if($scope.journalVoucher.tables[$scope.$index].companyCode !=''){
            
            }*/
            /*if($scope.journalVoucher.tables[$scope.$index].companyCode !='' ) {
                debugger;
               $scope.voyageList=[];
                $http.get('app/commonUtility/voyageListByCompany?company='+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                $scope.voyageList = datas;
                }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
           }*/
            $scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked=false;

            // Trade Creditors (20010001) invoice-allocation popup: leaving that account head
            // takes the popup, the debit lock and any picked invoices with it.
            if(newValue != '20010001' && $scope.journalVoucher.tables[$scope.$index].isTradeCreditors){
                var leftCreditorRow = $scope.journalVoucher.tables[$scope.$index];
                leftCreditorRow.isTradeCreditors = false;
                leftCreditorRow.isTCDisable = false;
                leftCreditorRow.isBCDisable = false;
                leftCreditorRow.cbCBPInvoiceDtl = [];
            }

            if(newValue == '10080001' || newValue == '20020002'  ||  newValue== '10090004'  ){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;
                // Trade Debtors - same invoice-popup drill-down as CBR's "Trade
                // Debtors" account head, patching into bcDebitAmount/tcDebitAmount.
                // Lock TC/BC Debit as soon as the account head is 10080001 (same
                // as CBR) rather than only after a popup save, so the fields stay
                // locked when a draft carrying this account head is reloaded for
                // edit - isTCDisable/isBCDisable are client-side-only flags and
                // aren't persisted, so they'd otherwise reset to editable on load.
                if(newValue == '10080001'){
                    $scope.journalVoucher.tables[$scope.$index].isTradeDebtors = true;
                    $scope.journalVoucher.tables[$scope.$index].isTCCreditDisable = true;
                    $scope.journalVoucher.tables[$scope.$index].isBCCreditDisable = true;
                } else {
                    $scope.journalVoucher.tables[$scope.$index].isTradeDebtors = false;
                }

                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    debugger;
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                
            }
                });
            }
            
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                        $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                   
                        $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas; 
                   
                });
            }
                    
                });
            }
            
            
            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001'   || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                // Trade Creditors - same invoice-popup drill-down as Bank Payment, patching
                // into tcDebitAmount/bcDebitAmount (paying a creditor is a Debit). Lock the
                // Debit TC/BC as soon as the account head is 20010001 so they stay locked
                // when a draft is reloaded - isTCDisable/isBCDisable are client-only flags.
                if(newValue == '20010001'){
                    var creditorRow = $scope.journalVoucher.tables[$scope.$index];
                    creditorRow.isTradeCreditors = true;
                    creditorRow.isTCDisable = true;
                    creditorRow.isBCDisable = true;
                    if(!creditorRow.cbCBPInvoiceDtl){
                        creditorRow.cbCBPInvoiceDtl = [];
                    }
                }

                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
                });
            }
            
     
            /*else if(newValue=='10070002' || newValue=='10120001'){
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }  */ 
           /* else if(newValue=='10070004'){
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=false;


                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }   */
            /*else if(newValue == '20010001' || newValue == '10090017')
            {
                $scope.journalVoucher.tables[$scope.$index].isTradeDebtors =true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode =true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });                       
            }*/else if(newValue == '10070001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                        $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                        $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;
                if($scope.journalVoucher.tables[$scope.$index].companyCode == 'C0003')
                    $scope.currencyList = [{id:'SGD',text:'SGD'}];
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
                });
            }else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
                
            });
        }else if(newValue == '20010002'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
                
            });
            }
           else if(newValue == '10050001' ||newValue == '10050002' || newValue == '10050006' || newValue == '10050007' || newValue == '50020002' || newValue == '50020001'){
                
               $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                   $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                   if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                           && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                      // isSubAccountCode =false;
                      /* $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                       $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;*/
                       
                   }
                   else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList= datas;
                    }).error(function(datas) {
                });   
            } 
               });
               
           
    }
            /*else if(newValue == '10050001' ||newValue == '10050002'|| newValue == '10070004' || newValue == '50020002' || newValue == '50020001'){
                
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                    console.log("sub acct 6")
                      console.log(datas)
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList= datas;
                    }).error(function(datas) {
                });   
            }*/else if(newValue == '20050015'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                $http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }
                });
                
                
            }else if( newValue == '20040001' ||  newValue== '20020006'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                      console.log(datas)
                      $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas.commonUtilityBean;
                    }).error(function(datas) {
                });   
            }
 });     
            }else{
                $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=false;

            }
            
            if(newValue.substring(0, 4)=='1000'){
                $scope.journalVoucher.tables[$scope.$index].isAsset=true;
                $http.get('app/commonUtility/getassetList').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].assetList = datas;
                    }).error(function(datas) {
                });
            }
               $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.journalVoucher.tables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.journalVoucher.tables[$scope.$index].subAccountCode = '';
                    $scope.isOnChange =true;
                }
                if(!$scope.isEdit || $scope.isOnChange){
                   /*$scope.journalVoucher.tables[$scope.$index].voyageCode='';
                   $scope.journalVoucher.tables[$scope.$index].vesselCode='';
                   $scope.journalVoucher.tables[$scope.$index].sectorCode='';
                   $scope.journalVoucher.tables[$scope.$index].employeeCode='';
                   $scope.journalVoucher.tables[$scope.$index].portCode='';
                   $scope.journalVoucher.tables[$scope.$index].portSequence='';
                   $scope.journalVoucher.tables[$scope.$index].departmentCode='';
                   $scope.journalVoucher.tables[$scope.$index].agentCode='';
                   $scope.journalVoucher.tables[$scope.$index].countryCode='';
                   $scope.journalVoucher.tables[$scope.$index].customerCode='';
                   $scope.journalVoucher.tables[$scope.$index].supplierCode='';
                   $scope.journalVoucher.tables[$scope.$index].designationCode='';
                   $scope.journalVoucher.tables[$scope.$index].costCenter='';*/
                   /* Commented for Inter company transaction*/
                   /*$scope.journalVoucher.tables[$scope.$index].companyCode='';*/
                  /* $scope.journalVoucher.tables[$scope.$index].quantityGO='';
                   $scope.journalVoucher.tables[$scope.$index].quantityFO='';*/
                }
                
                
                    $scope.journalVoucher.tables[$scope.$index].isVoyage=false;
                    $scope.journalVoucher.tables[$scope.$index].isVessel=false;
                    $scope.journalVoucher.tables[$scope.$index].isService=false;
                    $scope.journalVoucher.tables[$scope.$index].isEmployee=false;
                    $scope.journalVoucher.tables[$scope.$index].isPort=false;
                    $scope.journalVoucher.tables[$scope.$index].isDepartment=false;
                    $scope.journalVoucher.tables[$scope.$index].isAgent=false;
                    $scope.journalVoucher.tables[$scope.$index].isLocation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCustomer=false;
                    $scope.journalVoucher.tables[$scope.$index].isSupplier=false;
                    $scope.journalVoucher.tables[$scope.$index].isDesignation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCostCenter=false;
                    /* Commented for Inter company transaction*/
                    /*$scope.journalVoucher.tables[$scope.$index].isCompany=false;*/
                    $scope.journalVoucher.tables[$scope.$index].isQuantityGO=false;
                    $scope.journalVoucher.tables[$scope.$index].isQuantityFO=false;
                    $scope.journalVoucher.tables[$scope.$index].isPortSequence=false;
                    
                    $scope.journalVoucher.tables[$scope.$index].isJvType=false;

                    // code added for mandatory
                    $scope.journalVoucher.tables[$scope.$index].isVoyageMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isVesselMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isServiceMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isEmployeeMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isPortMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isDepartmentMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isAgentMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isLocationMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isCustomerMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isSupplierMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isDesignationMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isCostCenterMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isQuantityGOMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isQuantityFOMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isPortSequenceMan=false;
                    $scope.journalVoucher.tables[$scope.$index].isJvTypeMan=false;

                    
             
                angular.forEach($scope.journalVoucher.tables[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.journalVoucher.tables[$scope.$index].isVoyage=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isVoyageMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.journalVoucher.tables[$scope.$index].isVessel=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isVesselMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.journalVoucher.tables[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isServiceMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.journalVoucher.tables[$scope.$index].isEmployee=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isEmployeeMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isEmployeeMan=true;
                        }
                    }else if(row.attributeName == "Port"){
                        $scope.journalVoucher.tables[$scope.$index].isPort=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isPortMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isPortMan=true;
                        }
                    }else if(row.attributeName == "JV Type"){
                        $scope.journalVoucher.tables[$scope.$index].isJvType=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isJvTypeMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isJvTypeMan=true;
                        }
                    }else if(row.attributeName == "Department"){
                        $scope.journalVoucher.tables[$scope.$index].isDepartment=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isDepartmentMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isDepartmentMan=true;
                        }
                    }else if(row.attributeName == "Agent"){
                        $scope.journalVoucher.tables[$scope.$index].isAgent=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isAgentMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isAgentMan=true;
                        }
                    }else if(row.attributeName == "Location"){
                        $scope.journalVoucher.tables[$scope.$index].isLocation=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isLocationMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isLocationMan=true;
                        }
                    }else if(row.attributeName == "Customer"){
                        $scope.journalVoucher.tables[$scope.$index].isCustomer=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isCustomerMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isCustomerMan=true;
                        }
                    }else if(row.attributeName == "Supplier"){
                        $scope.journalVoucher.tables[$scope.$index].isSupplier=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isSupplierMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isSupplierMan=true;
                        }
                    }else if(row.attributeName == "Designation"){
                        $scope.journalVoucher.tables[$scope.$index].isDesignation=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isDesignationMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isDesignationMan=true;
                        }
                    }else if(row.attributeName == "Cost Center"){
                        $scope.journalVoucher.tables[$scope.$index].isCostCenter=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isCostCenterMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isCostCenterMan=true;
                        }
                    }else if(row.attributeName == "Company"){
                        $scope.journalVoucher.tables[$scope.$index].isCompany=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isCompanyMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isCompanyMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.journalVoucher.tables[$scope.$index].isQuantityGO=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isQuantityGOMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isQuantityGOMan=true;
                        }
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.journalVoucher.tables[$scope.$index].isQuantityFO=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isQuantityFOMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isQuantityFOMan=true;
                        }
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.journalVoucher.tables[$scope.$index].isPortSequence=true;
                        if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                            if($scope.isOwner)
                                $scope.journalVoucher.tables[$scope.$index].isPortSequenceMan=false;
                            else
                                $scope.journalVoucher.tables[$scope.$index].isPortSequenceMan=true;
                        }
                    }
                    });
                }).error(function(datas) {
            });
            if(!$scope.draft){
                angular.forEach($scope.accountHeadList, function(value, indexs) {
                    if(newValue == value.id){
                        $scope.journalVoucher.tables[$scope.$index].currency=value.currency;
                        // get exchange rate for currency
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+value.currency+'&invoicedate='+$scope.journalVoucher.dataOfIssue).success(function(data) {
                       	 $scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
                   }).error(function(data) {
                   });
                        
                    }
                });
            }
                
            }else{
                $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
            }
    });
    
    // A different supplier invalidates the invoices picked for the previous one.
    $scope.$watch('journalVoucher.tables[trIndex].subAccountCode', function(newValue, oldValue) {
        var creditorRow = $scope.journalVoucher.tables[$scope.$index];
        if (creditorRow && creditorRow.isTradeCreditors && oldValue && newValue !== oldValue
                && creditorRow.cbCBPInvoiceDtl && creditorRow.cbCBPInvoiceDtl.length > 0) {
            creditorRow.cbCBPInvoiceDtl = [];
            creditorRow.tcDebitAmount = 0;
            creditorRow.bcDebitAmount = 0;
            creditorRow.localDebitAmount = 0;
            $scope.totalCalculation();
            logger.logError("Supplier changed - the allocated invoices were cleared, please allocate again");
        }
    });

    /**
     * Trade Creditors (20010001) invoice allocation, mirrored from Bank Payment's
     * showPaymentInvoicePopup. Lists the supplier's pending invoices; on submit the
     * picked invoices' totals patch into this row's Debit TC/BC.
     */
    $scope.showJournalCreditorPopup = function(selectedIndex, rowData){
        if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
            logger.logError("please select Sub account code");
        } else if (rowData.companyCode == "" || rowData.companyCode == undefined) {
            logger.logError("please select Company code");
        } else {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/cashBankPaymentInvoiceDialog',
                controller : $controller('journalVoucherCreditorInvoiceDtlAddCtrl', {
                    $scope : $scope,
                    rowData : rowData,
                    selectedRowId : selectedIndex
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false
            });
        }
    };

    $scope.$watch('journalVoucher.tables[trIndex].subAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) { 
            if($scope.journalVoucher.tables[$scope.$index].accountCode == '20010001' || $scope.journalVoucher.tables[$scope.$index].accountCode == '10090017'|| $scope.journalVoucher.tables[$scope.$index].accountCode=='20050015' ||
                    $scope.journalVoucher.tables[$scope.$index].accountCode=='10120001' || $scope.journalVoucher.tables[$scope.$index].accountCode == '10070004'||  
                    $scope.journalVoucher.tables[$scope.$index].accountCode=='10070002' || $scope.journalVoucher.tables[$scope.$index].accountCode == '10040007'||
                    $scope.journalVoucher.tables[$scope.$index].accountCode=='20010002' || $scope.journalVoucher.tables[$scope.$index].accountCode == '10040004'||
                    $scope.journalVoucher.tables[$scope.$index].accountCode=='10040004' || $scope.journalVoucher.tables[$scope.$index].accountCode == '20010004'){
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                    if(data.success){
                        if(!$scope.draft)
                            $scope.journalVoucher.tables[$scope.$index].currency=data.currencyCode;
                        if(data.isAgent =='Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001')
                            $scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked=false;
                        else
                        	if($scope.journalVoucher.draftMode!='D'){
                            $scope.journalVoucher.tables[$scope.$index].currency=data.currencyCode;
                        	}
                            $scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked=false;
                    }else{
                        $scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked=false;
                    }
                }).error(function(data) {
                });
            }else{
                $scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked=false;
            }
        }else{
            
        }
    });
    
  //Voyage based PORT display //
    $scope.$watch('journalVoucher.tables[trIndex].voyageCode', function(newValue, oldValue) {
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
    
        $scope.$watch('journalVoucher.tables[trIndex].bcDebitAmount', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!='' ){
    		   var row = $scope.journalVoucher.tables[$scope.$index];
    		   row.localDebitAmount = $scope.jvLocalAmtAed(row.tcDebitAmount, newValue, row.currency);
    		   $scope.totalCalculation();
        }
    })


        $scope.$watch('journalVoucher.tables[trIndex].bcCreditAmount', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!='' ){
    		   var row = $scope.journalVoucher.tables[$scope.$index];
    		   row.localCreditAmount = $scope.jvLocalAmtAed(row.tcCreditAmount, newValue, row.currency);
    		   $scope.totalCalculation();
        }
    })
    //Voyage based PORT display //
    
    $scope.$watch('journalVoucher.tables[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger
            // if(!$scope.isEdit && !$scope.draft)
            // get exchange rate for currency
            /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {*/
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data) {
                //$scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
                debugger
                if(data.success){
                    $scope.journalVoucher.tables[$scope.$index].fromCurrency=data.fromCurrency;
                    $scope.journalVoucher.tables[$scope.$index].toCurrency=data.toCurrency;
                    /*if($scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked == true && $scope.journalVoucher.tables[$scope.$index].exchangeRate !="" && $scope.draft){
                        $scope.journalVoucher.tables[$scope.$index].exchangeRate = $scope.journalVoucher.tables[$scope.$index].exchangeRate ;
                    }else{*/
                    // The Trade Debtors invoice popup (showJournalInvoicePopup) sets
                    // row.currency straight from the selected invoices, which trips
                    // this same watch. Skip the reset below for that one cycle so it
                    // doesn't zero out the BC/TC Debit the popup just patched in.
                    var skipResetForInvoicePopup = $scope.journalVoucher.tables[$scope.$index].skipCurrencyResetOnce;
                    if(skipResetForInvoicePopup){
                        $scope.journalVoucher.tables[$scope.$index].skipCurrencyResetOnce = false;
                    } else {
                    if($scope.journalVoucher.draftMode!='D'){
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.journalVoucher.dataOfIssue).success(function(data) {
                   	 $scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
               }).error(function(data) {
               });
                    }
                    if($scope.journalVoucher.draftMode!='D'){

                    	 $scope.journalVoucher.tables[$scope.$index].exchangeRate=data.exchangeRate;
                    $scope.journalVoucher.tables[$scope.$index].tcDebitAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].bcDebitAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].tcCreditAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].bcCreditAmount=0.0;
                    }
                    }
                  //  $scope.calculationExchangeRateForDebit(data.exchangeRate,[$scope.$index],$scope.journalVoucher.tables[$scope.$index]);
                   /* console.log("Exg Log :: ");
                    console.log($scope.journalVoucher.autoFlag);
                    if($scope.journalVoucher.autoFlag != 'Y'){
                        
                        var dtlAmount  = (($scope.journalVoucher.tables[$scope.$index].bcDebitAmount) /  ($scope.journalVoucher.tables[$scope.$index].exchangeRate));
                        //console.log("BC Amout" +BcAmount );
                        $scope.journalVoucher.tables[$scope.$index].bcDebitAmount  = parseFloat(dtlAmount ).toFixed(2);
                        
                        var dtlAmount  = (($scope.journalVoucher.tables[$scope.$index].bcCreditAmount) /  ($scope.journalVoucher.tables[$scope.$index].exchangeRate));
                        //console.log("BC Amout" +BcAmount );
                        $scope.journalVoucher.tables[$scope.$index].bcCreditAmount  = parseFloat(dtlAmount ).toFixed(2);
                        
                    }*/
                    
                    $scope.totalCalculation();
                    
                }else{
                    $scope.journalVoucher.tables[$scope.$index].exchangeRate='';
                    $scope.journalVoucher.tables[$scope.$index].fromCurrency='';
                    $scope.journalVoucher.tables[$scope.$index].toCurrency='';
                }
            }).error(function(data) {
            });            
        }
    });

    /**
     * Trade Debtors (10080001) invoice drill-down, mirrored from CBR's
     * showReceiptInvoicePopup. Opens the same pending-invoice list for the
     * selected payer (row.subAccountCode); on submit the selected invoices'
     * totals patch into this row's bcDebitAmount/tcDebitAmount.
     */
    $scope.showJournalInvoicePopup = function(selectedIndex, rowData){
        if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
            logger.logError("please select Sub account code");
        } else if (rowData.companyCode == "" || rowData.companyCode == undefined) {
            logger.logError("please select Company code");
        } else {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/cashbankreceipt/cashBankReceiptInvoiceDialog',
                controller : $controller('journalVoucherInvoiceDtlAddCtrl', {
                    $scope : $scope,
                    rowData : rowData,
                    selectedRowId : selectedIndex,
                    voucherdt : $scope.journalVoucher.dataOfIssue
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false
            });
        }
    };
});

app.controller('journalVoucherInvoiceDtlAddCtrl', function($scope, $http, $filter, logger, ngDialog, rowData,
        selectedRowId, voucherdt){
    $scope.totalBCAmount = 0.0;
    $scope.totalTCAmount = 0.0;
    $scope.itemsByPage = 100;
    if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
        logger.logError("please select Sub account code");
    } else {
        $scope.rowCollection = [];
        $http.get('app/cashbankreceipt/getIAReceiptListWithCompany?customerCode=' + rowData.subAccountCode + '&companyCode=' + rowData.companyCode + '&voucherdt=' + voucherdt).success(function(datas) {
            $scope.receiptList = datas.lReceiptList;
            $scope.pendingInvoices = datas.lPendingInvoice;
            $scope.rowCollection = datas.lPendingInvoice;
            if ($scope.rowCollection.length < 0) {
                logger.logError("No pending invoice for this customer");
            }
        }).error(function(datas) {
        });
    }

    $scope.checkamt = function(amount1, amount2) {
        if (amount1 < 0 && amount2 < 0) {
            if (amount1 > amount2)
                logger.logError("Paid Amount should be lesser than Balance Amount");
        } else {
            if (amount2 > amount1)
                logger.logError("Paid Amount should be lesser than Balance Amount");
        }
    };

    $scope.cancelng = function() {
        ngDialog.close();
    };

    $scope.calculateBCAmountForIA = function(rowData) {
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    };

    $scope.calculateTCAmountForIA = function(rowData) {
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    };

    $scope.calculateTotalAmountForIA = function() {
        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        $scope.currencyCode = '';
        $scope.exchangerate;
        var iCounter = 0;
        angular.forEach($scope.rowCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                if (iCounter == 0) {
                    iCounter++;
                    $scope.currencyCode = row.currencyCode;
                    $scope.exchangerate = row.exchangeRate;
                    $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                    $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                } else {
                    if ($scope.currencyCode == row.currencyCode) {
                        $scope.currencyCode = row.currencyCode;
                        $scope.exchangerate = row.exchangeRate;
                        $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                        $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                    } else {
                        row.select = false;
                        logger.logError("System doesn't allow Multicurrency option");
                    }
                }
            }
        });
    };

    $scope.saveInvoiceDtl = function(displayedCollection) {
        var isFlag = true;
        angular.forEach($scope.rowCollection, function(row, index) {
            if (isFlag) {
                var check = row.select;
                if (check == true) {
                    if (row.paidBCAmount > row.balanceAmount) {
                        logger.logError("Paid Amount should be lesser than Balance Amount at Invoice No: " + row.invoiceNo);
                    } else if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                        isFlag = false;
                        logger.logError("Amount should be greater than 0 for selected row ");
                    } else {
                        isFlag = true;
                    }
                }
            }
        });

        if (isFlag && parseFloat($scope.totalBCAmount) > 0) {
            // Collect selected invoices for persistence via jv_allocation_inv_dtl
            rowData.cbCBRInvoiceDtl = [];
            angular.forEach($scope.rowCollection, function(row) {
                if (row.select) {
                    rowData.cbCBRInvoiceDtl.push(row);
                }
            });
            // Setting rowData.currency below trips the row's own
            // 'journalVoucher.tables[trIndex].currency' $watch, which (after an
            // async exchange-rate lookup) zeroes out tcDebitAmount/bcDebitAmount/
            // tcCreditAmount/bcCreditAmount. Flag this assignment so that watch
            // skips its reset for this one cycle instead of wiping out the
            // patch below.
            rowData.skipCurrencyResetOnce = true;
            rowData.bcCreditAmount = $scope.totalBCAmount.toFixed(2);
            rowData.tcCreditAmount = $scope.totalTCAmount.toFixed(2);
            rowData.currency = $scope.currencyCode;
            rowData.exchangeRate = $scope.exchangerate;
            rowData.localCreditAmount = $scope.jvLocalAmtAed(rowData.tcCreditAmount, rowData.bcCreditAmount, rowData.currency);
            rowData.isTCCreditDisable = true;
            rowData.isBCCreditDisable = true;
            $scope.totalCalculation();
            ngDialog.close();
        }
    };
});

/**
 * Trade Creditors (20010001) invoice-allocation popup for the Journal Voucher. Uses Bank
 * Payment's dialog template (cashBankPaymentInvoiceDialog) and its pending-invoice source,
 * so both screens list the same invoices with the same Pay TC/BC columns.
 *
 * On submit: Debit TC/BC of the row are patched with the totals and the picked invoices are
 * kept on the row as cbCBPInvoiceDtl, which the server stores in jv_creditor_inv_dtl(_temp).
 */
app.controller('journalVoucherCreditorInvoiceDtlAddCtrl', function($scope, $http, $filter, logger, ngDialog, rowData,
        selectedRowId, $stateParams){
    $scope.totalBCAmount = 0.0;
    $scope.totalTCAmount = 0.0;
    $scope.rowCollection = [];

    $http.post('app/cashbankPayment/showPendingPaymentInformationList', {
        piFromDate : '',
        piToDate : '',
        supplierCode : rowData.subAccountCode,
        companyCode : rowData.companyCode,
        // Approved JVs are deducted by the server. An invoice held only by a live JV DRAFT stays in the list with
        // heldByDraft = that draft's number: it is shown as "Allocated to DJV..." and cannot be ticked, so the
        // same invoice is never allocated on two drafts. The draft being edited is named here so its OWN
        // invoices are not treated as held by someone else. (The server re-checks on save.)
        jvPopup : true,
        excludeJvNo : ($stateParams && $stateParams.jvNumber1) ? $stateParams.jvNumber1 : ''
    }).success(function(data) {
        if (data.success == true) {
            $scope.rowCollection = data.lPaymentInformationList || [];
            angular.forEach($scope.rowCollection, function(item) {
                item.originalTcAmount = parseFloat(item.tcAmount) || 0;
                item.originalBcAmount = parseFloat(item.bcAmount) || 0;
                if (item.heldByDraft) {
                    item.select = false;
                }
            });
            if ($scope.rowCollection.length == 0) {
                logger.logError("No pending invoice for this supplier");
            }
            // Re-open: tick what was picked before, with the amounts that were entered.
            if (rowData.cbCBPInvoiceDtl && rowData.cbCBPInvoiceDtl.length > 0) {
                angular.forEach(rowData.cbCBPInvoiceDtl, function(picked) {
                    var found = $filter('filter')($scope.rowCollection, { invoiceNo : picked.invoiceNo }, true)[0];
                    if (found && !found.heldByDraft) {
                        found.select = true;
                        found.tcAmount = picked.paidTCAmount;
                        found.bcAmount = picked.paidBCAmount;
                    }
                });
                $scope.calculateTotalAmountForIA();
            }
        } else {
            logger.logError("Unable to fetch the data.Please try again later");
        }
    }).error(function(data) {
        logger.logError("Unable to fetch the data.Please try again later");
    });

    // Pay TC -> Pay BC (BC = TC / rate), capped at what the invoice still owes.
    $scope.calculateBCAmountForIA = function(row) {
        var tc = parseFloat(row.tcAmount) || 0;
        var rate = parseFloat(row.exchangeRate) || 1;
        var maxTc = parseFloat(row.originalTcAmount) || 0;
        if (tc > maxTc) {
            logger.logError("TC Amount cannot exceed Remaining TC (" + maxTc.toFixed(2) + ")");
            row.tcAmount = maxTc;
            tc = maxTc;
        }
        if (tc < 0) {
            row.tcAmount = 0;
            row.bcAmount = 0;
            row.localAmountAed = 0;
            return;
        }
        row.bcAmount = Math.round((tc / rate) * 100) / 100;
        row.localAmountAed = Math.round(row.bcAmount * 3.6725 * 100) / 100;
        $scope.calculateTotalAmountForIA();
    };

    // Pay BC -> Pay TC (TC = BC x rate), capped at what the invoice still owes.
    $scope.calculateTCAmountForIA = function(row) {
        var bc = parseFloat(row.bcAmount) || 0;
        var rate = parseFloat(row.exchangeRate) || 1;
        var maxBc = parseFloat(row.originalBcAmount) || 0;
        if (bc > maxBc) {
            logger.logError("BC Amount cannot exceed Remaining BC (" + maxBc.toFixed(2) + ")");
            row.bcAmount = maxBc;
            bc = maxBc;
        }
        if (bc < 0) {
            row.tcAmount = 0;
            row.localAmountAed = 0;
            return;
        }
        row.tcAmount = Math.round((bc * rate) * 100) / 100;
        row.localAmountAed = Math.round(bc * 3.6725 * 100) / 100;
        $scope.calculateTotalAmountForIA();
    };

    $scope.cancelng = function() {
        ngDialog.close();
    };

    $scope.calculateTotalAmountForIA = function() {
        var totalBC = 0.0;
        var totalTC = 0.0;
        var currencyCode = '';
        var iCounter = 0;
        var exgRateSum = 0;
        angular.forEach($scope.rowCollection, function(row) {
            if (row.select == true) {
                if (iCounter == 0) {
                    currencyCode = row.currency;
                } else if (currencyCode != row.currency) {
                    row.select = false;
                    logger.logError("System doesn't allow Multicurrency option");
                    return;
                }
                iCounter++;
                exgRateSum += parseFloat(row.exchangeRate);
                totalBC += parseFloat(row.bcAmount) || 0;
                totalTC += parseFloat(row.tcAmount) || 0;
            }
        });
        $scope.currencyCode = currencyCode;
        $scope.exchangerate = '';
        if (iCounter > 0) {
            // AED is pegged - always 3.6725, not an average of the picked invoices' rates.
            $scope.exchangerate = String(currencyCode).toUpperCase().indexOf('AED') >= 0 ?
                3.6725 : (exgRateSum / iCounter).toFixed(4);
        }
        $scope.totalBCAmount = totalBC.toFixed(2);
        $scope.totalTCAmount = totalTC.toFixed(2);
    };

    $scope.saveInvoiceDtl = function() {
        var picked = [];
        var isFlag = true;
        angular.forEach($scope.rowCollection, function(row) {
            if (isFlag && row.select == true) {
                if (row.heldByDraft) {
                    isFlag = false;
                    logger.logError("Invoice " + row.invoiceNo + " is already allocated to draft " + row.heldByDraft);
                } else if (!(parseFloat(row.bcAmount) > 0)) {
                    isFlag = false;
                    logger.logError("Amount should be greater than 0 for selected row ");
                } else {
                    picked.push(row);
                }
            }
        });
        if (!isFlag || picked.length == 0) {
            return;
        }

        // One JV may allocate a given invoice only once (unique jvno + invoice in the table).
        var usedElsewhere = {};
        angular.forEach($scope.journalVoucher.tables, function(otherRow) {
            if (otherRow !== rowData && otherRow.cbCBPInvoiceDtl) {
                angular.forEach(otherRow.cbCBPInvoiceDtl, function(inv) {
                    usedElsewhere[inv.invoiceNo] = true;
                });
            }
        });
        var duplicate = '';
        angular.forEach(picked, function(row) {
            if (!duplicate && usedElsewhere[row.invoiceNo]) {
                duplicate = row.invoiceNo;
            }
        });
        if (duplicate) {
            logger.logError("Invoice " + duplicate + " is already allocated on another row of this voucher");
            return;
        }

        $scope.calculateTotalAmountForIA();
        rowData.cbCBPInvoiceDtl = [];
        angular.forEach(picked, function(row) {
            rowData.cbCBPInvoiceDtl.push({
                invoiceNo : row.invoiceNo,
                invoiceAmount : row.originalBcAmount,
                paidTCAmount : parseFloat(row.tcAmount) || 0,
                paidBCAmount : parseFloat(row.bcAmount) || 0
            });
        });

        // Setting rowData.currency trips the row's own currency $watch, which (after an
        // async exchange-rate lookup) zeroes the amounts. Flag it so that watch skips its
        // reset for this one cycle instead of wiping the patch below (same as Debtors).
        // Only when the currency actually changes - otherwise the watch never fires and the
        // flag would linger and swallow a later, genuine currency change.
        rowData.skipCurrencyResetOnce = (rowData.currency !== $scope.currencyCode);
        rowData.tcDebitAmount = $scope.totalTCAmount;
        rowData.bcDebitAmount = $scope.totalBCAmount;
        rowData.currency = $scope.currencyCode;
        rowData.exchangeRate = $scope.exchangerate;
        rowData.localDebitAmount = $scope.jvLocalAmtAed(rowData.tcDebitAmount, rowData.bcDebitAmount, rowData.currency);
        rowData.isTCDisable = true;
        rowData.isBCDisable = true;
        $scope.totalCalculation();
        ngDialog.close();
    };
});

app.controller('tableViewCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('journalVoucher.tables[trIndex].accountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                
        	 if(newValue == '10080001' || newValue == '20020002'  ||  newValue== '10090004'  ){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                     debugger;
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });
                 
             }
                 });
             }
             
             else if(newValue =='20020006'){ 
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode = false;
                         
                     }else{
                         $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                         $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                    
                         $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas; 
                    
                 });
             }
                     
                 });
             }
             
             
             else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001'   || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }
                 });
             }
             
      
             /*else if(newValue=='10070002' || newValue=='10120001'){
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }  */ 
            /* else if(newValue=='10070004'){
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=false;


                 $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }   */
             /*else if(newValue == '20010001' || newValue == '10090017')
             {
                 $scope.journalVoucher.tables[$scope.$index].isTradeDebtors =true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode =true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });                       
             }*/else if(newValue == '10070001'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                         $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                         $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;
                 if($scope.journalVoucher.tables[$scope.$index].companyCode == 'C0003')
                     $scope.currencyList = [{id:'SGD',text:'SGD'}];
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.journalVoucher.tables[$scope.$index].companyCode).success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }
                 });
             }else if(newValue == '20010004'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }
                 
             });
         }else if(newValue == '20010002'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getAgentList').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }
                 
             });
             }
            else if(newValue == '10050001' ||newValue == '10050002' || newValue == '10050006' || newValue == '10050007' || newValue == '50020002' || newValue == '50020001'){
                 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                       // isSubAccountCode =false;
                       /* $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                        $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;*/
                        
                    }
                    else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getVessel').success(function(datas) {
                    
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList= datas;
                     }).error(function(datas) {
                 });   
             } 
                });
                
            
     }
             /*else if(newValue == '10050001' ||newValue == '10050002'|| newValue == '10070004' || newValue == '50020002' || newValue == '50020001'){
                 
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getVessel').success(function(datas) {
                     console.log("sub acct 6")
                       console.log(datas)
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList= datas;
                     }).error(function(datas) {
                 });   
             }*/else if(newValue == '20050015'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                 $http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
                     $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                     }).error(function(datas) {
                 });   
             }
                 });
                 
                 
             }else if( newValue == '20040001' ||  newValue== '20020006'){
                 $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                     $scope.journalVoucher.tables[$scope.$index].accounttype=response.accountType;
                     //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                     if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                             && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                         isSubAccountCode =false;
                         
                     }
                     else{
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                 $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
                       console.log(datas)
                       $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas.commonUtilityBean;
                     }).error(function(datas) {
                 });   
             }
  });     
             }else{
                 $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
                 $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=false;

             }   
           
    /*        if($scope.journalVoucher.draftMode=='D'){
            $scope.$watch('journalVoucher.tables[trIndex].voyageCode', function(newValue, oldValue) {
                if (newValue != '' && newValue != undefined) {
     
      $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.journalVoucher.tables[$scope.$index].accountCode).success(function(datas) {
                            if(datas.success==true){
                             logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
              			   $scope.journalVoucher.tables[$scope.$index].voyageCode='';
                            }
                            
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                             }).error(function(datas) {
                         });
    					 
    					  }
            });
            }*/
            
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.journalVoucher.tables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewJv || $scope.isOnChange){
                 /*  $scope.journalVoucher.tables[$scope.$index].voyageCode='';
                   $scope.journalVoucher.tables[$scope.$index].vesselCode='';
                   $scope.journalVoucher.tables[$scope.$index].sectorCode='';
                   $scope.journalVoucher.tables[$scope.$index].employeeCode='';
                   $scope.journalVoucher.tables[$scope.$index].portCode='';
                   $scope.journalVoucher.tables[$scope.$index].portSequence='';
                   $scope.journalVoucher.tables[$scope.$index].departmentCode='';
                   $scope.journalVoucher.tables[$scope.$index].agentCode='';
                   $scope.journalVoucher.tables[$scope.$index].countryCode='';
                   $scope.journalVoucher.tables[$scope.$index].customerCode='';
                   $scope.journalVoucher.tables[$scope.$index].supplierCode='';
                   $scope.journalVoucher.tables[$scope.$index].designationCode='';
                   $scope.journalVoucher.tables[$scope.$index].costCenter='';*/
                   /* Commented for Inter company transaction*/
                   /*$scope.journalVoucher.tables[$scope.$index].companyCode='';*/
                  /* $scope.journalVoucher.tables[$scope.$index].quantityGO='';
                   $scope.journalVoucher.tables[$scope.$index].quantityFO='';*/
                }
                
                    $scope.journalVoucher.tables[$scope.$index].isVoyage=false;
                    $scope.journalVoucher.tables[$scope.$index].isjvType=false;
                    $scope.journalVoucher.tables[$scope.$index].isVessel=false;
                    $scope.journalVoucher.tables[$scope.$index].isService=false;
                    $scope.journalVoucher.tables[$scope.$index].isEmployee=false;
                    $scope.journalVoucher.tables[$scope.$index].isPort=false;
                    $scope.journalVoucher.tables[$scope.$index].isDepartment=false;
                    $scope.journalVoucher.tables[$scope.$index].isAgent=false;
                    $scope.journalVoucher.tables[$scope.$index].isLocation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCustomer=false;
                    $scope.journalVoucher.tables[$scope.$index].isSupplier=false;
                    $scope.journalVoucher.tables[$scope.$index].isDesignation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCostCenter=false;
                    /* Commented for Inter company transaction*/
                    /*$scope.journalVoucher.tables[$scope.$index].isCompany=false;*/
                    $scope.journalVoucher.tables[$scope.$index].isQuantityGO=false;
                    $scope.journalVoucher.tables[$scope.$index].isQuantityFO=false;
                    $scope.journalVoucher.tables[$scope.$index].isPortSequence=false;
             
                    angular.forEach($scope.journalVoucher.tables[$scope.$index].attributeList, function(row, rowindex) {
                        if(row.attributeName == "Voyage"){
                            $scope.journalVoucher.tables[$scope.$index].isVoyage=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isVoyageMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isVoyageMan=true;
                            }
                        }else if(row.attributeName == "Vessel"){
                            $scope.journalVoucher.tables[$scope.$index].isVessel=true;
                            
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isVesselMan=false;
                               else
                                    $scope.journalVoucher.tables[$scope.$index].isVesselMan=true;
                            }
                        }else if(row.attributeName == "Service"){
                            $scope.journalVoucher.tables[$scope.$index].isService=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode !='C0002'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isServiceMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isServiceMan=true;
                            }
                        }else if(row.attributeName == "Employee"){
                            $scope.journalVoucher.tables[$scope.$index].isEmployee=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isEmployeeMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isEmployeeMan=true;
                            }
                        }else if(row.attributeName == "Port"){
                            $scope.journalVoucher.tables[$scope.$index].isPort=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isPortMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isPortMan=true;
                            }
                        }else if(row.attributeName == "JV Type"){
                            $scope.journalVoucher.tables[$scope.$index].isJvType=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isJvTypeMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isJvTypeMan=true;
                            }
                        }else if(row.attributeName == "Department"){
                            $scope.journalVoucher.tables[$scope.$index].isDepartment=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isDepartmentMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isDepartmentMan=true;
                            }
                        }else if(row.attributeName == "Agent"){
                            $scope.journalVoucher.tables[$scope.$index].isAgent=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isAgentMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isAgentMan=true;
                            }
                        }else if(row.attributeName == "Location"){
                            $scope.journalVoucher.tables[$scope.$index].isLocation=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isLocationMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isLocationMan=true;
                            }
                        }else if(row.attributeName == "Customer"){
                            $scope.journalVoucher.tables[$scope.$index].isCustomer=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isCustomerMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isCustomerMan=true;
                            }
                        }else if(row.attributeName == "Supplier"){
                            $scope.journalVoucher.tables[$scope.$index].isSupplier=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isSupplierMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isSupplierMan=true;
                            }
                        }else if(row.attributeName == "Designation"){
                            $scope.journalVoucher.tables[$scope.$index].isDesignation=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isDesignationMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isDesignationMan=true;
                            }
                        }else if(row.attributeName == "Cost Center"){
                            $scope.journalVoucher.tables[$scope.$index].isCostCenter=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isCostCenterMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isCostCenterMan=true;
                            }
                        }else if(row.attributeName == "Company"){
                            $scope.journalVoucher.tables[$scope.$index].isCompany=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isCompanyMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isCompanyMan=true;
                            }
                        }else if(row.attributeName == "Quantity (MT) GO"){
                            $scope.journalVoucher.tables[$scope.$index].isQuantityGO=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isQuantityGOMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isQuantityGOMan=true;
                            }
                        }else if(row.attributeName == "Quantity (MT) FO"){
                            $scope.journalVoucher.tables[$scope.$index].isQuantityFO=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isQuantityFOMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isQuantityFOMan=true;
                            }
                        }else if(row.attributeName == "Port with Sequence"){
                            $scope.journalVoucher.tables[$scope.$index].isPortSequence=true;
                            if(row.isMandatory == 'Y' && $scope.journalVoucher.tables[$scope.$index].companyCode =='C0001'){
                                if($scope.isOwner)
                                    $scope.journalVoucher.tables[$scope.$index].isPortSequenceMan=false;
                                else
                                    $scope.journalVoucher.tables[$scope.$index].isPortSequenceMan=true;
                            }
                        }
                        });
                }).error(function(datas) {
            });
            debugger;
            if(!$scope.draft){
                angular.forEach($scope.accountHeadList, function(value, indexs) {
                    if(newValue == value.id){
                        $scope.journalVoucher.tables[$scope.$index].currency=value.currency;
                        // get exchange rate for currency
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+value.currency+'&invoicedate='+$scope.journalVoucher.dataOfIssue).success(function(data) {
                       	 $scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
                   }).error(function(data) {
                   });
                        
                    }
                });
            }
                
            }else{
                $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
            }
    });
    
    $scope.$watch('journalVoucher.tables[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger
            // if(!$scope.isEdit && !$scope.draft)
            // get exchange rate for currency
            /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {*/
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data) {
                //$scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
                debugger
                if(data.success){
                    $scope.journalVoucher.tables[$scope.$index].fromCurrency=data.fromCurrency;
                    $scope.journalVoucher.tables[$scope.$index].toCurrency=data.toCurrency;
                    /*if($scope.journalVoucher.tables[$scope.$index].isCurrencyBlocked == true && $scope.journalVoucher.tables[$scope.$index].exchangeRate !="" && $scope.draft){
                        $scope.journalVoucher.tables[$scope.$index].exchangeRate = $scope.journalVoucher.tables[$scope.$index].exchangeRate ;
                    }else{*/
                    if($scope.journalVoucher.draftMode!='D' && $scope.journalVoucher.tables[$scope.$index].exchangeRate==''){
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.journalVoucher.dataOfIssue).success(function(data) {
                   	 
                    	$scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
               }).error(function(data) {
               });
                    }else{
                    	$scope.journalVoucher.tables[$scope.$index].exchangeRate=$scope.journalVoucher.tables[$scope.$index].exchangeRate;
                    }
                   /* if($scope.journalVoucher.draftMode!='D'){
                    	 
                    	 $scope.journalVoucher.tables[$scope.$index].exchangeRate=data.exchangeRate;
                    $scope.journalVoucher.tables[$scope.$index].tcDebitAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].bcDebitAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].tcCreditAmount=0.0;
                    $scope.journalVoucher.tables[$scope.$index].bcCreditAmount=0.0;
                    }*/
                   // }
                  //  $scope.calculationExchangeRateForDebit(data.exchangeRate,[$scope.$index],$scope.journalVoucher.tables[$scope.$index]);
                   /* console.log("Exg Log :: ");
                    console.log($scope.journalVoucher.autoFlag);
                    if($scope.journalVoucher.autoFlag != 'Y'){
                        
                        var dtlAmount  = (($scope.journalVoucher.tables[$scope.$index].bcDebitAmount) /  ($scope.journalVoucher.tables[$scope.$index].exchangeRate));
                        //console.log("BC Amout" +BcAmount );
                        $scope.journalVoucher.tables[$scope.$index].bcDebitAmount  = parseFloat(dtlAmount ).toFixed(2);
                        
                        var dtlAmount  = (($scope.journalVoucher.tables[$scope.$index].bcCreditAmount) /  ($scope.journalVoucher.tables[$scope.$index].exchangeRate));
                        //console.log("BC Amout" +BcAmount );
                        $scope.journalVoucher.tables[$scope.$index].bcCreditAmount  = parseFloat(dtlAmount ).toFixed(2);
                        
                    }*/
                    
                    $scope.totalCalculation();
                    
                }else{
                    $scope.journalVoucher.tables[$scope.$index].exchangeRate='';
                    $scope.journalVoucher.tables[$scope.$index].fromCurrency='';
                    $scope.journalVoucher.tables[$scope.$index].toCurrency='';
                }
            }).error(function(data) {
            });            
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

            // Convert formatted value back to number when updating model
            ngModelCtrl.$parsers.push(function(value) {
                return value ? parseFloat(value.replace(/,/g, '')) : null; // Convert back to clean number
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

