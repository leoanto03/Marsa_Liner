app.filter('checkfunction', function () {
    return function (data, key) {
       
        var sum = parseFloat(data/3.6725).toFixed(2);
        
        return sum;
    };
});
app.filter('sumByKey', function () {
    return function (data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += isNaN(parseFloat(data[i][key]))?0:parseFloat(data[i][key]);
        }

        return parseFloat(sum).toFixed(2);
    };
});
app.filter('sumByMap', function () {
    return function (data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
         console.log(data);
         
         angular.forEach(data, function (value, key1) {
             
             sum += isNaN(parseFloat(data[key1][key]))?0:parseFloat(data[key1][key]);
             
             
           /*  if(key=='ACCURALTHC')
                   sum += isNaN(parseFloat(value.ACCURALTHC))?0:parseFloat(value.ACCURALTHC);
             
             else if(key=='THCCOSTAED')
                 sum += isNaN(parseFloat(value.ACCURALTHC))?0:parseFloat(value.ACCURALTHC);
             
             else if(key=='THCCOSTAED')
                 sum += isNaN(parseFloat(value.THCCOSTAED))?0:parseFloat(value.THCCOSTAED);
          */
              
         })

        return parseFloat(sum).toFixed(2);
    };
});


app.controller('transaccountpostingCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) 
        {
    
    
    
    $scope.translo = {
           
            fromdate : '',            
            todate : '',
            vessel:'',          
            voyage:'',
            exvessel:'',
            exvoyage:''
        }
    
    $scope.reset=function(){
        $scope.translo = {
                
                fromdate : '',            
                todate : '',
                vessel:'',          
                voyage:'',
                exvessel:'',
                exvoyage:''
            }
        
    }
    
    $http.post('app/transRevRpt/accountreportDesign').success(function(data) {
        $scope.messageHeaderList  = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#fromdateDate").on("dp.change", function(e) {
        $scope.translo.fromdate = $("#fromdate").val();
    });

    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#todateDate").on("dp.change", function(e) {
        $scope.translo.todate = $("#todate").val();
    });
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    $scope.submit = function() {

        $http.post('app/transRevRpt/accountPosting', $scope.translo).success(function(data) {      
            $scope.rowCollection = data.ltransAccountPostingBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    

    $scope.unallocate = function(translo) {
        $state.go('app.operations.opreport.transaccountposting.allocate', ({
            'fromdate' : $scope.translo.fromdate,
            'todate' : $scope.translo.todate,
            'vessel' : $scope.translo.vessel,
            'voyage' : $scope.translo.voyage,
            
        }));    
    
    }
    
    

    $scope.voyageList = [];
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        $scope.translo.voyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.voyageList = [];
            $scope.translo.voyage = '';
        }
    });
    
    $scope.exvoyageList = [];
    $scope.$watch('translo.exvessel', function(newValue, oldValue) {
        $scope.translo.exvoyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyage', newValue).success(function(data) {
                $scope.exvoyageList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.exvoyageList = [];
            $scope.translo.exvoyage = '';
        }
    });

 $scope.exportData = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
$scope.filename="TransAccountPostingReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.translo.filname="TransAccountPostingReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
       
        $scope.obj={
                
                bean:$scope.translo,
                ltransAccountPostingBean:$scope.rowCollection,
                headerList:$scope.messageHeaderList
                
        }
        
        $http.post('app/transRevRpt/postingexportExcel', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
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
});




app.controller('AccountCostingCtrl', function($timeout,$scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
    $scope.showExcel = true;
    $scope.excelBean = [];
    var stateParams = $stateParams;
    var methodname = $stateParams.method;
    $scope.translo = {
            fromdate : '',            
            todate : '',
            vessel:'',          
            voyage:'',
            exvessel:'',
            exvoyage:''
    }
    $scope.translo = $stateParams;

    console.log("*************************")
    console.log($scope.translo)
    
    
    //Navigating to View Form
    $scope.view = function(surchargeCode){
        $state.go('app.operations.opreport.transaccountposting.allocate-view',{surchargeCode:surchargeCode})
    };
    
    

          
//list that is displayed  with viyahe as hyperlink
    debugger;
    if($scope.translo.voyage ==  "" || $scope.translo.voyage == null)
        {
      $http.post('app/transRevRpt/unallocatewithoutVoyage', $scope.translo).success(function(data) {

          console.log("data unallocaed")
          console.log(data)
          $scope.rowCollection = data.lallocateVoyage;
          $scope.excelBean = data.lallocateVoyage;
          $scope.IsumOfCredit=data.esumOfCredit;
          $scope.IsumOfDebit=data.esumOfDebit;
          $scope.IsumOfTotal=data.esumOfTotal;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
 }
else
    {
   //with voyage
    $scope.showExcel = false;
    $http.post('app/transRevRpt/unallocatevoyagespecific', $scope.translo).success(function(data) {

        console.log("data unallocaed voyage specific")
        console.log(data)
        $scope.rowCollection = data.lvoyagespecific;
        $scope.IsumOfCredit=data.esumOfCredit;
        $scope.IsumOfDebit=data.esumOfDebit;
        $scope.IsumOfTotal=data.esumOfTotal;
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
    }
    
    $scope.excel=function(){
        console.log("rowCollection");
        console.log($scope.excelBean);
              var objWholeData = {
              'lallocateVoyage'  : $scope.excelBean,
                      
                                };  
             console.log("excel")
             console.log(objWholeData)
                            $http.post("app/transRevRpt/generateExcel",objWholeData).success(function(response) {
                                 
                      
                                  
                                      $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/UnallocatedVoyages.xlsx" download="UnallocatedVoyages.xlsx"></a>');
                                      $("#tbExcelExport").bind('click', function() {
                                      });
                                      $('#tbExcelExport').simulateClick('click');
                      
                               }).error(function(result) {
                                   logger.logError("Error Please Try Again");
                               });
                                             $.fn.simulateClick = function() {   return this.each(function() {
                                           if ('createEvent' in document) {
                                               var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                               evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                                this.dispatchEvent(evt);
                                            } else {
                                               this.click(); // IE
                                           }
                                       });
                                   }
          }
      
});




app.controller('AccountJvandVoyageCtrl', function($timeout,$scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {
   console.log("new viewwwwwwwwwwwwwwwwwwww")
    var stateParams = $stateParams;
    var methodname = $stateParams.method;
    $scope.translo = {
            fromdate : '',            
            todate : '',
            vessel:'',          
            voyage:'',
            exvessel:'',
            exvoyage:''
    }
    $scope.translo = $stateParams;
    $scope.translo.voyage = $stateParams.surchargeCode;



$scope.getReport1 = function(translo) {
    console.log("report")
    console.log($scope.translo )
  $http.post('app/transRevRpt/unallocatevoyagespecific', $scope.translo).success(function(data) {

      console.log("data unallocaed voyage specific")
      console.log(data)
      $scope.rowCollection = data.lvoyagespecific;
      $scope.IsumOfCredit=data.esumOfCredit;
      $scope.IsumOfDebit=data.esumOfDebit;
      $scope.IsumOfTotal=data.esumOfTotal;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    }
    $scope.getReport1();
    
    
});


app.controller('thcaccountpostingCtrl', function($controller,$timeout,$scope,$window, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) 
        {
    $scope.floatchange=function(row){
        row.thccostusd= parseFloat(row.thccostaed /3.67).toFixed(2)
    }
    $scope.translo = {
           
            fromdate : '',            
            todate : '',
            vessel:'',          
            voyage:'',
            exvessel:'',
            exvoyage:'',
            pot:'',
            rotation:'',
            linecode:'',
            files:[],
            fileList:[],
    addblock:false
        }
    
  
    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.translo.addblock=false;
            }, 100);
    }
    
    
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.translo.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            
            //special character with file name changes //
            
            var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
            $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
            console.log($scope.excelfile);
            
            obj = $filter('filter')($scope.translo.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.translo.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                piaNo : ''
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

        angular.forEach($scope.translo.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.translo.addblock=false;
            }, 100);
        
        
        $scope.files = $scope.tempfiles;
        $scope.translo.files = $scope.tempfilename;

    }
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.reset=function(){
        $scope.translo = {
                
                fromdate : '',            
                todate : '',
                vessel:'',          
                voyage:'',
                exvessel:'',
                exvoyage:'',
                pot:'',
                rotation:'',
                linecode:''
            }
        
    }
    
    $http.post('app/transRevRpt/accountreportDesign').success(function(data) {
        $scope.messageHeaderList  = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#fromdateDate").on("dp.change", function(e) {
        $scope.translo.fromdate = $("#fromdate").val();
    });

    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#todateDate").on("dp.change", function(e) {
        $scope.translo.todate = $("#todate").val();
    });
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    $scope.submit = function() {
        $scope.type='';

        $http.post('app/transRevRpt/accountTHCPosting', $scope.translo).success(function(data) {
            $scope.rowCollection = data.ltransAccountPostingBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    $scope.portList=[];
    
  /*  $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;

    }).error(function(data) {

    });
    */
    $scope.rotationList=[];
    $scope.lineCodeList=[];
    $http.post('app/transRevRpt/rotationNumber','test').success(function(data) {
        $scope.rotationList=data.commonUtilityBean; 
}).error(function(data) {
    logger.logError("Error Please Try Again");
});
    
    $http.get('app/transRevRpt/lineCode').success(function(data) {
        $scope.lineCodeList=data.commonUtilityBean; 
}).error(function(data) {
    logger.logError("Error Please Try Again");
});
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
         
        }else{
            
        }
     });
    $scope.portList=[]
    $scope.getPortList = function() {
        var data = {};
        data["id"] = "AEJEA";
        data["text"] = "AEJE1";
        $scope.portList.push(data);
        data = {};
        data["id"] = "AEJEA";
        data["text"] = "AEJE2";
        $scope.portList.push(data);
        data = {};
        data["id"] = "AEJEA";
        data["text"] = "AEJE3";
        $scope.portList.push(data);
        data = {};
        data["id"] = "LKCMB";
        data["text"] = "CICT";
        $scope.portList.push(data);
        data = {};
        data["id"] = "LKCMB";
        data["text"] = "SAGT";
        $scope.portList.push(data);
        data = {};
        data["id"] = "LKCMB";
        data["text"] = "JCT";
        $scope.portList.push(data);
      
        $timeout(function() {
            $('#pot_id').multiselect('deselectAll', false);
            $('#pot_id').multiselect('updateButtonText');
            $("#pot_id").multiselect('rebuild');
        
        }, 2, false); 

    }
    
    $("#pot_id").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        enableCaseInsensitiveFiltering: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            
        }
      });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.getPortList();
    $scope.voyageList = [];
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        $scope.translo.voyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.voyageList = [];
            $scope.translo.voyage = '';
        }
    });
    
    $scope.exvoyageList = [];
    $scope.$watch('translo.exvessel', function(newValue, oldValue) {
        $scope.translo.exvoyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyage', newValue).success(function(data) {
                $scope.exvoyageList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.exvoyageList = [];
            $scope.translo.exvoyage = '';
        }
    });
    $scope.subdata =[];
    $scope.findAccount = function(obj) {
        $scope.type='';
        angular.forEach($scope.rowCollection, function(bean, idx) {
            bean.subdata=[];
        });

        $http.post('app/transRevRpt/splitJv', obj).success(function(data) {
            obj.subdata = data.ltransAccountPostingBean;
            
         
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    $scope.closeDialog = function() {
        
        ngDialog.close();
        
    };
    
    $scope.checkspeacial= function(invoiceno,trIndex,row){
       /* var format = "/";
        return format.test(invoiceno);*/
        
        
        
        //if (invoiceno!=""&&invoiceno!=null&&invoiceno!=undefined){
            //const specialChars = /[`!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?~]/;
            const specialChars = /[`\;\\;\/]/;
            if(specialChars.test(invoiceno)){
            logger.logError("Please remove the '/' special character to enter port invoice");
            invoiceno=""
            row.invoice_no=invoiceno;
            }
        //}

        /*if(string.match(invoiceno)){
            logger.logError("Please remove the / speacial character to enter the port invoice");
            invoiceno=""
            row.invoice_no=invoiceno;
        } else {
          return false;
        }*/
        
    }
    
    function unique(list) {
        var result = [];
        $.each(list, function(i, e) {
            if ($.inArray(e, result) == -1) result.push(e);
        });
        return result;
    }
    
    $scope.submitConDetails = function() {
        ngDialog.close();
        
        $scope.totalrate=0.0;
        var F20 =0 ,F40 =0, M20 =0, M40 =0 , O20 =0 ,O40 =0, I20 =0, I40 =0 , 
        F20Amnt =0 ,F40Amnt =0, M20Amnt =0, M40Amnt =0 , O20Amnt =0 ,O40Amnt =0, I20Amnt =0, I40Amnt =0;
        
        var loadObj =[];
        angular.forEach($scope.lcontainerDetail, function(bean, idx) {
            if(bean.is_invoiced ==true){
                $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                
                loadObj.push(bean.loading_id);
                
                if(bean.contr_type == "FULL"){
                    
                    if(bean.slot_size == "20"){
                        F20 = F20+1;
                        F20Amnt = parseFloat(F20Amnt) +parseFloat(bean.rate);
                    }else{
                        F40 = F40+1;
                        F40Amnt = parseFloat(F40Amnt) +parseFloat(bean.rate);
                    }
                
                }else if(bean.contr_type == "MT"){
                    
                    if(bean.slot_size == "20"){
                        M20 = M20+1;
                        M20Amnt = parseFloat(M20Amnt) +parseFloat(bean.rate);
                    }else{
                        M40 = M40+1;
                        M40Amnt = parseFloat(M40Amnt) +parseFloat(bean.rate);
                    }
                    
                } else if(bean.contr_type == "FULL - IMCO"){
                    
                    if(bean.slot_size == "20"){
                        I20 = I20+1;
                        I20Amnt = parseFloat(I20Amnt) +parseFloat(bean.rate);
                    }else{
                        I40 = I40+1;
                        I40Amnt = parseFloat(I40Amnt) +parseFloat(bean.rate);
                    }
                
                } else if(bean.contr_type == "FULL - OOG"){
                    
                    if(bean.slot_size == "20"){
                        O20 = O20+1;
                        O20Amnt = parseFloat(O20Amnt) +parseFloat(bean.rate);
                    }else{
                        O40 = O40+1;
                        O40Amnt = parseFloat(O40Amnt) +parseFloat(bean.rate);
                    }
                
                }
                
                
                
            }
           
        });
        
       var amt20aed =  F20Amnt + M20Amnt + O20Amnt + I20Amnt,
        amt40aed =  F40Amnt + M40Amnt + O40Amnt + I40Amnt , 
        cont20  =  F20 + M20 + O20 + I20,
        cont40 =  F40 + M40 + O40 + I40,
        thccostaed = amt20aed + amt40aed, 
       tblcyfocost = thccostaed / 3.67,
       thccostusd =  thccostaed / 3.67,accrualsthc=0;

      var distinctObjj = unique(loadObj);
        
      //  $scope.accrualsthc=   row.accrualsthc;
        //   $scope.indexofdata=index;
              angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                  if($scope.indexofdata == idx){
                      console.log("Invoice Data ::::::::::::::::");
                      console.log(bean);
                      
                      $scope.invoiceapprovData[idx].amt20aed = amt20aed;
                      $scope.invoiceapprovData[idx].amt40aed = amt40aed;
                      $scope.invoiceapprovData[idx].cont20 = cont20;
                      $scope.invoiceapprovData[idx].cont40 = cont40;
                      $scope.invoiceapprovData[idx].contIMCO20 = 0;
                      $scope.invoiceapprovData[idx].contIMCO40 = 0;
                      $scope.invoiceapprovData[idx].contOOG20 = 0;
                      $scope.invoiceapprovData[idx].contOOG40 = 0;
                      $scope.invoiceapprovData[idx].thccostaed = thccostaed.toFixed(2);;
                      $scope.invoiceapprovData[idx].tblcyfocost = tblcyfocost.toFixed(2);;
                      $scope.invoiceapprovData[idx].thccostusd = thccostusd.toFixed(2);;
                      
                      angular.forEach($scope.invoiceapprovData[idx].loadwisethc, function(value, index) {
                          
                          angular.forEach(distinctObjj, function(value1, index1) {
                              
                              if(index ==  value1){
                                  accrualsthc = parseFloat(accrualsthc) + parseFloat(value.ACCURALTHC);
                              }
                              
                              
                          });
                          
                      });
                      
                      $scope.invoiceapprovData[idx].accrualsthc = accrualsthc.toFixed(2);
                      $scope.invoiceapprovData[idx].port_invoice_cost = thccostaed.toFixed(2);
                      $scope.accrualsthc = accrualsthc.toFixed(2);
                      $scope.checkvalidate($scope.invoiceapprovData[idx]);
                  }
                 
              });
        
        
    }
    
    
    
    $scope.invoiceapprovallist = function() {
        $scope.type='';
           var d = new Date();
           var n = d.getMinutes();
           var s = d.getSeconds();
           var mon=Number(d.getMonth())+1;
           var day=d.getDate();
           var yr=d.getFullYear();
           var ms=d.getMilliseconds();
           
   $scope.filename="InvoiceApproveList"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
           
           $scope.translo.filname="InvoiceApproveList"+day+""+mon+""+yr+""+n+""+s+""+ms;
          
           $scope.obj={
                   
                   bean:$scope.translo                
                   
           }
           
           $http.post('app/transRevRpt/invoiceApprovalList', $scope.translo).success(function(data) {
               $('#exportXl').remove();
               $('.excel').append('<div id="exportXl"></div>');
                       var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                   
                      $('#exportXl').append(file);
                      $("#tbExcelExport").bind('click', function() {
                      });
                      $('#tbExcelExport').simulateClick('click');

               
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       };
    $scope.type='';
    $scope.invoiceapprovData=[];
        $scope.invoiceapprovalold=function(){
        $scope.type='invoiceapproveold';
        $scope.invoiceapprovData =[];
        $http.post('app/transRevRpt/invoiceApprovalOld', $scope.translo).success(function(data) {
            $scope.invoiceapprovData = data.lInvoiceApprovalBean;
            
         
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    var countRow1 =0,countRow2 =0,countRow3=0,countRow4 =0 ;
    $scope.invoiceapproval=function(){
      
        
      
        countRow1 =0,countRow2 =0,countRow3=0,countRow4 =0;
        $scope.invoiceapprovData =[];
        
        
        $scope.translo.pot='';
        if($scope.pot!=undefined && $scope.pot.length>0){
            $scope.translo.pot=$scope.pot.join("','");
        }
        
        $http.post('app/transRevRpt/portInvoice', $scope.translo).success(function(data) {
            
            if (data.success == true) {      
                
            }else{
                logger.logError("Port Invoice PDF not uploaded yet."); 
            }
        }).error(function(datas) {
             logger.logError("Error Please Try Again");
        });
        
        
        $scope.thccostusdTotal = 0, $scope.thccostaedTotal = 0,$scope.accrualsthcTotal = 0, $scope.tblcyfocostTotal = 0 , $scope.port_invoice_costTotal= 0;
            
            $scope.type='invoiceapprove';
        $http.post('app/transRevRpt/invoiceApproval', $scope.translo).success(function(data) {
            $scope.invoiceapprovData = data.lInvoiceApprovalBean;
            debugger;
 
            angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                if(bean.thccostusd !=0 && bean.status != 'Approved'){
                    bean.select =true;
                    $scope.thccostusdTotal = parseFloat($scope.thccostusdTotal) + parseFloat(bean.thccostusd);
                    $scope.thccostaedTotal = parseFloat($scope.thccostaedTotal) + parseFloat(bean.thccostaed);
                    $scope.accrualsthcTotal = parseFloat($scope.accrualsthcTotal) + parseFloat(bean.accrualsthc);
                    $scope.tblcyfocostTotal = parseFloat($scope.tblcyfocostTotal) + parseFloat(bean.tblcyfocost);
                    $scope.port_invoice_costTotal = parseFloat($scope.port_invoice_costTotal) + parseFloat(bean.port_invoice_cost);
                    
                } 
                bean.voyageList=[];
                angular.forEach(bean.containerList, function(cbean, idx) {
                    var item={id:cbean.conn_voyage,text:cbean.conn_voyage};
                    if(bean.typedata.indexOf("")!=-1){
                        item={id:cbean.conn_voyage,text:cbean.dischargevoyage};
                    }
                    var item={id:cbean.conn_voyage,text:cbean.conn_voyage};
                    var obj = $filter('filter')(bean.voyageList, {
                        id : cbean.conn_voyage
                    },true);
                    if (obj==undefined || obj.length==0) {
                        bean.voyageList.push(item);
                    }
 
                });
                
               
            });
            
            $scope.thccostusdTotal = parseFloat($scope.thccostusdTotal).toFixed(2);
            $scope.thccostaedTotal = parseFloat($scope.thccostaedTotal).toFixed(2);
            $scope.accrualsthcTotal = parseFloat($scope.accrualsthcTotal).toFixed(2);
            $scope.tblcyfocostTotal = parseFloat($scope.tblcyfocostTotal).toFixed(2);
            $scope.port_invoice_costTotal = parseFloat($scope.port_invoice_costTotal).toFixed(2);
            
            ////TGX STACK WITH NON DRY CNTR CHECK - Start////
            
            var i =data.lInvoiceApprovalBean[0].containerList.length;
            var j=i-1;
     if(data.lInvoiceApprovalBean[0].containerList[j].message!=null && data.lInvoiceApprovalBean[0].containerList[j].message!=''
         && data.lInvoiceApprovalBean[0].containerList[j].message!=undefined){
            logger.logError(data.lInvoiceApprovalBean[0].containerList[j].message);
            }
            
         ////TGX STACK WITH NON DRY CNTR CHECK - End////
         
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
       
    }
    $scope.totalrate=0.0;
    $scope.indexofdata=0;
     $scope.findContainerold=function(row,index){
      $scope.indexofdata=index;
     if(row.containerList!=undefined && row.containerList.length!=0){
         $scope.lcontainerDetail = row.containerList; 
         ngDialog.open({
             template : 'findcontainerdetails',
             scope : $scope
         });
     }else{
         $http.post('app/transRevRpt/containerdetailsold', row).success(function(data) {
             
             $scope.lcontainerDetail = data.lInvoiceApprovalBean; 
             row.containerList = data.lInvoiceApprovalBean;  
             ngDialog.open({
                 template : 'findcontainerdetails',
                 scope : $scope
             });
         
        
     }); 
     }
     }
     
    
     var preIndexRow1 =0,preIndexRow2 =0,preIndexRow3 =0,preIndexRow4 =0;
     $scope.lcontainerDetailOldRow1 = [],  $scope.lcontainerDetailOldRow2 = [], $scope.lcontainerDetailOldRow3 = [], $scope.lcontainerDetailOldRow4 = [];
     $scope.findContainer=function(row,index,type){
         angular.forEach(row.containerList, function(bean, idx) {
             if(bean.container_no == null || bean.container_no == undefined || bean.container_no == ""){
                 row.containerList.splice(idx, 1);
             }
         });
         $scope.accrualsthc=   row.accrualsthc;
        
            $scope.lcontainerDetail = row.containerList; 
            $scope.totalrate=0.0;
            console.log("Container List ::::::::::::: ");
            console.log($scope.lcontainerDetail);
            
            
            if(row.typedata == 'TOTAL DISCHARGE LADEN'){
            
                var invoicedCnt =0;
                
                if(countRow1 ==0){
                    
                    if($scope.lcontainerDetailOldRow1.length ==0 || $scope.lcontainerDetailOldRow1 == undefined || $scope.lcontainerDetailOldRow1 == []){
                        
                        if(preIndexRow1 == 0 || preIndexRow1 != index){
                            $scope.lcontainerDetailOldRow1 = angular.copy($scope.lcontainerDetail);
                        }
                        
                        angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                            
                            if(bean.is_invoiced == true){
                                bean.invoiceapprovalId = 1;
                                bean.is_invoiced = false;
                                bean.remarks = 'PIA Allocted';
                                invoicedCnt = invoicedCnt +1;
                               
                            }else{
                                bean.invoiceapprovalId = 0;
                                bean.is_invoiced = true;
                                bean.remarks = 'PIA Not Allocted';
                                $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                            }
                        });
                        
                        if(invoicedCnt == 0){
                            $scope.selectAll(true);
                        }
                       
                    }else if($scope.lcontainerDetailOldRow1.length != $scope.lcontainerDetail.length){
                        
                        $scope.lcontainerDetailOldRow1 = angular.copy($scope.lcontainerDetail);
                    }
                    
                    
                    
                }else{
                    angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                        
                        if(bean.is_invoiced == true){
                            $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                        } 
                    });
                }
                
                if(preIndexRow1 == 0){
                    preIndexRow1 = index;
                }else{
                    preIndexRow1 = $scope.indexofdata;
                }
                $scope.indexofdata=index;
                
                    
                if(preIndexRow1 == index){
                    countRow1 = countRow1 + 1;
                }else{
                    countRow1 = 0;
                }
            }else if(row.typedata == 'TOTAL DISCHARGE EMPTY'){
            
                var invoicedCnt =0;
                
                if(countRow2 ==0 ){
                    
                    if($scope.lcontainerDetailOldRow2.length ==0 || $scope.lcontainerDetailOldRow2 == undefined || $scope.lcontainerDetailOldRow2 == []){
                        
                        if(preIndexRow2 == 0 || preIndexRow2 != index){
                            $scope.lcontainerDetailOldRow2 = angular.copy($scope.lcontainerDetail);
                        }
                        
                        
                        angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                            if(bean.is_invoiced == true){
                                bean.invoiceapprovalId = 1;
                                bean.is_invoiced = false;
                                bean.remarks = 'PIA Allocted';
                                invoicedCnt =  invoicedCnt +1;
                               
                            }else{
                                bean.invoiceapprovalId = 0;
                                bean.is_invoiced = true;
                                bean.remarks = 'PIA Not Allocted';
                                $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                            }
                       
                        });
                        
                        if(invoicedCnt == 0){
                            $scope.selectAll(true);
                        }
                       
                    }else if($scope.lcontainerDetailOldRow2.length != $scope.lcontainerDetail.length){
                        $scope.lcontainerDetailOldRow2 = angular.copy($scope.lcontainerDetail);
                    }
                    
                }else{
                    angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                        if(bean.is_invoiced == true){
                            $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                        }
                    });
                    
                }
                 
                if(preIndexRow2 == 0){
                    preIndexRow2 = index;
                }else{
                    preIndexRow2 = $scope.indexofdata;
                }
                $scope.indexofdata=index;
                
                
                if(preIndexRow2 == index){
                    countRow2 = countRow2 + 1;
                }else{
                    countRow2 = 0;
                }
            }else if(row.typedata == 'TOTAL LOAD LADEN'){
            
                var invoicedCnt =0;
                
                if(countRow3 ==0){
                    
                    if($scope.lcontainerDetailOldRow3.length ==0 || $scope.lcontainerDetailOldRow3 == undefined || $scope.lcontainerDetailOldRow3 == []){
                        
                        if(preIndexRow3 == 0 || preIndexRow3 != index){
                            $scope.lcontainerDetailOldRow3 = angular.copy($scope.lcontainerDetail);
                        }
                       
                        angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                            
                            if(bean.is_invoiced == true){
                                bean.invoiceapprovalId = 1;
                                bean.is_invoiced = false;
                                bean.remarks = 'PIA Allocted';
                                invoicedCnt = invoicedCnt + 1;
                               
                            }else{
                                bean.invoiceapprovalId = 0;
                                bean.is_invoiced = true;
                                bean.remarks = 'PIA Not Allocted';
                                $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                            }
                       
                        });
                        
                        if(invoicedCnt == 0){
                            $scope.selectAll(true);
                        }
                        
                    }else if($scope.lcontainerDetailOldRow3.length != $scope.lcontainerDetail.length){
                        $scope.lcontainerDetailOldRow3 = angular.copy($scope.lcontainerDetail);
                    }
                    
                }else{
                    angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                        if(bean.is_invoiced == true){
                            $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                        }
                    });
                    
                }
                
                if(preIndexRow3 == 0){
                    preIndexRow3 = index;
                }else{
                    preIndexRow3 = $scope.indexofdata;
                }
                $scope.indexofdata=index;
                
                if(preIndexRow3 == index){
                    countRow3 = countRow3 + 1;
                }else{
                    countRow3 = 0;
                }
            } else if(row.typedata == 'TOTAL LOAD EMPTY'){
                
                var invoicedCnt =0;
                
                
                if(countRow4 ==0 ){
                    
                    if($scope.lcontainerDetailOldRow4.length ==0 || $scope.lcontainerDetailOldRow4 == undefined || $scope.lcontainerDetailOldRow4 == []){
                        
                        if(preIndexRow4 == 0 || preIndexRow4 != index){
                            $scope.lcontainerDetailOldRow4 = angular.copy($scope.lcontainerDetail);
                        }
                        
                        angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                            
                            if(bean.is_invoiced == true){
                                bean.invoiceapprovalId = 1;
                                bean.is_invoiced = false;
                                bean.remarks = 'PIA Allocted';
                                invoicedCnt = invoicedCnt + 1;
                               
                            }else{
                                bean.invoiceapprovalId = 0;
                                bean.is_invoiced = true;
                                bean.remarks = 'PIA Not Allocted';
                                $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                            }
                       
                        });
                       
                        if(invoicedCnt == 0){
                            $scope.selectAll(true);
                        }
                    }else if($scope.lcontainerDetailOldRow4.length != $scope.lcontainerDetail.length){
                        $scope.lcontainerDetailOldRow4 = angular.copy($scope.lcontainerDetail);
                    }
                    
                    
                   
                }else{
                    angular.forEach($scope.lcontainerDetail, function(bean, idx) {
                        if(bean.is_invoiced == true){
                            $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
                        }
                    });
                    
                }
                 
                
                if(preIndexRow4 == 0){
                    preIndexRow4 = index;
                }else{
                    preIndexRow4 = $scope.indexofdata;
                }
                $scope.indexofdata=index;
                
                if(preIndexRow4 == index){
                    countRow4 = countRow4 + 1;
                }else{
                    countRow4 = 0;
                }
            }
            
            
           
            ngDialog.open({
                template : 'findcontainerdetails',
                scope : $scope
            });
       
       }
  
  $scope.selectAll = function(value){
      
      console.log(value);
      if(value){
          angular.forEach($scope.lcontainerDetail, function(bean, index) {
              bean.is_invoiced = true;
              bean.remarks = 'PIA Not Allocted';
              $scope.clickfun(bean,index);
          }); 
      }else{
          angular.forEach($scope.lcontainerDetail, function(bean, index) {
              bean.is_invoiced = false;
              $scope.clickfun(bean,index);
          }); 
      }
      
      
  }
  
$scope.voywisethc=[];
  $scope.openLoadWisedata=function(){
      $scope.voywisethc=angular.copy($scope.invoiceapprovData[0].voywisethc);
         
         ngDialog.open({
             template : 'loadingWIseAccurals',
             scope : $scope
         });
       
    }
  
  $scope.openVoyageWisedata=function(){
      $scope.voywisethc=angular.copy($scope.invoiceapprovData[0].voywisethc);
       
         
         ngDialog.open({
             template : 'voyageWIseAccurals',
             scope : $scope
         });
       
    }
  $scope.closeLoadwise=function(){
   $scope.invoiceapprovData[0].voywisethc=$scope.voywisethc;
      if($scope.invoiceapprovData.length==4){        
      $scope.invoiceapprovData[0].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[1].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[2].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[3].voywisethc=$scope.invoiceapprovData[0].voywisethc;
       }
      ngDialog.close();
  }
  $scope.Confrimdata=function(){
      $scope.voywisethc=angular.copy($scope.invoiceapprovData[0].voywisethc);
      if($scope.invoiceapprovData.length==4){        
      $scope.invoiceapprovData[0].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[1].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[2].voywisethc=$scope.invoiceapprovData[0].voywisethc;
      $scope.invoiceapprovData[3].voywisethc=$scope.invoiceapprovData[0].voywisethc;
       }
      ngDialog.close();
  }
  $scope.ok =function(){      
      
      $scope.totalrate=0.0;
      $scope.countcontainer=0;
      angular.forEach($scope.lcontainerDetail, function(bean, idx) {
          if(bean.is_invoiced ==true){
              $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
              $scope.countcontainer= $scope.countcontainer+1;
          }
         
      });
      $scope.invoiceapprovData[$scope.indexofdata].containerList=$scope.lcontainerDetail;
      $scope.invoiceapprovData[$scope.indexofdata].port_invoice_cost=parseFloat($scope.totalrate).toFixed(2);
      $scope.invoiceapprovData[$scope.indexofdata].countcontainer=$scope.countcontainer;
      ngDialog.close();
      
  }
  $scope.selectall = false;
  $scope.clickfun=function(container,index){
      
      if(container.is_invoiced == true && container.rate==0)
          {
          container.is_invoiced = false;         
          logger.logError("Please add rate");
          return false;
          }
      else if(container.is_invoiced == true && isNaN(container.rate)) {
          logger.logError("Please add numeric value in rate");
          return false;
      }

      $scope.totalrate=0.0;
      var totalCnt = 0, selectedCnt = 0;
      angular.forEach($scope.lcontainerDetail, function(bean, idx) {
          totalCnt = totalCnt+1;
          if(bean.is_invoiced ==true){
              selectedCnt = selectedCnt +1;
              $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
          }
         
      });
      
      if(selectedCnt == totalCnt)
          $scope.selectall = true;
  }
  

  $scope.checkvalidate=function(row){

      $scope.thccostusdTotal = 0, $scope.thccostaedTotal = 0,$scope.accrualsthcTotal = 0, $scope.tblcyfocostTotal = 0 , $scope.port_invoice_costTotal =0 ;

       angular.forEach($scope.invoiceapprovData, function(bean, idx) {
         
         
            if(bean.select == true){
              
                $scope.thccostusdTotal = parseFloat($scope.thccostusdTotal) + parseFloat(bean.thccostusd);
                $scope.thccostaedTotal = parseFloat($scope.thccostaedTotal) + parseFloat(bean.thccostaed);
                $scope.accrualsthcTotal = parseFloat($scope.accrualsthcTotal) + parseFloat(bean.accrualsthc);
                $scope.tblcyfocostTotal = parseFloat($scope.tblcyfocostTotal) + parseFloat(bean.tblcyfocost);
                $scope.port_invoice_costTotal = parseFloat($scope.port_invoice_costTotal) + parseFloat(bean.port_invoice_cost);
                
            }
            
            $scope.thccostusdTotal = parseFloat($scope.thccostusdTotal).toFixed(2);
            $scope.thccostaedTotal = parseFloat($scope.thccostaedTotal).toFixed(2);
            $scope.accrualsthcTotal = parseFloat($scope.accrualsthcTotal).toFixed(2);
            $scope.tblcyfocostTotal = parseFloat($scope.tblcyfocostTotal).toFixed(2);
            $scope.port_invoice_costTotal = parseFloat($scope.port_invoice_costTotal).toFixed(2);
           
        });
   
          
  }

$scope.checkReason=function(reason){

    ngDialog.openConfirm({            
        template:
            
' <div class="modal-header">Error</div> '+
            '  <div class="row"> '+
            '  <div class="col-lg-12"> '+
            '   <div class="col-lg-12"> '+
            '  '+reason+' '+
            '    </div> '+
            '   </div>  '+
            '  </div> '+
            '  <div class="modal-footer">'+ 
             '   <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>'+
            '  </div>'
             ,
        plain: true,
        scope:$scope           
    }).then(function(value){
        
    },function(reject){
        console.log(reject);
        
        
    });


}
$scope.allocType=false;
    $scope.insertinvoicedata=function(status){
        $scope.type='invoiceapprove';
        var  data=[];
        if ($scope.files.length > 0) {
       
        $scope.obj={
                lInvoiceApprovalBean:data
        }
        $scope.checkstatus=status;
        
        var generateinvoice = $filter('filter')($scope.invoiceapprovData, {
            select : true
        },true);   
        
        
        var invoiceNo = true , row = 0;
        angular.forEach(generateinvoice, function (value, key) {
           if(value.invoice_no == null || value.invoice_no == ''  || value.invoice_no == ""  || value.invoice_no == undefined){
               invoiceNo=false;
               row = key+1;
           }
       })
       
        
        var piaGenerated=true;
        angular.forEach($scope.invoiceapprovData[0].voywisethc, function (value, key) {
            if(parseFloat(value.THCCOSTAED)>0){
                piaGenerated=false
            }
             
        })
        
        var oldPIAList = $filter('filter')($scope.invoiceapprovData[0].oldPIAList, {
            id : $scope.invoiceapprovData[0].voyageId
        },true);
        
        if(oldPIAList!=undefined && oldPIAList!=null && oldPIAList!='' && oldPIAList.length>0){
            piaGenerated=true;
        }
        
        if(!piaGenerated){
        
            if(invoiceNo){
                
                if(generateinvoice.length > 0){
                    ngDialog.open({
                      scope : $scope,
                      template : 'invoiceapproveDateallocation',
                      controller : $controller('invoiceapproveModelControl', {
                          $scope : $scope,
                          lInvoiceApprovalBean : data
                      }),
                      className : 'ngdialog-theme-plain',
                      showClose : false,
                      closeByDocument : false,
                      closeByEscape : false,
                      preCloseCallback : $scope.getList
                  });
               }else{
                   logger.logError("Please select atleast one row to Apporve...");
               }
                
            }else{
              logger.logError("Please enter the Port Invoice No in the selected Row No - "+ row);
            }
        
        }else{
          logger.logError("PIA already approved");
        }
      
    }else{
        logger.logError("The Supporting file is not uploaded.")
    }
       

    }
    
    
   
    
 $scope.exportData = function() {
     $scope.type='';
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
$scope.filename="TsTHCAcctPostingReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.translo.filname="TsTHCAcctPostingReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
       
        $scope.obj={
                
                bean:$scope.translo,
                ltransAccountPostingBean:$scope.rowCollection,
                headerList:$scope.messageHeaderList
                
        }
        
        $http.post('app/transRevRpt/thcpostingexportExcel', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    

    $scope.invoiceapprovallist = function() {
        $scope.type='';
           var d = new Date();
           var n = d.getMinutes();
           var s = d.getSeconds();
           var mon=Number(d.getMonth())+1;
           var day=d.getDate();
           var yr=d.getFullYear();
           var ms=d.getMilliseconds();
           
   $scope.filename="InvoiceApproveList"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
           
           $scope.translo.filname="InvoiceApproveList"+day+""+mon+""+yr+""+n+""+s+""+ms;
          
           $scope.obj={
                   
                   bean:$scope.translo                
                   
           }
           
           $http.post('app/transRevRpt/invoiceApprovalList', $scope.obj).success(function(data) {
               $('#exportXl').remove();
               $('.excel').append('<div id="exportXl"></div>');
                       var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                   
                      $('#exportXl').append(file);
                      $("#tbExcelExport").bind('click', function() {
                      });
                      $('#tbExcelExport').simulateClick('click');

               
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       };
    
$scope.exportTranscostExcel = function() {
    $scope.type='';
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
$scope.filename="TransRevandCostReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.translo.filname="TransRevandCostReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
       
        $scope.obj={
                
                bean:$scope.translo,
                ltransAccountPostingBean:$scope.rowCollection,
                headerList:$scope.messageHeaderList
                
        }
        
        $http.post('app/transRevRpt/exportTranscostExcel', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    

    $scope.exportTranscostAllDataExcel = function() {
        $scope.type='';
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            
    $scope.filename="TransRevandCostReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
            
            $scope.translo.filname="TransRevandCostReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
           
            $scope.obj={
                    
                    bean:$scope.translo,
                    ltransAccountPostingBean:$scope.rowCollection,
                    headerList:$scope.messageHeaderList
                    
            }
            
            $http.post('app/transRevRpt/exportTranscostAllDataExcel', $scope.obj).success(function(data) {
                $('#exportXl').remove();
                $('.excel').append('<div id="exportXl"></div>');
                        var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');

                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        };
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
    
    $scope.exportPortInvoice = function(){
        var rotationNo = $scope.translo.rotation;
        var lineCode = $scope.translo.linecode
       if(rotationNo != null && rotationNo != undefined && rotationNo != ''){
           //if(lineCode != null && lineCode != undefined && lineCode != ''){
           if(lineCode = 'IWS'){
        $http.post('app/transSummary/downloadPortInvoice', $scope.translo).success(function(response) {
            if(response){
                debugger;
                $("#containerExport").bind('click', function() {
                });
                $('#containerExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
            
        }).error(function(response) {
            logger.logError("Error Please Try Again");
        });
           }else{
               logger.logError("Please Enter the Line Code");
               
           }
       }else{
        logger.logError("Please Enter the Rotation No!!");
        
    }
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
    
    $scope.exportCSV = function() {
        $('.LoadingIndicator').show();
        $scope.translo.mrnno="";
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon=Number(d.getMonth())+1;
            var day=d.getDate();
            var yr=d.getFullYear();
            var ms=d.getMilliseconds();
            $scope.translo.loadrotation = '';
            
            if($scope.shipmentterms !=undefined){
            $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
            
            }
            if($scope.pol!=undefined){
                $scope.translo.pol =$scope.pol.toString().split(",").join("','");
             }
            if($scope.pod!=undefined){
                $scope.translo.pod =$scope.pod.toString().split(",").join("','");
             }
            if($scope.customer!=undefined){
                $scope.translo.customer =$scope.customer.toString().split(",").join("','");
             }
            $scope.filename="DischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
            
            $scope.translo.filename="DischargeCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
            
        
            $http.post('app/transSummary/exportCSV',$scope.translo).success(function(result) {
                $('.LoadingIndicator').hide();
                $('#exportXl').remove();
                $('.test').append('<div id="exportXl"></div>');
              var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });

        
    }
    
    
    $scope.exportLoadlistCSV = function() {
        $scope.translo.mrnno="";
        $('.LoadingIndicator').show();
               var d = new Date();
               var n = d.getMinutes();
               var s = d.getSeconds();
               var mon=Number(d.getMonth())+1;
               var day=d.getDate();
               var yr=d.getFullYear();
               var ms=d.getMilliseconds();
               
               $scope.translo.loadrotation = $scope.translo.rotation;
               $scope.translo.rotation = '';
               
               $scope.filename="LoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms+".csv";
               
               $scope.translo.filename="LoadListCvs"+day+""+mon+""+yr+""+n+""+s+""+ms;
               if($scope.shipmentterms !=undefined){
                   $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                   }
               if($scope.pol!=undefined){
                   $scope.translo.pol =$scope.pol.toString().split(",").join("','");
                }
               if($scope.pod!=undefined){
                   $scope.translo.pod =$scope.pod.toString().split(",").join("','");
                }
               if($scope.customer!=undefined){
                   $scope.translo.customer =$scope.customer.toString().split(",").join("','");
                }
               $http.post('app/transSummary/exportLoadlistCSV',$scope.translo).success(function(result) {
                   $('#exportXl').remove();
                   $('.LoadingIndicator').hide();
                   $('.test').append('<div id="exportXl"></div>');
                 var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                       
                          $('#exportXl').append(file);
                          $("#tbExcelExport").bind('click', function() {
                          });
                          $('#tbExcelExport').simulateClick('click');
                   
                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
      
           
       }
});



app.controller('invoiceapproveModelControl', function($controller,$scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,lInvoiceApprovalBean,ngDialog, $timeout,$state) {
    $timeout(function() {
        $('#datetimepicker1').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
    $scope.data=lInvoiceApprovalBean;
   
    function float2int (value) {
        return value | 0;
    }
    
    $scope.confirm = function(){
        $scope.jvDate=$('#dataOfIssue').val();
        if( $scope.jvDate=='' ||  $scope.jvDate==null){
            logger.logError("Please select date.");
        }else{
            var res = $scope.jvDate.split("/");
            $scope.isSuccess=true;
            var data=[];
                 $scope.isSuccess=true;
                  var obj = $filter('filter')($scope.invoiceapprovData, {
                    select : true
                });
               var totalamount=0;
               var ctcyfotbl=0;
               var accrualsthc=0;
               var invoiceNo="";
               var i=0;
               var msg="";
                angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                    if(bean.select ==true){
                          if(bean.invoice_no!='' && bean.invoice_no!=undefined && bean.invoice_no !=null){
                              invoiceNo=bean.invoice_no;
                            }
                        accrualsthc=accrualsthc+bean.accrualsthc;
                        var containerlength = $filter('filter')(bean.containerList, {
                            is_invoiced : true
                        });                
                      
                        totalamount=totalamount+bean.thccostusd;
                        if(i==0){
                            var loadwise= bean.loadwisethc;
                            debugger
                           /* angular.forEach(loadwise, function(loadbean, sidx) {                                 
                                if((loadbean.LOADING.substring(0, 2) !='FC' ) && (loadbean.ACCURALTHC=='' || loadbean.ACCURALTHC ==0)){
                                   msg="ACCURAL T/S THC not posted for loadings";
                                   $scope.isSuccess=false;
                                }
                            });*/
                           
                            angular.forEach(loadwise, function(loadbean, sidx) {                                 
                                if((loadbean.LOADING.substring(0, 2) !='FC' ) && (loadbean.ACCURALTHC=='' || loadbean.ACCURALTHC ==0)){
                                    $http.get('app/transRevRpt/getCount?loading='+loadbean.LOADING).success(function(datas) {
                                        $scope.count=datas;
                                    }).error(function(datas) {
                                    });
                                    if($scope.count==0){
                                   msg="ACCURAL T/S THC not posted for loadings";
                                   $scope.isSuccess=false;
                                    }
                                 
                                }
                            });
                            i++;
                         }
                    }
                   
                });
              
               
                if($scope.isSuccess){
                data=[];
                    angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                        if(bean.select ==true){
                            bean.allocType=   $scope.allocType;
                            bean.status=$scope.checkstatus;
                            bean.invoice_no=invoiceNo;
                           
                            var containerlength = $filter('filter')(bean.containerList, {
                                is_invoiced : true
                            });
                            
                            if(containerlength.length == 0){
                                angular.forEach(bean.containerList, function(dtlbean, ids) {
                                    dtlbean.is_invoiced = true;
                                });

                                 containerlength = $filter('filter')(bean.containerList, {
                                    is_invoiced : true
                                  })
                           
                           }
                                                     
                            var oldLength = 0, oldContainerList =[] ;
                            if(bean.typedata == 'TOTAL DISCHARGE LADEN'){
                            
                                oldContainerList = $filter('filter')($scope.lcontainerDetailOldRow1, {
                                    is_invoiced : true
                                    });

                                oldLength = oldContainerList.length;
                            }else if(bean.typedata == 'TOTAL DISCHARGE EMPTY'){
                            
                                 oldContainerList = $filter('filter')($scope.lcontainerDetailOldRow2, {
                                    is_invoiced : true
                                    });

                                oldLength = oldContainerList.length;
                            }else if(bean.typedata == 'TOTAL LOAD LADEN'){
                            
                                 oldContainerList = $filter('filter')($scope.lcontainerDetailOldRow3, {
                                    is_invoiced : true
                                    });

                                oldLength = oldContainerList.length;
                            }else if(bean.typedata == 'TOTAL LOAD EMPTY'){ 
                                
                                  oldContainerList = $filter('filter')($scope.lcontainerDetailOldRow4, {
                                    is_invoiced : true
                                    });

                                oldLength = oldContainerList.length;
                            }
                            if(bean.status=='Approved' && bean.containerList.length!=(containerlength.length + oldLength)){
                                bean.status="Partially Approved";
                            }
                         
                            data.push(bean);
                        }
                       
                    });
                    
                
                    
                    
              
                }else{
                    logger.logError(msg);
                }
               
			var year = (new Date).getFullYear();
			var res = $scope.jvDate.split("/");

			if ($scope.isSuccess) {
				$scope.data = data;
				$http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.jvDate).success(function(datas) {
					if (datas) {
						logger.logError("Account closed for year " + res[2]);
						$scope.estimates.jvDate = '';
						$('#approvedDt').val('')

					} else if (res[2] > year) {
						logger.logError("System will not allow to post future year of entry" + '\n' + $scope.jvDate + ". Please select current year's date.");
						$scope.estimates.jvDate = '';
						$('#approvedDt').val('')

					} else {
						ngDialog.close();
        
        angular.forEach($scope.data, function(row, index) {
            row.dataOfIssue=$('#dataOfIssue').val();
        });
        $scope.obj={
                lInvoiceApprovalBean:$scope.data
        }
        
     if ($scope.files.length > 0) {
        $http.post('app/transRevRpt/insertinvoiceApproval', $scope.obj).success(function(data) {
            if(data.success==true){
                if(data.code!='' && data.code!=null && data.code!=undefined){
                    angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                        if(bean.status =='Approved' || bean.status =='Rejected' ){
                            bean.select =false;
                        }
                       
                    });
                    $stateParams.disbursementNo =  data.code;
                    var piano=data.code;
                    console.log("DA NO" +$stateParams.disbursementNo)
                    
                    angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("piano", piano);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/disbursementinvoice/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                    
                                                }
                                            });
                                        });
                    
                 ngDialog.open({
                  scope : $scope,
                  template : 'views/finance/controlscreen/estimates/disbursementInvoiceViewTHC',
                  controller : $controller('disbursementInvoiceViewCtrl', {
                      $scope : $scope,
                      disbursementNo: data.code,
                  }),
                  className : 'ngdialog-theme-plain',
                  showClose : false,
                  closeByDocument : false,
                  closeByEscape : false,
                  preCloseCallback : $scope.getList
              });
                  
                     
//                    ngDialog.openConfirm({            
//                        template:
//                            
//                            
//                ' <div class="modal-header">Success</div> '+
//                            '  <div class="row"> '+
//                            '  <div class="col-lg-12"> '+
//                            '   <div class="col-lg-12"> '+
//                            '   <span><a ng-click="view('+data.code+')"> - PIA generated successfully. '+
//                            '    </div> '+
//                            '   </div>  '+
//                            '  </div> '+
//                            '  <div class="modal-footer">'+ 
//                             '   <button class="btn btn-danger" ng-click="confirm()">Close</button>'+
//                            '  </div>'
//                             ,
//                        plain: true,
//                        scope:$scope           
//                    }).
                    
//                    .then(function(value){
//                        $state.reload();
//                    },function(reject){
//                        console.log(reject);
//                        
//                        
//                    });
                }
           
            }else{
                logger.logError("Unable to save data " +data.message);
            }
         
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
                }else{
                    logger.logError("The Supporting file is not uploaded.")
                }
                }
            });
        }
        }
    }
});


app.controller('disbursementInvoiceViewCtrl', function($scope, $state, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog) {

    var disbursementNo = $stateParams.disbursementNo;
    
    var disbursementNo = disbursementNo;
    console.log(disbursementNo);
    debugger;
    if (disbursementNo == undefined || disbursementNo == null || disbursementNo == "") {
        logger.logError("Please try again later.");
    } else {
        debugger;
        $http.get('app/transRevRpt/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
            debugger;
            $scope.purchaseInvoiceData = data;
            console.log($scope.purchaseInvoiceData);

            angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(value, key) {
                if (value.accountHeadCode != '' && value.accountHeadCode != undefined) {
                    if (value.accountHeadCode == '10080001') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '10090004') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20020002' || value.accountHeadCode == '20020006') {
                        // $scope.freightView = true;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20010001' || value.accountHeadCode == '10090017' || value.accountHeadCode == '10040004') {
                        $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '10070002' || value.accountHeadCode == '10120001' || value.accountHeadCode == '10070004') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });

                    } else if (value.accountHeadCode == '10070001') {
                        $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20010004') {
                        $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20010002') {
                        $http.get('app/commonUtility/getAgentList').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '40070011') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else {
                        value.subAcctList = [];
                    }

                }
            })

        }).error(function(data) {
            logger.logError("Please try again later.");
        });

        $scope.cancel = function() {
            ngDialog.close();
            $state.reload();
        };
    }

//    $scope.approveVoyageProvisionalAlloc = function() {
//        ngDialog.close();
//        ngDialog.open({
//            template : 'approveVoyageProviAlloc',
//            scope : $scope
//        });
//    };
    $scope.port = "";
    $scope.chargesInfo = function(row) {
        $rootScope.estTotal = row.estAmount;
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'chargesInfo',
            scope : $scope
        });
        row.portCode = row.id + '-' + row.portCode;
        $scope.getCharges(row);
    };
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $scope.chargesList = response;
            row.portCode = $scope.port;
        });
    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    
    function unique(list) {
        var result = [];
        $.each(list, function(i, e) {
            if ($.inArray(e, result) == -1) result.push(e);
        });
        return result;
    }
    
    $scope.submitConDetails = function() {
        

      ngDialog.close();
      
      $scope.totalrate=0.0;
      var F20 =0 ,F40 =0, M20 =0, M40 =0 , O20 =0 ,O40 =0, I20 =0, I40 =0 , 
      F20Amnt =0 ,F40Amnt =0, M20Amnt =0, M40Amnt =0 , O20Amnt =0 ,O40Amnt =0, I20Amnt =0, I40Amnt =0;
      
      var loadObj =[];
      angular.forEach($scope.lcontainerDetail, function(bean, idx) {
          if(bean.is_invoiced ==true){
              $scope.totalrate=parseFloat($scope.totalrate)+parseFloat(bean.rate);
              
              loadObj.push(bean.loading_id);
              
              if(bean.contr_type == "FULL"){
                  
                  if(bean.slot_size == "20"){
                      F20 = F20+1;
                      F20Amnt = parseFloat(F20Amnt) +parseFloat(bean.rate);
                  }else{
                      F40 = F40+1;
                      F40Amnt = parseFloat(F40Amnt) +parseFloat(bean.rate);
                  }
              
              }else if(bean.contr_type == "MT"){
                  
                  if(bean.slot_size == "20"){
                      M20 = M20+1;
                      M20Amnt = parseFloat(M20Amnt) +parseFloat(bean.rate);
                  }else{
                      M40 = M40+1;
                      M40Amnt = parseFloat(M40Amnt) +parseFloat(bean.rate);
                  }
                  
              } else if(bean.contr_type == "FULL - IMCO"){
                  
                  if(bean.slot_size == "20"){
                      I20 = I20+1;
                      I20Amnt = parseFloat(I20Amnt) +parseFloat(bean.rate);
                  }else{
                      I40 = I40+1;
                      I40Amnt = parseFloat(I40Amnt) +parseFloat(bean.rate);
                  }
              
              } else if(bean.contr_type == "FULL - OOG"){
                  
                  if(bean.slot_size == "20"){
                      O20 = O20+1;
                      O20Amnt = parseFloat(O20Amnt) +parseFloat(bean.rate);
                  }else{
                      O40 = O40+1;
                      O40Amnt = parseFloat(O40Amnt) +parseFloat(bean.rate);
                  }
              
              }
              
              
              
          }
         
      });
      
     var amt20aed =  F20Amnt + M20Amnt + O20Amnt + I20Amnt,
      amt40aed =  F40Amnt + M40Amnt + O40Amnt + I40Amnt , 
      cont20  =  F20 + M20 + O20 + I20,
      cont40 =  F40 + M40 + O40 + I40,
      thccostaed = amt20aed + amt40aed, 
     tblcyfocost = thccostaed / 3.67,
     thccostusd =  thccostaed / 3.67,accrualsthc=0;

    var distinctObjj = unique(loadObj);
      
    //  $scope.accrualsthc=   row.accrualsthc;
      //   $scope.indexofdata=index;
            angular.forEach($scope.invoiceapprovData, function(bean, idx) {
                if($scope.indexofdata == idx){
                    console.log("Invoice Data ::::::::::::::::");
                    console.log(bean);
                    
                    $scope.invoiceapprovData[idx].amt20aed = amt20aed;
                    $scope.invoiceapprovData[idx].amt40aed = amt40aed;
                    $scope.invoiceapprovData[idx].cont20 = cont20;
                    $scope.invoiceapprovData[idx].cont40 = cont40;
                    $scope.invoiceapprovData[idx].thccostaed = thccostaed.toFixed(2);;
                    $scope.invoiceapprovData[idx].tblcyfocost = tblcyfocost.toFixed(2);;
                    $scope.invoiceapprovData[idx].thccostusd = thccostusd.toFixed(2);;
                    
                    angular.forEach($scope.invoiceapprovData[idx].loadwisethc, function(value, index) {
                        
                        angular.forEach(distinctObjj, function(value1, index1) {
                            
                            if(index ==  value1){
                                accrualsthc = parseFloat(accrualsthc) + parseFloat(value.ACCURALTHC);
                            }
                            
                            
                        });
                        
                    });
                    
                    $scope.invoiceapprovData[idx].accrualsthc = accrualsthc.toFixed(2);
                    $scope.invoiceapprovData[idx].port_invoice_cost =  thccostaed.toFixed(2);
                    $scope.accrualsthc = accrualsthc.toFixed(2);
                    $scope.checkvalidate($scope.invoiceapprovData[idx]);
                }
               
            });
              
    }
    

//    $scope.confirmDialog = function() {
//        ngDialog.close();
//        $('#approveBtn').attr('disabled', true);
//        $http.get('app/disbursementinvoice/approve?purInvNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo + '&invoiceDate=' + $('#approvedDate').val()).success(function(data) {
//            debugger;
//            if (data.success) {
//                $location.path("/controlscreen/voyageProvisonalAllocation");
//                logger.logSuccess("Approved successfully");
//                var url = 'app/disbursementinvoice/print?invoiceNo=' + data.code;
//                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
//                wnd.print();
//                $('#approveBtn').attr('disabled', false);
//            } else {
//                logger.logError("Please try again later.");
//                $('#approveBtn').attr('disabled', false);
//            }
//        });
//    }
//
//    $scope.approve = function(puchaseInvoiceNo, purchaseInvoiceDate) {
//        debugger;
//        
//        $timeout(function() {
//            $('#invoiceApprovedDate').datetimepicker({
//                format : 'DD/MM/YYYY',
//                pickTime : false
//            });
//        }, 500);
//        $scope.approveVoyageProvisionalAlloc();
//    }
//
//    $scope.reject = function(puchaseInvoiceNo) {
//        $http.get('app/disbursementinvoice/reject?purInvNo=' + puchaseInvoiceNo).success(function(data) {
//            if (data.success) {
//                logger.logError("Rejected successfully");
//                $location.path("/controlscreen/voyageProvisonalAllocation");
//            }
//        }).error(function(data) {
//        });
//    }

    $scope.print = function(InvoiceNo) {
        var url = 'app/disbursementinvoice/print?invoiceNo=' + InvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    };

});
app.controller('transCRevenuereportCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.translo = {
        vessel : '',
        fromdate : '',
        voyage : '',
        todate : '',
        quotation : '',
        pol : '',
        pod : '',
        exvessel:'',
        exvoyage:''
    }
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.messageHeaderList=[];
    
    
    $scope.dropdown = function() {
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
        /*$http.post('app/transcontdetail/vessel').success(function(data) {
            $scope.vesselList = data.lCommonUtilityBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
        $('#fromdateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
        $("#fromdateDate").on("dp.change", function(e) {
            $scope.translo.fromdate = $("#fromdate").val();
        });

        $('#todateDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
        $("#todateDate").on("dp.change", function(e) {
            $scope.translo.todate = $("#todate").val();
        });
        
        
        
        $http.post('app/transRevRpt/reportDesign').success(function(data) {
            $scope.messageHeaderList  = data.headerList;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });


    }

    $scope.dropdown();
    $scope.portList = [];
    $scope.voyageList = [];
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            $scope.portList = [];
            $scope.translo.port = '';
            $scope.voyageList = [];
            $scope.translo.voyage = '';
        }
    });

    
    $scope.exportData = function() {
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
$scope.filename="TransRevenueReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.translo.filname="TransRevenueReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
       
        $scope.obj={
                
                bean:$scope.translo,
                ltransRevenueReportBean:$scope.rowCollection,
                headerList:$scope.messageHeaderList
                
        }
        
        $http.post('app/transRevRpt/exportExcel', $scope.obj).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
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
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyageport', newValue).success(function(data) {
                $scope.portList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            $scope.portList = [];
            $scope.translo.port = '';
        }
    });
    $scope.exvoyageList = [];
    $scope.$watch('translo.exvessel', function(newValue, oldValue) {
        $scope.translo.exvoyage = '';
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyage', newValue).success(function(data) {
                $scope.exvoyageList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {             
            $scope.exvoyageList = [];
            $scope.translo.exvoyage = '';
        }
    });
    $scope.rowCollection = [];
    $scope.submit = function() {

        console.log($scope.translo);

        $http.post('app/transRevRpt/search', $scope.translo).success(function(data) {
            $scope.rowCollection = data.ltransRevenueReportBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
 
    
    
    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.messageHeaderList.indexOf(obj);

        if (index != undefined) {
            $scope.messageHeaderList.splice(otherIndex, 1);            
            $scope.messageHeaderList.splice(index, 0, obj);
        }

        else if (index = "undefined") {
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
        }
    
        
    };
    $scope.reset=function(){
        $scope.translo = {
                vessel : '',
                fromdate : '',
                voyage : '',
                todate : '',
                quotation : '',
                pol : '',
                pod : '',
            }
        $scope.rowCollection = [];
    }
});





app.controller('tableCtrl', function($scope, $http, $filter, logger, $stateParams) {
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        /*
         * if
         * ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != '' &&
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode !=
         * undefined &&
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' &&
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode !=
         * undefined &&
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != '' &&
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode !=
         * undefined) { if($scope.purchaseInvoiceDataDft == undefined ||
         * $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft !=
         * 'YESDRT'){
         * $http.post('app/disbursementinvoice/checkDraft?acctHead='+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode+'&voyage='+newValue+'&port='+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode).success(function(result) {
         * if (result.success) { console.log("AMOUNT CHECK");
         * console.log(result); } else { console.log("AMOUNT CHECK");
         * console.log(result); if (result.message == "PA") {
         * logger.logError("Draft Saved as Partial! <br>Row
         * "+($scope.$index+1)+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode +"
         * <br>Draft No: " + result.code); }else{ logger.logError("Draft
         * Already Exists! <br>Row "+($scope.$index+1)+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode+" - "+
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode +"
         * <br>Draft No: " + result.code);
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount =
         * 0; checkDrf = false;
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode =
         * "";
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode =
         * "";
         * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode =
         * ""; } }
         * 
         * }).error(function(data) { console.log(data); }); } }
         */

        if (newValue != '' && newValue != undefined) {
            if (newValue == '10080001') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '10090004') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20020002' || newValue == '20020006') {
                // $scope.freightView = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20010001' || newValue == '10090017' || newValue == '10040004') {
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '10070002' || newValue == '10120001' || newValue == '10070004') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });

            } else if (newValue == '10070001') {
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20010004') {
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20010002') {
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '40070011') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = [];
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = true;
            }

        }

    });

    /* Voyage On Change............... */
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            if (newValue != '' && newValue != undefined) {
                debugger;
                var checkDrf = true;
                if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != "" && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined) {

                    // if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode
                    // == '50070007'){
                    var isSelect = $scope.estimatePartiallAllocation();
                    if (!isSelect) {
                        console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                        $http.post('app/disbursementinvoice/getEstAmount', $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                            console.log(data);
                            debugger;
                            if (data.estAmount != 0) {
                                if (checkDrf) {
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                                }
                            } else {
                                if (data.isApproved != 'N') {
                                    if (checkDrf) {
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                                    }
                                    if (data.actualEstAmt == 0) {
                                        if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050002' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050003' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050004' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050005' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050017') {
                                            logger.logError("Estimation amount not available !..");
                                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                        }

                                    } else {
                                        logger.logError("Estimation already allocated !..");
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                    }
                                    /*
                                     * if(data.actualEstAmt!= 0){
                                     * if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050001'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050002'
                                     * ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050003'
                                     * ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050004'
                                     * ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050005'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050017'){
                                     * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.actualEstAmt; }
                                     * }else{ logger.logError("Estimation amount
                                     * not available !.."); }
                                     */
                                } else {
                                    logger.logError("Estimation not approved for this port !..");
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                }

                                // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0.0;
                            }

                        }).error(function(data) {
                            logger.logError("Please try again later.");
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                        });
                    }
                    // }else{
                    $http.post('app/estimates/port', newValue).success(function(result) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = result;
                    }).error(function(data) {
                        logger.logError("Please try again later.");
                    });
                    // }
                } else {
                    logger.logError("Please select Account Name.");
                }

            } else {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = [];
            }

            if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != undefined) {
                $http.post('app/disbursementinvoice/checkDraft?acctHead=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + '&voyage=' + newValue + '&port=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode).success(function(result) {
                    if (result.success) {

                    } else {
                        if (result.message == "PA") {
                            logger.logError("Draft Saved as Partial! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                        } else {
                            logger.logError("Draft Already Exists! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            checkDrf = false;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                        }
                    }

                }).error(function(data) {
                    console.log(data);
                });
            }

        } else {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/estimates/port', newValue).success(function(result) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = result;
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
            }
        }
    });

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].currency', function(newValue, oldValue) {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            if (newValue != '' && newValue != undefined) {
                // get exchange rate for currency
                /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) */
                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                    if (data.success) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency = data.toCurrency;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = data.exchangeRate;
                        $scope.amountCalculationexchange(data.exchangeRate, [ $scope.$index ], $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                    } else {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = '';
                    }
                }).error(function(data) {
                });
            }

        }
    });

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
               // alert($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount);
                $scope.purchaseInvoiceData.estAmt = 0;
                $scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;

            }
        }
    });

    $scope.clearPartiallAllocation = function(indx) {

        indx++;
        // alert(indx);
        for (var i = indx; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
            // alert(i);
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].tcAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].bcAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount = 0;
        }
    }

    $scope.estimatePartiallAllocation = function() {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            debugger;
            var isSelect = false, first = true, first1 = false;
            var estAmt = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount;
            for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {

                if ($scope.$index != i && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].portCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].voyageCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode) {
                    if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status == 'P') {
                        if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount != '') {
                            if (first) {
                                estAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                                first = false;
                            }
                            if (estAmt > parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount)) {
                                estAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                            }
                        }
                        isSelect = true;
                    } else {
                        estAmt = 0;
                        break;
                    }
                }
            }
            if (isSelect) {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = estAmt;
            }
            return isSelect;

        }
    }
    /*
     * $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status',
     * function(newValue, oldValue) { if (newValue != '' && newValue !=
     * undefined) { var isSelect=$scope.estimatePartiallAllocation(); } });
     */

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
        // if($scope.purchaseInvoiceDataDft == undefined ||
        // $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft
        // != 'YESDRT'){
        var checkDrf = true;
        if (newValue != '' && newValue != undefined) {
            var isSelect = $scope.estimatePartiallAllocation();
            if (!isSelect) {
                console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                $http.post('app/disbursementinvoice/getEstAmount', $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                    console.log(data);
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                    debugger;
                    if (data.estAmount != 0) {
                        if (checkDrf) {
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                        }
                    } else {
                        if (data.isApproved != 'N') {

                            if (data.actualEstAmt == 0) {
                                if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050002' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050003' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050004' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050005' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050017') {
                                    logger.logError("Estimation amount not available !..");
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                }

                            } else {
                                logger.logError("Estimation already allocated !..");
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            }
                           
                        } else {
                            logger.logError("Estimation not approved for this port !..");
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                        }

                        // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0.0;
                    }

                }).error(function(data) {
                    logger.logError("Please try again later.");
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                });
            }

            if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != undefined) {
                $http.post('app/disbursementinvoice/checkDraft?acctHead=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + '&voyage=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + '&port=' + newValue).success(function(result) {
                    if (result.success) {
                        console.log("AMOUNT CHECK");
                        console.log(result);
                    } else {
                        console.log("AMOUNT CHECK");
                        console.log(result);
                        if ($stateParams.disbursementNo != result.code) {

                            if (result.message == "PA") {
                                logger.logError("Draft Saved as Partial! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                            } else {
                                logger.logError("Draft Already Exists! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                checkDrf = false;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                            }
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode
                            // = "";
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount
                            // = 0;

                        }
                    }

                }).error(function(data) {
                    console.log(data);
                });
            }

        }

        // }
    });

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (newValue == 'A') {
                $("#balanceAmount" + $scope.$index).attr("disabled", "disabled");
                $("#balanceAmount" + $scope.$index).val(0);

            } else {
                debugger;
                $("#balanceAmount" + $scope.$index).removeAttr("disabled");
                if ($("#bcAmount" + $scope.$index).val() != '' && $("#bcAmount" + $scope.$index).val() > 0) {
                    $("#balanceAmount" + $scope.$index).val($("#estAmount" + $scope.$index).val() - $("#bcAmount" + $scope.$index).val());
                }

            }
        }
    });
});


app.controller('tableCtrl1', function($scope, $http, $filter, logger, $stateParams) {
    $scope.purchaseInvoiceData.estAmt = 0;

    for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
        // alert($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount);
        $scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;
        console.log($scope.purchaseInvoiceData.estAmt);
         
    }
    $scope.purchaseInvoiceData.estAmtDifference =  $scope.purchaseInvoiceData.estAmt - $scope.purchaseInvoiceData.bcAmount;
});
