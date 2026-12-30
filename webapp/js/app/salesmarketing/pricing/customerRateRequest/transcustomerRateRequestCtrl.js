
'use strict';
app.controller('TransCRRListCtrl', function($scope, $rootScope,$state,  $http, logger, $timeout, $log, $localStorage,ngDialog, $modal, $location, $filter, utilsService,$window,TransCustRateReqService) {

        $scope.quotation = [];
        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.termsofshipmentList=[];
        
        $scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
    $scope.bulkModification = function(quotationNo) {
          $location.path("/tscustRateRequest/bulkmodified");
      }
    
        $scope.quotation = {
            quotationNo : '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            termsofshipment:'',
            poliso : '',
            podiso : '',
            isactive:true
        };
        $scope.generateSel=function(id){
            $("#"+id).multiselect({
                maxHeight: 200,   
                includeSelectAllOption: true,
                disableIfEmpty: true,
                enableCaseInsensitiveFiltering: true,
                onDropdownHide: function (event) {
                    
                }
              });
        }
        $scope.cleardata=function(id){
            $timeout(function() {
                $("#"+id).multiselect('deselectAll', false);
                $("#"+id).multiselect('updateButtonText');
                $("#"+id).multiselect('rebuild');
            
            }, 2, false);
        }
        $scope.generateSel('poliso_id');
        $scope.generateSel('podiso_id');
        $scope.excel = function() {
            var quotation=$scope.quotation;
            var d = new Date();
            var n = d.getMinutes();
            var s = d.getSeconds();
            var mon = Number(d.getMonth()) + 1;
            var day = d.getDate();
            var yr = d.getFullYear();
            var ms = d.getMilliseconds();
            $scope.searchObject = {
                    quotationNo : '',
                    mloshtname : '',
                    validFrom : '',
                    pod : '',
                    pol : '',
                    mlo : '',
                    validTo : '',
                    payerCode : '',
                    status:'',
                    filename:'',
                    type:'RRT',
                    poliso : '',
                    podiso : '',
                    isactive:true
                };

            $scope.filename = "TsCustomerRateReq" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

            $scope.searchObject.filename = "TsCustomerRateReq" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

            
                quotation.validFrom = $('#validFrom').val();
                quotation.validTo = $('#validTo').val();
                $scope.searchObject.status=quotation.status

              
                if (quotation.mloshtname != '' && quotation.mloshtname != null)
                    $scope.searchObject.mloshtname = quotation.mloshtname;

                if (quotation.quotationNo != '' && quotation.quotationNo != null)
                    $scope.searchObject.quotationNo = quotation.quotationNo;

                if (quotation.pod != '' && quotation.pod != null)
                    $scope.searchObject.pod = quotation.pod;

                if (quotation.pol != '' && quotation.pol != null)
                    $scope.searchObject.pol = quotation.pol;

                if (quotation.payer != '' && quotation.payer != null)
                    $scope.searchObject.payerCode = quotation.payer;

                if (quotation.validTo != '' && quotation.validTo != null)
                    $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

                if (quotation.validFrom != '' && quotation.validFrom != null)
                    $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
                
              /*  if (quotation.poliso != '' && quotation.poliso != null)
                    $scope.searchObject.poliso = quotation.poliso;

                if (quotation.podiso != '' && quotation.podiso != null)
                    $scope.searchObject.podiso = quotation.podiso;*/
                
                $scope.searchObject.podiso =$scope.checkundefined($scope.podiso)?'':$scope.podiso.join("','");
                $scope.searchObject.poliso =$scope.checkundefined($scope.poliso)?'':$scope.poliso.join("','");
                
               

                $scope.searchObject.isactive = quotation.isactive;
                TransCustRateReqService.setObject($scope.searchObject);
            $http.post('app/customerRateRequest/excelexport', $scope.searchObject).success(function(datas) {
                $('#exportXl').remove();
                $('.excelfile').append('<div id="exportXl"></div>');
                var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

                $('#exportXl').append(file);
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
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
        $scope.sendBulkMail=function(){
            var obj = $filter('filter')($scope.rowCollection, {
                 select :  true
             },true);
            
            if(obj==undefined || obj==null || obj.length==0 ){
                logger.logError("Please select atleast one Rate Req to send mail")
            }else{
                var isOpenModal = true;
             $scope.sendmaildata=obj;
                if (isOpenModal) {
                    ngDialog.close();
                    ngDialog.open({
                        template : 'transcustratereqbulkMail',
                        scope : $scope
                    });
                }
                 
            }
            
         }
         $scope.checkundefined=function(value){
             var invalid=false;
             if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
                 invalid=true;
             }
             return invalid;
             
         }
         $rootScope.bulkMail = function(emailid) {
             var msg="";
             if($scope.checkundefined(emailid)){
                 msg=msg+"<li>EMAIL :Field is required.</li>";
             }else{           
                 var emarr=emailid.split(",");
                 var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
                 angular.forEach(emarr, function(e, index) {    
                     if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                     {
                         msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                         
                     }
                 });          
              
             }
             
             if(!$scope.checkundefined(msg)){
               logger.logError(msg);
             }else{
                 $scope.input={
                         lQuotationBean: $scope.sendmaildata,
                         emailids:emailid
                 }
                 $http.post('app/transCustrateReq/sendBulkMail', $scope.input).success(function(datas) {
                    
                     if(datas.success==true){
                         logger.logSuccess("Mail Sent Successfully");
                     }else{
                         logger.logError(datas.message);
                     }
                     ngDialog.close();
                 }).error(function(data) {
                     logger.logError("Error Please Try Again");
                 });
               
             }
         }
         $scope.resetData = function() {
             $scope.quotation = {
                     quotationNo : '',
                     mloshtname : '',
                     validFrom : '',
                     pod : '',
                     pol : '',
                     mlo : '',
                     validTo : '',
                     termsofshipment:'',
                     poliso : '',
                     podiso : '',
                     isactive:true
                 };
             $scope.podiso='';
             $scope.poliso='';
                $scope.getTranslationList();
                $scope.cleardata('poliso_id');
                $scope.cleardata('podiso_id');
                $("#quotationNo .selectivity-single-select-input").val('');
            }
         
         $scope.clearData=function(obj){
             
             if(obj=='MLO'){
                 $scope.quotation.mloshtname='';
                 $('#mloshortname_id .selectivityId').click();
             }
             else if(obj=='POL'){
                 $scope.quotation.pol='';
                 $('#pol_id .selectivityId').click();
             }
             else if(obj=='POD'){
                 $scope.quotation.pod='';
                 $('#pod_id .selectivityId').click();
             }
             else if(obj=='PAYER'){
                 $scope.quotation.payerCode='';
                 $('#payer_id .selectivityId').click();
             }else if (obj == 'SLOTTYPE') {
                 $scope.transQuot.subslot = '';
                 $('#subslot_id .selectivityId').click();
             }else if(obj=='CURRENCY'){
            	$scope.transQuot.currencyCode='';
            	$('#currency_id .selectivityId').click();
        	 }
             
            
         }
          
        $scope.clearData=function(obj){
            
            if(obj=='quotation'){
                $scope.transQuot.quotationNo='';
                $('#quotation_id .selectivityId').click();
            }
            else if(obj=='mlo'){
                $scope.transQuot.mloshtname='';
                $('#mloshortname_id .selectivityId').click();
            }
            else if(obj=='pol'){
                $scope.transQuot.pol='';
                $('#pol_id .selectivityId').click();
            }
            else if(obj=='pod'){
                $scope.transQuot.pod='';
                $('#pod_id .selectivityId').click();
            }
            else if(obj=='shipment'){
                $scope.transQuot.shipment='';
                $('#shipment_id .selectivityId').click();
            }else if (obj == 'SLOTTYPE') {
                $scope.transQuot.subslot = '';
                $('#subslot_id .selectivityId').click();
            }else if(obj=='CURRENCY'){
            	$scope.transQuot.currencyCode='';
            	$('#currency_id .selectivityId').click();
        	 }

           
           
        }
         $('#validFromDate').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            })
            $('#validToDate').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime: false
            })

        $scope.getTranslationListUtil = function(limit, offset) {
            var url = 'app/transCustrateReq/list?limit=' + limit + '&offset=' + offset;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushTranslationListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
        };

        
        $scope.addQuotation = function(quotationNo) {
            $location.path("/transCustrateReq/addQuotation/" + quotationNo , {}, { reload: true });
        }
         
        $scope.pushTranslationListUtil = function(data) {
            if (utilsService.isUndefinedOrNull(data.lQuotationBean)) {

                $scope.showEmptyLabel = true;

            } else {

                $scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);

            }
        };
        
        $scope.search = function(quotation) {
            console.log(quotation);
            $scope.searchObject = {
                quotationNo : '',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                status:'',
                poliso:'',
                podiso:'',
                isactive:true
            };

            quotation.validFrom = $('#validFrom').val();
            quotation.validTo = $('#validTo').val();
            $scope.searchObject.status=quotation.status

            $scope.rowCollection = [];
            if (quotation.mloshtname != '' && quotation.mloshtname != null)
                $scope.searchObject.mloshtname = quotation.mloshtname;

            if (quotation.quotationNo != '' && quotation.quotationNo != null)
                $scope.searchObject.quotationNo = quotation.quotationNo;

            if (quotation.pod != '' && quotation.pod != null)
                $scope.searchObject.pod = quotation.pod;

            if (quotation.pol != '' && quotation.pol != null)
                $scope.searchObject.pol = quotation.pol;

            if (quotation.payer != '' && quotation.payer != null)
                $scope.searchObject.payerCode = quotation.payer;

            if (quotation.validTo != '' && quotation.validTo != null)
                $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

            if (quotation.validFrom != '' && quotation.validFrom != null)
                $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
            
          /*  if (quotation.poliso != '' && quotation.poliso != null)
                $scope.searchObject.poliso = quotation.poliso;

            if (quotation.podiso != '' && quotation.podiso != null)
                $scope.searchObject.podiso = quotation.podiso;*/
            
            $scope.searchObject.podiso =$scope.checkundefined($scope.podiso)?'':$scope.podiso.join("','");
            $scope.searchObject.poliso =$scope.checkundefined($scope.poliso)?'':$scope.poliso.join("','");
            
           
            
            $scope.searchObject.isactive = quotation.isactive; 
            TransCustRateReqService.setObject($scope.searchObject);
            console.log($scope.searchObject);
            $http.post('app/transCustrateReq/search', $scope.searchObject).success(function(data) {
                if (data.success == true) {
                    $scope.pushTranslationListUtil(data);
                } else {

                    $scope.showEmptyLabel = true;

                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    
        

        $scope.getTranslationList = function() {
            console.log('inside');
            $scope.showEmptyLabel = false;
            $scope.offsetCount = 0;
            $scope.limitCount = 1000;
            $scope.rowCollection = [];
            var start = new Date().getTime();
            var url = 'app/transCustrateReq/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushTranslationListUtil(data);
                } else {

                    $scope.showEmptyLabel = true;

                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
                console.log('Execution time: ' + time);
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

            console.log($scope.quotation);
        };
      
        
    
        $scope.setData = function(obj) {
            debugger;
            if (angular.isDefined(obj)) {
                $('#validFrom').val(obj.validFrom);
                $('#validTo').val(obj.validTo);
                $scope.quotation.validFrom = obj.validFrom;
                $scope.quotation.validTo = obj.validTo;
                $scope.quotation.mloshtname = obj.mloshtname;
                $scope.quotation.sector = obj.sector; 
                $scope.quotation.pol = obj.pol;
                $scope.quotation.pod = obj.pod; 
                 $scope.quotation.isactive = obj.isactive;
                $("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
                $scope.quotation.quotationNo = obj.quotationNo;
                $scope.quotation.isactive = obj.isactive;
                 $scope.quotation.poliso = obj.poliso;
                 $scope.quotation.podiso = obj.podiso;
                 $scope.quotation.sectorcompany = obj.sectorcompany;
                 $scope.quotation.status=obj.status
                 
                 $('#poliso_id').multiselect('select',$scope.checkundefined(obj.poliso)?'':obj.poliso.split("','").map(function(e) {return 'string:' + e}));
                 $('#podiso_id').multiselect('select',$scope.checkundefined(obj.podiso)?'':obj.podiso.split("','").map(function(e) {return 'string:' + e}));            
                 $scope.poliso = $scope.checkundefined(obj.poliso)?[]:obj.poliso.split("','");
                 $scope.podiso =$scope.checkundefined(obj.podiso)?[]:obj.podiso.split("','");
                
                 
             }
        }
        $scope.getData = function() {
debugger;
            var obj = TransCustRateReqService.getObject();        
          
            if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                    || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') 
                    || (angular.isDefined(obj.pod) && obj.pod != '')
                    || (angular.isDefined(obj.validTo) && obj.validTo != '')  || (angular.isDefined(obj.poliso) && obj.poliso != '')
                    || (angular.isDefined(obj.podiso) && obj.podiso != '')
                   ) {

                $scope.setData(obj);
                $scope.search($scope.quotation);
            } else {
//                $scope.getTranslationList();
                TransCustRateReqService.setObject($scope.quotation);
            }

        };
        $scope.getData();
        /** ********Add,Edit and Delete******** */

        $scope.deleteRow = function(quotationNo, index) {

            ngDialog.openConfirm().then(function() {
                var myURL = 'app/transCustrateReq/delete';
                $http({
                    url : myURL,
                    data : quotationNo,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                       // $scope.rowCollection.splice(index, 1);
                        angular.forEach( $scope.rowCollection, function(row, idx) {
                            if(row.quotationNo==quotationNo){
                                $scope.rowCollection.splice(idx, 1);
                            }
                          
                        });
                        logger.logSuccess("T/S Customer Rate Req Deleted Successfully");
                        $state.reload();
                    } else {
                        logger.logSuccess("Error in Delete Quotation!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Quotation!");
                });
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });

        
        };

    

        $scope.addMode = false;
        $scope.addData = function() {
            $location.path("/tscustRateRequest/add" , {}, { reload: true });
        };
        
        $scope.addDataIso = function() {
            $location.path("/tscustRateRequest/addiso");
        };
        
        $scope.custView = function(quotationNo) {
            $location.path("/tscustRateRequest/viewres/"+quotationNo, {}, { reload: true });
        };
        
        
       
          $scope.view=function(quotationNo){           
           $location.path("/tscustRateRequest/view/"+quotationNo, {}, { reload: true });
          }
          $scope.copyRow = function(quotationNo) { 
              $location.path("/tscustRateRequest/copy/" + quotationNo);     
              }
        $scope.editRowBtn=function(quotationNo){
          $location.path("/tscustRateRequest/edit/"+quotationNo, {}, { reload: true });
        }
        
        
            
        $scope.statusList=[];
        $scope.getStatus = function() {
            var data = {};
            data["id"] = "WAITING";
            data["text"] = "WAITING";
            $scope.statusList.push(data);
            data = {};
            data["id"] = "ACCEPTED";
            data["text"] = "ACCEPTED";
            $scope.statusList.push(data);
            data = {};
            data["id"] = "REJECTED";
            data["text"] = "REJECTED";
            $scope.statusList.push(data);
            
            

        }
        $scope.getStatus();
            
            $scope.polPort=[];
            $scope.getDropdownvalue = function() {
                $http.get('app/customerRateRequest/polport').success(function(datas) {
                    $scope.polPort = datas.commonUtilityBean;
                  
                    var templist=[];
                    $http.get('app/commonUtility/mlomaster').success(function(datas) {
                        $scope.defaultdata = datas.commonUtilityBean;
                        
                        angular.forEach($scope.defaultdata, function(list, index) {
                            var text = list.text;
                            list.id = list.id;
                            list.text = text+'-'+list.id ;
                            templist.push(list);
                        });
                        $scope.mlomastershortname = templist;
                $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
                    $scope.portiso = datas;
                    $scope.cleardata('poliso_id');
                    $scope.cleardata('podiso_id');
                    $http.get('app/TransQuot/getPod').success(function(datas) {
                        $scope.port = datas;
                    var obj = TransCustRateReqService.getObject();        
                    
                    if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                            || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') 
                            || (angular.isDefined(obj.pod) && obj.pod != '')
                            || (angular.isDefined(obj.validTo) && obj.validTo != '')  || (angular.isDefined(obj.poliso) && obj.poliso != '')
                            || (angular.isDefined(obj.podiso) && obj.podiso != '')
                           ) {

                        $scope.setData(obj);
                        $scope.search($scope.quotation);
                    }
                }).error(function(data) {

                });
             
              
             
                }).error(function(data) {

                });

             
                }).error(function(data) {

                });
                }).error(function(data) {

                });
                $scope.getTranslationList();
                $scope.companydetails={};
                $http.get('app/commonUtility/companyName').success(function(datas) {
                    $scope.companydetails = datas;
                    
                }).error(function(datas) {
             });
            }


            $scope.quotationDropDown=function(){
                
                $('#quotationNo').selectivity({
                    ajax : {
                        url : 'app/transCustrateReq/getQuotation',
                        dataType : 'json',
                        minimumInputLength : 3,
                        quietMillis : 250,
                        params : function(term, offset) {
                            return {
                                quotation : term,
                                
                                page : 1 + Math.floor(offset / 30)
                            };
                        },
                        processItem : function(item) {
                            return {
                                id : item.id,
                                text : item.text
                            };
                        },
                        results : function(data, offset) {
                            return {
                                results : data.lQuotationBean,
                                more : (offset + data.lQuotationBean.length > data.total_count)
                            };
                        }
                    },
                    allowClear : true,
                    showSearchInputInDropdown : false,
                    placeholder : ' ',
                    templates : {
                        resultItem : function(item) {
                            return (

                            '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                            );
                        }
                    }
                });
                
            }
                $scope.quotationDropDown();
                $('#quotationNo').on('selectivity-selected', function(obj) {
                    $scope.quotation.quotationNo = obj.id;
                });
        $scope.getDropdownvalue();
    

    });

app.controller('TransCRRCopyCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {


    var colHeaderList =[];
       $scope.edit = false;
       $scope.quotationTypeList = [];
       $scope.termsofshipmentList = [];
       $scope.payerList = [];
       $scope.vesselList = [];
       $scope.portpotList = [];
       $scope.porttList = [];
       $scope.voyageList = [];
	$scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
       $scope.id = $stateParams.quotationId;

       $scope.doubleshowTable = function(index, row) {

           var n = $("#handsondiv" + index).css("display");
           if (n == 'none') {
               $("#handsondiv" + index).css("display", "block");
               $scope.addindex = index;
           } else if (n == 'block') {

               $("#handsondiv" + index).css("display", "none");
           }

       }
       $http.post('app/dashboard/getUserObj').success(function(datas) { 
           $scope.userDetails=datas;
       }).error(function(datas) {
       });
       
       $scope.slotList = [];    
       $http.get('app/Quotation/getSlot').success(function(datas) {
          
           $scope.slotList = datas.lQuotationBean;
           console.log($scope.slotList);
       }).error(function(data) {

       });
     
   $scope.clearData=function(obj){
           
           if(obj=='MLO'){
               $scope.transQuot.mlo='';
               $('#mlo_id .selectivityId').click();
           }
         
           else if(obj=='PAYER'){
               $scope.transQuot.payerName='';
               $('#payerName_id .selectivityId').click();
           }
           else if(obj=='QUOTYPE'){
               $scope.transQuot.quotationType='';
               $('#quotationType_id .selectivityId').click();
           } else if(obj=='PHCPAYER'){
               $scope.transQuot.phcPayer='';
               $('#phcPayer_id .selectivityId').click();
           }else if (obj == 'SLOTTYPE') {
               $scope.transQuot.subslot = '';
               $('#subslot_id .selectivityId').click();
           }else if(obj=='CURRENCY'){
            	$scope.transQuot.currencyCode='';
            	$('#currency_id .selectivityId').click();
        	 }
           
          
       }
       
       $scope.copyQuot = function(index, row) {
           var idx = index - 1;
           
           if(row.termsofshipment!='' && row.termsofshipment!=undefined  &&  row.termsofshipment != $scope.transQuot.chargesDetails[idx].termsofshipment){
               logger.logError("ROW " +(index +1)+" Terms Of Shipment should be "+$scope.transQuot.chargesDetails[idx].termsofshipment);
               return false;
           }
           var warning="Please select required fields before  copy";
           var invalid=false;
           
           if(row.pol == undefined || row.pol == '' || row.pol == 'null' || row.pol == null   ){
               warning =warning+"<li>POL</li>"
               invalid=true;
               }          
           if(row.fpod == undefined || row.fpod == '' || row.fpod == 'null' || row.fpod == null){
               warning =warning+"<li>POL</li>"
               invalid=true;
           } if(row.potList.length != $scope.transQuot.chargesDetails[idx].potList.length){
               warning =warning+"<li>Number of POT in Row "+idx+" Should be same in Row "+index+" </li>";
               vinvalid=true;
           }else{            
               angular.forEach(row.potList, function(potList, findex) {
                   if(potList.pot  == undefined || potList.pot  == '' || potList.pot == 'null' || potList.pot  == null){
                       warning =warning+"<li>POT </li>";
                       invalid=true;
                   }
               });
           }
         
           if(invalid){
               logger.logError(warning);
           }else{
               
               
               
               $scope.curhand=angular.copy($("#handson0"  +  index).handsontable("getData"));            
               $scope.nethand=angular.copy($("#handson0"  +  idx).handsontable("getData"));
               
               $scope.temp=[];
               
               angular.forEach($scope.nethand, function(hand, hidx) {              
                  if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1){
                      var obj = $filter('filter')($scope.curhand, {
                          Type : hand.Type
                      },true);
                      
                      if(obj ==undefined || obj.length == 0){
                          $scope.curhand.push(hand);
                          
                          $scope.curhand.move($scope.curhand.length-1,hidx);
                      }
                      
                     
                  }
                   
                   
               });
               if($scope.curhand.length == $scope.nethand.length){
                   angular.forEach($scope.nethand, function(hand, hidx) {  
                       
                       $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                       $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                       $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                       $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                       $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                       $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                       $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                       
                   });
                   
                   

                   $("#handson0"  +  index).handsontable("loadData", angular.copy($scope.curhand));
               }
             
               
               angular.forEach(row.potList, function(potList, poridx) {

                   var pot=poridx+1;
                   $scope.curhand=angular.copy($("#handson"+pot  +  index).handsontable("getData"));            
                   $scope.nethand=angular.copy($("#handson"+pot +  idx).handsontable("getData"));
                   
                   angular.forEach($scope.nethand, function(hand, hidx) {              
                      if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1 ){
                          var obj = $filter('filter')($scope.curhand, {
                              Type : hand.Type
                          });
                          
                          if(obj ==undefined || obj.length == 0){
                              $scope.curhand.push(hand);
                              
                              $scope.curhand.move($scope.curhand.length-1,hidx);
                          }
                      }
                       
                       
                   });
                   if($scope.curhand.length == $scope.nethand.length){
                       angular.forEach($scope.nethand, function(hand, hidx) {  
                           
                           $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                           $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                           $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                           $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                           $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                           $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                           $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                           
                       });
                       

                       $("#handson"+pot   +  index).handsontable("loadData", angular.copy($scope.curhand));
                   }
                 
                   
                   
               });
               
               
               
               $scope.sumofhandson(row.potList, index);
             
               
           }
               
              

          
       }

       Array.prototype.move = function(from,to){
           this.splice(to,0,this.splice(from,1)[0]);
           return this;
         };
         $scope.phcpayerList =[];
       $scope.transQuot = {
           dataOfIssues : '',
           mlo : '',
           remarks : '',
           payerName : '',
           currencyCode:'',
           vessel : '',
           voyage : '',
           quotationType : '',  
           chargesDetails : [],
           allinrate:true,
           phcPayer:'',
           custEmailId:'',
           prmoc:false,
           tsJalAc:false,
           containerType:'',
           containerTypeBilling:'',
           teus:0,
           projVolume:0,
           files:[]
       }
       $scope.checkundefined=function(value){
           var invalid=false;
           if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
               invalid=true;
           }
           return invalid;
           
       }
       $rootScope.uploadFile = function(element) {
           $scope.excelfile = element.files[0];
       }
       $scope.files=[];
       $scope.transQuot.files=[];
       $scope.adduploadfiles=function(){
           var obj = [];
           
           if($scope.checkundefined($scope.excelfile)){
               logger.logError("Please select the file");
           }else{
               obj = $filter('filter')($scope.transQuot.files, {
                   filename :  $scope.excelfile.name
               },true);
           }
           
           if(obj!=undefined && obj.length>0){
               logger.logError($scope.excelfile.name +" same file already added");
           }else{            
               $scope.files.push($scope.excelfile) ;           
               $scope.transQuot.files.push({filename:$scope.excelfile.name,filepath:'',quotation:''});
             
           
              
           }
          
       }
       $scope.deleteuploadfiles=function(filename){
           $scope.tempfiles=[];
           $scope.tempfilename=[];
           angular.forEach($scope.files, function(row, index) {
               if(filename != row.name){
                   $scope.tempfiles.push(row);
               }
               
           });
           
           angular.forEach($scope.transQuot.files, function(row, index) {
               if(filename != row.filename){
                   $scope.tempfilename.push(row);
               }
               
           });
           $scope.files=$scope.tempfiles;
           $scope.transQuot.files=$scope.tempfilename;
           
       }

       $scope.downloadNewFile = function(id) {
           $("#tbnewExport"+id).bind('click', function() {
               //  alert('clicked');

           });
           $("#tbnewExport"+id).simulateClick('click');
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
       $scope.disabled=false;
       $scope.tsthccost =[];
       $scope.sinports =[];
       $http.get('app/transCustrateReq/transThcCost').success(function(datas) {
           $scope.tsthccost = datas.ldata;
       }).error(function(data) {

       });
       
       $http.get('app/transCustrateReq/sinports').success(function(datas) {
           $scope.sinports = datas.commonUtilityBean;
       }).error(function(data) {

       });
       $scope.edittransData = function() {

           $scope.getQuotationType();
           $scope.getTermsOfShipment();
           //  $scope.getMloList();
           $scope.voyagefunc($scope.voyageList);
           $scope.vesselfunc($scope.vesselList);
           $http.get('app/customerRateRequest/polport').success(function(datas) {
               $scope.polPort = datas.commonUtilityBean;

           $http.get('app/Quotation/getPayer').success(function(datas) {
               $scope.phcpayerList = datas;
           $http.get('app/TransQuot/getVessel').success(function(datas) {
               $scope.vesselList = datas;
               $scope.defaultvesselList = angular.copy($scope.vesselList);
               $scope.vesselfunc($scope.vesselList);

               $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                   $scope.mloList = datas.lQuotationBean;

                   $http.get('app/TransQuot/getPod').success(function(datas) {
                       $scope.portList = datas;

                       $http.get('app/TransQuot/getPotPort').success(function(datas) {
                           $scope.portpotList = datas;

                           $http.get('app/TransQuot/handsonData').success(function(datas) {
                               if (datas.success == true) {
                                   var data = datas.ldata;
                                   $scope.surcharge = data[0].surchargeDefault;
                                   $scope.surchargesData = data[0].surchargeDefault;
                                   $scope.defaultdata = angular.copy($scope.surchargesData);
                                   $scope.container = data[0].container;
                                   $scope.getSurchargeNOTDefault = data[0].surcharge;
                                   $scope.accountheadData = data[0].accountheaddata;
                                   $http.post('app/transCustrateReq/edit', $scope.id).success(function(datas) {

                                       $scope.transQuots = datas.lTransQuotBean[0];

                                       $scope.transQuot.mloName = $scope.transQuots.mloName;
                                       $scope.transQuot.mlo = $scope.transQuots.mlo;

                                       $scope.transQuot.dataOfIssues = $scope.transQuots.dataOfIssue;
                                       $scope.transQuot.payerName = $scope.transQuots.payername;
									   $scope.transQuot.currencyCode = $scope.transQuots.currencyCode;
                                       $scope.transQuot.remarks = $scope.transQuots.remarks;
                                       $scope.transQuot.vessel = $scope.transQuots.vessel;
                                       $scope.transQuot.voyage = $scope.transQuots.voyage;
                                       $scope.transQuot.approveby=$scope.transQuots.approveby;
                                       $scope.transQuot.updateHistory=$scope.transQuots.updateHistory;
                                       $scope.transQuot.allinrate=$scope.transQuots.allinrate;
                                       $scope.transQuot.phcPayer = $scope.transQuots.phcPayer;  
                                       $scope.transQuot.custEmailId = $scope.transQuots.custEmailId;  
                                       $scope.transQuot.teus = $scope.transQuots.teus;
                                       $scope.transQuot.projVolume=$scope.transQuot.projVolume;
                                       $scope.transQuot.containerType= $scope.transQuots.containerType; 
                                       $scope.transQuot.containerTypeBilling= $scope.transQuots.containerTypeBilling; 
                                       $scope.transQuot.subslot = $scope.transQuots.subslot;
                                       $scope.transQuot.files = [];
                                       var today = new Date();
                                       var dd = today.getDate();
                                       var mm = today.getMonth() + 1;

                                       var yyyy = today.getFullYear();
                                       if (dd < 10) {
                                           dd = '0' + dd
                                       }
                                       if (mm < 10) {
                                           mm = '0' + mm
                                       }
                                       var today = dd + '/' + mm + '/' + yyyy;
                                       $scope.transQuot.dataOfIssues = today;
                                       
                                       $('#vessel_id').selectivity('value',[]);
                                       $('#voyage_id').selectivity('value',[]);
                                       if ($scope.transQuot.vessel != '' && $scope.transQuot.vessel != 'undefined') {
                                       $('#vessel_id').selectivity('value', $scope.transQuot.vessel.split(','))
                                       $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                   
                                           $http.get('app/commonUtility/voyageList?vesselCode='+$scope.transQuots.vessel.split(",").join("','")).success(function(datas) {
                                               $scope.voyageList = datas;
                                               $scope.voyagefunc($scope.voyageList);
                                               $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                           }).error(function(data) {

                                           });
                                       }

                                       $scope.transQuot.quotationType = $scope.transQuots.quotationType;
                                       $scope.transQuot.prmoc=$scope.transQuots.prmoc;
                                       $scope.transQuot.tsJalAc=$scope.transQuots.tsJalAc;
                                       $scope.transQuot.containerType=$scope.transQuots.containerType;
                                       $scope.transQuot.containerTypeBilling= $scope.transQuots.containerTypeBilling; 
                                       angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {
                                           var table = {
                                               select : '',
                                               service : chargesDetail.sectorCode,
                                               pol : chargesDetail.pol,
                                               potList : chargesDetail.potList,
                                               fpod : chargesDetail.pod,
                                               subValidfrom : new Date(),
                                               subValidTo : new Date(),
                                               subValidfroms : chargesDetail.validFrom,
                                               subValidTos : chargesDetail.validTill,
                                               dateFrom : 'subValidfrom' + index,
                                               dateTo : 'subValidTo' + index,
                                               rowheader : [],
                                               handson : chargesDetail.handson,
                                               termsofshipment : chargesDetail.termsofshipment,
                                               qty1:chargesDetail.qty1,
                                               qty2:chargesDetail.qty2,
                                               qty3:chargesDetail.qty3,
                                               rate1:chargesDetail.rate1,
                                               rate2:chargesDetail.rate2,
                                               rate3:chargesDetail.rate3,
                                               pricingremarks:chargesDetail.pricingremarks
                                           }
                                           $scope.transQuot.chargesDetails.push(table);
                                       });

                                       // $scope.transQuot.paymentTerms =
                                       // obj.item.paymentTerms;
                                       $http.post('app/Quotation/getPayerForMLO', $scope.transQuots.mlo).success(function(datas) {
                                           $scope.payerList = datas;
                                           $scope.transQuot.payerName = $scope.transQuots.payerName;
                                       }).error(function(data) {

                                       });

                                       $http.get('app/commonUtility/getSector').success(function(datas) {
                                           $scope.sectorList = datas.commonUtilityBean;
                                           angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {

                                               $('#subValidToDate' + index).datetimepicker({
                                                   format : 'DD/MM/YYYY',
                                                   pickTime : false,
                                                   minDate: "01/01/2015"
                                               })
                                               $("#subValidToDate" + index).on("dp.change", function(e) {
                                                   var from = $("#subValidfrom" + index).val();
                                                   var date = from.split("/");
                                                   from = new Date(date[2], date[1] - 1, date[0]);
                                                   var to = e.date._d;
                                                   if (to < from) {
                                                       logger.logError("Please Select Valid To greater then  Valid From");
                                                       $("#subValidTo" + index).val('')
                                                   }

                                               });
                                               $('#subValidfromDate' + index).datetimepicker({
                                                   format : 'DD/MM/YYYY',
                                                   pickTime : false,
                                                   minDate: "01/01/2015"
                                               })
                                               $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                   var to = $("#subValidTo" + index).val();
                                                   var date = to.split("/");
                                                   to = new Date(date[2], date[1] - 1, date[0]);

                                                   var from = e.date._d;
                                                   if (to < from) {
                                                       logger.logError("Please Select Valid From less then  Valid To");
                                                       $("#subValidfrom" + index).val('')
                                                   }

                                               });

                                               var serviceList = chargesDetail.serviceList;
                                               hideActivePapers('0' + index, 'handson', chargesDetail.handson[0]['handson0' + index], $scope.container, chargesDetail.potList, index);
                                               $('#handson0' + index).css("z-index", 999999);
                                               var total = angular.copy($scope.container);
                                               total[0] = "TYPE OF CHARGES (TOTAL)";
                                               hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList, index);

                                               var colHeaderList = []
                                               colHeaderList = $("#handson0" + index).handsontable("getColHeader");
                                               if (colHeaderList != undefined && colHeaderList.length > 0 && chargesDetail.potList.length > 0) {
                                                   colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                                                   $("#handson0" + index).handsontable("updateSettings", {
                                                       colHeaders : colHeaderList
                                                   });
                                               } else {
                                                   if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                       colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.pod + ")";
                                                       $("#handson0" + index).handsontable("updateSettings", {
                                                           colHeaders : colHeaderList
                                                       });
                                                   }

                                                   $scope.sumofhandson(chargesDetail.potList, index);
                                               }

                                               colHeaderList = $("#handsonresult" + index).handsontable("getColHeader");
                                               if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                   colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                                                   $("#handsonresult" + index).handsontable("updateSettings", {
                                                       colHeaders : colHeaderList
                                                   });
                                               }

                                               $('#service0' + index).selectivity({
                                                   allowClear : true,
                                                   items : $scope.sectorList,
                                                   placeholder : '',
                                                   showSearchInputInDropdown : false
                                               })
                                               if (serviceList.length >= 1) {

                                                   $('#service0' + index).selectivity('val', serviceList[0]);
                                               }

                                               angular.forEach(chargesDetail.potList, function(potList, potindex) {

                                                   var idx = potindex + 1;
                                                   $('#handson' + idx + "" + index).css("z-index", $('#handson' + idx + "" + index).css("z-index") - 1000);
                                                   hideActivePapers(idx + "" + index, 'handson', chargesDetail.handson[0]['handson' + idx + "" + index], $scope.container, chargesDetail.potList, index);

                                                   var idxs = idx + 1;
                                                   $('#service' + idx + "" + index).selectivity({
                                                       allowClear : true,
                                                       items : $scope.sectorList,
                                                       placeholder : '',
                                                       showSearchInputInDropdown : false
                                                   })

                                                   if (serviceList.length >= idx) {

                                                       $('#service' + idx + index).selectivity('val', serviceList[idx]);
                                                   }

                                                   if (potindex == chargesDetail.potList.length - 1) {
                                                       colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                           colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.pod + ")";
                                                           $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                               colHeaders : colHeaderList
                                                           });
                                                       }

                                                   } else {
                                                       colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                           colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.potList[potindex + 1].pot + ")";
                                                           $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                               colHeaders : colHeaderList
                                                           });
                                                       }

                                                   }

                                               });

                                           });
                                       }).error(function(data) {
                                           logger.logError("Error Please Try Again");
                                       });

                                   });
                               }
                           }).error(function(data) {

                           });
                       }).error(function(data) {

                       });

                   }).error(function(data) {

                   });
               }).error(function(data) {

               });

           }).error(function(data) {

           });
           
           }).error(function(data) {

           });
           
           }).error(function(data) {

           });
       }
       $scope.checkdataexist = function(port, value) {
          

           var filtereThc = $filter('filter')($scope.accountheadData, {
               text : value
           });

           if (filtereThc == undefined || filtereThc.length == 0) {
               return false;
           } else {
               return true;
           }

       }
       $scope.removePort = function(portList, indx, table) {
           var lenth = $scope.transQuot.chargesDetails[indx].potList.length - 1;
           var data = [];
           angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(obj, index) {
               if (index != lenth) {
                   data.push(obj);
               }
           });
           $scope.transQuot.chargesDetails[indx].potList = data;
           var fpod = $scope.transQuot.chargesDetails[indx].fpod;
           var pol = $scope.transQuot.chargesDetails[indx].pol;

           lenth = $scope.transQuot.chargesDetails[indx].potList.length;
           if ($scope.transQuot.chargesDetails[indx].potList.length != undefined && $scope.transQuot.chargesDetails[indx].potList.length > 0) {

               angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                   if (potList.pot != '') {
                       var index = $scope.$parent.$parent.$index;
                       var len = $scope.transQuot.chargesDetails[indx].potList.length;

                       var idxs = idx + 1;

                       if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                           var colHeaderList = []
                           colHeaderList = $("#handson" + len + indx).handsontable("getColHeader");
                           if (colHeaderList != undefined && colHeaderList.length > 0) {
                               colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[len - 1].pot + '-' + fpod + ")";
                               $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                   colHeaders : colHeaderList
                               });
                           }
                       } else if (idx != len - 1) {
                           var idxs = idx + 1;
                           var colHeaderList = []
                           colHeaderList = $("#handson" + idxs + indx).handsontable("getColHeader");
                           if (colHeaderList != undefined && colHeaderList.length > 0) {
                               colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[idx].pot + '-' + $scope.transQuot.chargesDetails[indx].potList[idxs].pot + ")";
                               $("#handson" + idxs + indx).handsontable("updateSettings", {
                                   colHeaders : colHeaderList
                               });
                           }
                       }

                   }
               });

               var colHeaderList = []
               colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
               if (colHeaderList != undefined && colHeaderList.length > 0) {
                   colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.transQuot.chargesDetails[indx].potList[0].pot + ")";
                   $("#handson0" + indx).handsontable("updateSettings", {
                       colHeaders : colHeaderList
                   });
               }

               var length = $scope.transQuot.chargesDetails[indx].potList.length;

               $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));
               angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                   var idxs = idx + 1

                   $("#handson" + idxs + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + indx).handsontable("getData"), potList.pot));

               });

               if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {
                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                       var idex = idx + 1;
                       if (potList.pot != '') {
                           if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }

                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }

                       }

                   });
                   if (pol != '' && pol != null && pol != 'null') {

                       if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                           $scope.transQuot.chargesDetails[indx].pol = '';
                           return false;
                       }
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                   }

               } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY' 
                   || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                       || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {

                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                       var idex = idx;
                       if (potList.pot != '') {

                           if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }

                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }

                       }

                   });

                   if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                       $scope.transQuot.chargesDetails[indx].fpod = '';
                       return false;
                   }
                   $("#handson" + length + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Loading"));
                   $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Discharge"));

               } else if ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FIFO' ||  $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/TK') {
                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                       if (potList.pot != '') {

                           if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }
                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {

                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }
                       }

                   });
               }
               $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);

           } else {
               $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

               colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
               if (colHeaderList != undefined && colHeaderList.length > 0) {
                   colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].pol + '-' + $scope.transQuot.chargesDetails[indx].fpod + ")";
                   $("#handson0" + indx).handsontable("updateSettings", {
                       colHeaders : colHeaderList
                   });
               }

               var pol = $scope.transQuot.chargesDetails[indx].pol;
               var fpod = $scope.transQuot.chargesDetails[indx].fpod;
               if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {

                   if (pol != '' && pol != null && pol != 'null') {

                       $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

                       if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                           $scope.transQuot.chargesDetails[indx].pol = '';
                           return false;
                       }
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                   }

               } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY'
                   || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                       || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {
                   $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), fpod));

                   if (fpod != '' && fpod != null && fpod != 'null') {
                       if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                           $scope.transQuot.chargesDetails[indx].fpod = '';
                           return false;
                       }

                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Discharge"));
                   }

               }

               $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);
           }
       }
       $scope.removeHandsonchange = function(data, port) {
           var list = [];
           angular.forEach(data, function(row, index) {
               if (row.Type != null) {
                   if (row.Type.indexOf("T/S THC ") == -1) {
                       list.push(row);
                   }
               } else {
                   list.push(row);
               }

           });
           return list;
       }
       $scope.addHandsonchange = function(index,data, port, Type) {

           var filtereslab = $filter('filter')($scope.portList, {
               portCode : port
           });

           var value = "T/S THC " + filtereslab[0].portDesc;
           var exist = false;
           var list = [];
           var typeval
           if (Type != undefined && Type != "" && Type != null && Type != "null") {
               typeval = "-" + Type.toUpperCase();
           }
           var newdate = {
               "Type" : value + typeval,
               "M20" : 0.00,
               "M40" : 0.00,
               "M45" : 0.00,
               "D20" : 0.00,
               "D40" : 0.00,
               "D45" : 0.00,
               "nilvalues":''

           }
           var singaport=false;
           
           var sinportspol = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].pol
           },true);
           
           var sinportsfpod = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].fpod
           },true);
           
           if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                   || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
               singaport=true;
           }
           
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   
                   var sinportspot = $filter('filter')($scope.sinports, {
                       id : row.pot
                   },true);
                   
                   if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                       singaport=true;                       
                   }

               });
           }
         /*  if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
               || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].pol=='PSA'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
               singaport=true;
           }
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                       singaport=true;                       
                   }

               });
           }*/
           
           if(singaport){
               
               var filtereslab = $filter('filter')($scope.tsthccost, {
                   ACCOUNT_HEAD : value
               });
               if(filtereslab!=undefined && filtereslab.length>0){
                   newdate = {
                           "Type" : value + typeval,
                           "M20" : filtereslab[0].m20,
                           "M40" :filtereslab[0].m40,
                           "M45" : filtereslab[0].m45,
                           "D20" : filtereslab[0].d20,
                           "D40" : filtereslab[0].d40,
                           "D45" : filtereslab[0].d45,
                         
                       }
               }
             
           }
           if (Type == 'Loading'  && $scope.transQuot.tsJalAc==false) {
               list.push(newdate);
           }

           angular.forEach(data, function(row, index) {
               if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                   //    if (row.Type.indexOf("T/S THC") == -1) {
                   list.push(row);
                   //  }
               }

           });

           if (Type == 'Discharge'  && $scope.transQuot.tsJalAc==false) {
               list.push(newdate);
           }

           return list;
       }

       $scope.addHandsoncyfoficy = function(index,data, port, Type) {

           var filtereslab = $filter('filter')($scope.portList, {
               portCode : port
           },true);

           var value = "T/S THC " + filtereslab[0].portDesc;
           var exist = false;
           var list = [];
           var typeval
           if (Type != undefined && Type != "" && Type != null && Type != "null") {
               typeval = "-" + Type.toUpperCase();
           }
           var newdate = {
               "Type" : value + typeval,
               "M20" : 0.00,
               "M40" : 0.00,
               "M45" : 0.00,
               "D20" : 0.00,
               "D40" : 0.00,
               "D45" : 0.00,
               "nilvalues":''
           }

           var singaport=false;
           
            
           
           var sinportspol = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].pol
           },true);
           
           var sinportsfpod = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].fpod
           },true);
           
           if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                   || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
               singaport=true;
           }
           
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   
                   var sinportspot = $filter('filter')($scope.sinports, {
                       id : row.pot
                   },true);
                   
                   if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                       singaport=true;                       
                   }

               });
           }
           
          /* if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
               || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].pol=='PSA'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
               singaport=true;
           }
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                       singaport=true;                       
                   }

               });
           }*/
           
           if(singaport){
               
               var filtereslab = $filter('filter')($scope.tsthccost, {
                   ACCOUNT_HEAD : value
               });
               if(filtereslab!=undefined && filtereslab.length>0){
                   newdate = {
                           "Type" : value + typeval,
                           "M20" : filtereslab[0].m20,
                           "M40" :filtereslab[0].m40,
                           "M45" : filtereslab[0].m45,
                           "D20" : filtereslab[0].d20,
                           "D40" : filtereslab[0].d40,
                           "D45" : filtereslab[0].d45,
                         
                       }
               }
             
           }
           list.push(newdate);

           angular.forEach(data, function(row, index) {
               if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                   //    if (row.Type.indexOf("T/S THC") == -1) {
                   list.push(row);
                   //  }
               }

           });

           return list;
       }
       $scope.potportCheck = function(port, object) {
           if (port != '' && port != null && port != "null") {
               var filtereslab = $filter('filter')($scope.portpotList, {
                   portCode : port
               });
               var value = "T/S THC " + filtereslab[0].portDesc;

               var result = $scope.checkdataexist(port, value);
               if (!result) {
                   object = "";

                   logger.logError("Please Add Account for" + value);
                   return false;

               }
           }
           return true;
       }

       $scope.portCheck = function(port, object) {

           if (port != '' && port != null && port != "null") {

               var filtereslab = $filter('filter')($scope.portList, {
                   portCode : port
               });
               var value = "T/S THC " + filtereslab[0].portDesc;

               var result = $scope.checkdataexist(port, value);
               if (!result) {
                   object = "";

                   logger.logError("Please Add Account for" + value);
                   return false;

               }

           }
           return true;
       }
       $scope.addPort = function(portList, indx, table) {

           var lenth = $scope.transQuot.chargesDetails[indx].potList.length;
           var pot = '';
           if (lenth > 0) {
               pot = $scope.transQuot.chargesDetails[indx].potList[lenth - 1].pot;
           }

           if (pot != null && pot != "" && pot != undefined) {
               $scope.transQuot.chargesDetails[indx].potList.push({
                   pot : ''
               });
               var length = $scope.transQuot.chargesDetails[indx].potList.length;
               $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                   $scope["surchargesData" + length] = [];
                   $scope["surchargesData" + length] = datas;
                   var service = lenth + 1;
                   $('#service' + service + indx).selectivity({
                       allowClear : true,
                       items : $scope.sectorList,
                       placeholder : '',
                       showSearchInputInDropdown : false
                   })

                   var idx = length;
                   var surchargesData = 'surchargesData' + length;
                   hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

               }).error(function(data) {

               });

           } else if (lenth == 0) {
               $scope.transQuot.chargesDetails[indx].potList.push({
                   pot : ''
               });
               var length = $scope.transQuot.chargesDetails[indx].potList.length;
               $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                   $scope["surchargesData" + length] = [];
                   $scope["surchargesData" + length] = datas;
                   var service = lenth + 1;
                   $('#service' + service + indx).selectivity({
                       allowClear : true,
                       items : $scope.sectorList,
                       placeholder : '',
                       showSearchInputInDropdown : false
                   })

                   var idx = length;
                   var surchargesData = 'surchargesData' + length;
                   hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

               }).error(function(data) {

               });

           } else {
               logger.logError("Please select last  POT");
           }

       }
       
       $scope.companydetails={};
       $http.get('app/commonUtility/companyName').success(function(datas) {
           $scope.companydetails = datas;
       }).error(function(datas) {
    });
       $scope.ratecontrolList = [];   
       $scope.offsetCount = 0;
       $scope.limitCount = 1000;
       var url = 'app/ratecontrol/validlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
       $http.get(url).success(function(data) {
           if (data.success == true) {
               $scope.ratecontrolList= data.lRateControlBean;
           } else {
               logger.logError("Error Please Try Again");
           }
       
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
       
	$scope.checkValidation = function() {
		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";

		if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.teus)) {
			msg = msg + "<li>TEUS :Field is required.</li>";
		} if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.projVolume)) {
			msg = msg + "<li>Projected Volume :Field is required.</li>";
		} 
		
		/*if($scope.checkundefined($scope.transQuot.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        } else{
            var email=$scope.transQuotForm["custEmailId"];
            var emarr=$scope.transQuot.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });
          if (!$scope.edit && !$scope.transQuot.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/

		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
	}
    
       $scope.submit = function(transQuotForm) {

           var data = [];
           angular.forEach($scope.transQuotForm.$validationSummary, function(obj, index) {
               var voya = {
                   field : "voyage_id",
                   formName : "transQuotForm",
                   friendlyName : "VOYAGE",
                   message : "Field is required.",

               }

               var vess = {
                   field : "vessel_id",
                   formName : "transQuotForm",
                   friendlyName : "VESSEL",
                   message : "Field is required.",

               }

               if (obj.field == voya.field && obj.formName == voya.formName && obj.friendlyName == voya.friendlyName && obj.message == voya.message) {

               } else if (obj.field == vess.field && obj.formName == vess.formName && obj.friendlyName == vess.friendlyName && obj.message == vess.message) {

               } else {
                   data.push(obj);
               }
           });

           $scope.transQuotForm.$validationSummary = data;
		   var alertmsg = $scope.checkValidation();

		   if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
               $scope.save(transQuotForm);
           } else {

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                   var voya = {
                       field : "voyage_id",
                       formName : "transQuotForm",
                       friendlyName : "VOYAGE",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(voya);
               }

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                   var vess = {
                       field : "vessel_id",
                       formName : "transQuotForm",
                       friendlyName : "VESSEL",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(vess);
               }
               toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
                logger.logError(alertmsg);
           }
       };

       $scope.updatesubmit = function(transQuotForm) {

		   var alertmsg = $scope.checkValidation();

		   if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
               $scope.update(transQuotForm);
           } else {
               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                   var voya = {
                       field : "voyage_id",
                       formName : "transQuotForm",
                       friendlyName : "VOYAGE",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(voya);
               }

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                   var vess = {
                       field : "vessel_id",
                       formName : "transQuotForm",
                       friendlyName : "VESSEL",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(vess);
               }
               toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
                logger.logError(alertmsg);
           }
       };
       $scope.isccat =false;

       $scope.save = function(transQuotForm) {
           $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
           var msg = "";
           var isvalid = true;
           var rvalid=false;
           var html="";
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
               var service = [];

               var handsonDatavalida = [];

               var data = $("#handson0" + index).handsontable("getData");
               var gtdata = JSON.stringify(data);
               var gtJSON = JSON.parse(gtdata);
               row['handson0' + index] = gtJSON;
               
               angular.forEach(gtJSON, function(json, jsindex) {                     
                   
                   if (json.Type != null && json.Type.trim().indexOf("T/S THC") >=0
                       && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                       && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                       msg = "Please add charges for  T/S THC Surcharges";
                       isvalid = false;
                   }

               });
               
               angular.forEach(gtJSON, function(json, maidx) {
                   if(json.Type=='OF'){
                       if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                           isvalid = false;
                           msg = "please add OF charges";
                       }

                   }
               });

               handsonDatavalida.push(gtJSON);

               service.push($('#service0' + index).selectivity('val'))
               row["pot1"]="";
               row["pot2"]="";
               row["pot3"]="";
               row["pot4"]="";
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                   var iportindex = portindex + 1;
                   row["pot"+iportindex]=potList.pot;
                   var data = $("#handson" + iportindex + index).handsontable("getData");
                   var gtdata = JSON.stringify(data);
                   var gtJSON = JSON.parse(gtdata);
                   row['handson' + iportindex + index] = gtJSON;

                   service.push($('#service' + iportindex + index).selectivity('val'));
                   handsonDatavalida.push(gtJSON);
                   if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                   angular.forEach(gtJSON, function(json, maidx) {
                       if(json.Type=='OF'){
                           if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                               isvalid = false;
                               msg = "please add OF charges";
                           }

                       }
                   });
                   }
               });
               row.subValidfroms = $('#subValidfrom' + index).val();
               row.subValidTos = $('#subValidTo' + index).val();

               gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
               var gtJSON = JSON.parse(gtdata);
               row['handsonresult' + index] = gtJSON;
               row['service'] = service;
               if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
               angular.forEach(handsonDatavalida, function(maindata, maidx) {
                   angular.forEach(maindata, function(handsonDatav, hadindex) {
                       angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                           if (maidx != nexidx) {
                               angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                   if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF') {
                                       if(handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL"){
                                       if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || 
                                               (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || 
                                               (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || 
                                               (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || 
                                               (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) ||
                                               (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) 
                                               ) {

                                           isvalid = false;
                                           msg = "Please add charges for " + handsonnext.Type + ".";
                                       }
                                       }

                                   }

                               });
                           }
                       });
                   });
               });
               }
               
               $scope.obj={
                       mlo:$scope.transQuot.mlo,
                       pol:row.pol,
                       pod:row.fpod
               }
               var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
               var gtJSON = JSON.parse(gtdata);
               row.status="WAITING";
               angular.forEach(gtJSON, function(json, maidx) {

                   
                   if(json.Type!=null && json.Type=='OF'){
                       
                       var mloCategory = $filter('filter')($scope.mloList, {
                           id : $scope.transQuot.mlo
                       });
                     /*  var dats = $filter('filter')($scope.ratecontrolList, {
                           category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                       });
                       
                       if($scope.companydetails.text=='C0003'){*/
                       var    dats = $filter('filter')($scope.ratecontrolList, {
                              pol:row.pol,pod:row.fpod
                           });
                       //}
                       if(dats !=undefined && dats.length !=0){
                           var date = row.subValidfroms.split("/");
                           var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                           date = row.subValidTos.split("/");
                           var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                           
                           var date = dats[0].fromdate.split("/");
                           var fromdate = new Date(date[2], date[1] - 1, date[0]);
                           date =dats[0].todate.split("/");
                           var todate = new Date(date[2], date[1] - 1, date[0]);
                           
                           
                           
                           
                       }
                       
                       if(dats ==undefined || dats.length ==0){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }
                       else{
                           if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                   && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                   (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                   &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                  && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                          &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                            ) {
                               row.status="ACCEPTED";
                                   row.autoapprove="Y";
                           }else{
                            //   rvalid=true;
                           }
                       if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                               dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                               
                       || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                       dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                           var maxvalue=0;
                           var minvalue=0;
                           var raterequ=0;
                           if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                               maxvalue=dats[0].m20ceil;
                               minvalue=dats[0].m20floor;
                               raterequ=json.M20;
                           }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                               maxvalue=dats[0].m40ceil;
                               minvalue=dats[0].m40floor;
                               raterequ=json.M40;
                           }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                               maxvalue=dats[0].m45ceil;
                               minvalue=dats[0].m45floor;
                               raterequ=json.M45;
                           }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                               maxvalue=dats[0].d20ceil;
                               minvalue=dats[0].d20floor;
                               raterequ=json.D20;
                           }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                               maxvalue=dats[0].d40ceil;
                               minvalue=dats[0].d40floor;
                               raterequ=json.D40;
                           }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                               maxvalue=dats[0].d45ceil;
                               minvalue=dats[0].d45floor;
                               raterequ=json.D40;
                           }
                           
                           
                           
                          html=html+"<tr>"+
                           "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                           "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                           "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                           "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                           "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                           "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                            
                           
                        //   rvalid = true;
                           msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                       }
                       }
                       row.status="WAITING";
                       row.autoapprove="N";
                   }
               
           
               });
           });
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

               angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                   
                   if(subindex!=index){
                       if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                               subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                           msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                           isvalid=false;
                       }
                   }
               });
               if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                   msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                   isvalid=false;
               }
           });
           console.log($scope.transQuot);
           if (!isvalid) {
               logger.logError(msg);
           }else if(rvalid){
               

               ngDialog.openConfirm({            
                   template:
                       
          ' <div class="modal-header">CONFIRMATION</div> '+
                       '  <div class="row"> '+
                       '  <div class="col-lg-12"> '+
                       '   <div class="col-lg-12"> '+
                       '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                       '    </div> '+
                       '   </div>  '+
                       '  </div> '+
                       '  <div class="modal-footer">'+

                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                       '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                       '  </div>'
                        ,
                   plain: true,
                   scope:$scope           
               }).then(function(value){
                   rvalid = false;          
 
				   let refQuotationNo = $stateParams.quotationId;
				   $scope.transQuot.refQuotationNo = (refQuotationNo == undefined) ? null : refQuotationNo;
                   $http.post('app/transCustrateReq/save', $scope.transQuot).success(function(data) {
                       if(data.success==true){
                           
                           if($scope.files.length>0){
                               
                               
                               angular.forEach($scope.files, function(files, index) {
                                   var frmData = new FormData();
                                   frmData.append("file", files);
                                   frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                               $.ajax({
                                   type : "POST",
                                   url : "app/Quotation/saveuploadfile",
                                   data : frmData,
                                   contentType : false,
                                   processData : false,
                                   success : function(result) {
                                   }
                               });
                               });
                               logger.logSuccess("Data Saved Successfully");
                               $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                   }else{
                                       logger.logSuccess("Data Saved Successfully");
                                       $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                   }
                           
                         
                       }else{
                           logger.logError(data.message);
                       }

                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });  
               
               
               },function(reject){
                   console.log(reject);
                   
                   
               });
           
           
           } else {
			   let refQuotationNo = $stateParams.quotationId;
				$scope.transQuot.refQuotationNo = (refQuotationNo == undefined) ? null : refQuotationNo;
               $http.post('app/transCustrateReq/save', $scope.transQuot).success(function(data) {
                   if(data.success==true){
                       if($scope.files.length>0){
                           
                           
                           angular.forEach($scope.files, function(files, index) {
                               var frmData = new FormData();
                               frmData.append("file", files);
                               frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                           $.ajax({
                               type : "POST",
                               url : "app/Quotation/saveuploadfile",
                               data : frmData,
                               contentType : false,
                               processData : false,
                               success : function(result) {
                               }
                           });
                           });
                           logger.logSuccess("Data Saved Successfully");
                           $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                               }else{
                                   logger.logSuccess("Data Saved Successfully");
                                   $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                               }
                   }else{
                       logger.logError(data.message);
                   }

               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           }

       }

        $('#dataOfIssuesDate').datetimepicker({
           format : 'DD/MM/YYYY',
           pickTime : false,
           minDate: "01/01/2015"
       });

       $("#dataOfIssuesDate").on("dp.change", function(e) {
           $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
       });
       $scope.today = function() {
           var today = new Date();
           var dd = today.getDate();
           var mm = today.getMonth() + 1;

           var yyyy = today.getFullYear();
           if (dd < 10) {
               dd = '0' + dd
           }
           if (mm < 10) {
               mm = '0' + mm
           }
           var today = dd + '/' + mm + '/' + yyyy;
           $scope.transQuot.dataOfIssues = today;
            $scope.transQuot.currencyCode = 'USD';
       }

       $scope.getMloList = function() {

           $('#mloMaster').selectivity({
               ajax : {
                   url : 'app/deadFreightQuotation/mlomaster',
                   dataType : 'json',
                   minimumInputLength : 2,
                   quietMillis : 250,
                   params : function(term, offset) {
                       return {
                           mlo : term,
                           page : 1 + Math.floor(offset / 30)
                       };
                   },
                   processItem : function(item) {
                       return {
                           id : item.id,
                           text : item.text,
                           paymentTerms : item.paymentTerm
                       };
                   },
                   results : function(data, offset) {
                       return {
                           results : data.commonUtilityBean,
                           more : (offset + data.commonUtilityBean.length > data.total_count)
                       };
                   }
               },
               allowClear : true,
               showSearchInputInDropdown : false,
               placeholder : ' ',
               templates : {
                   resultItem : function(item) {
                       return (

                       '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>'

                       );
                   }
               }
           }).on('selectivity-selected', function(obj) {
               console.log(obj);
               $scope.transQuot.paymentTerms = obj.item.paymentTerms;
               $http.post('app/Quotation/getPayerForMLO', obj.id).success(function(datas) {
                   $scope.payerList = datas;

               }).error(function(data) {

               });

           }).find(':text').blur(function() {
               var value = $(this).val();
               if (value.length == 0) {
                   $scope.payerList = [];

               }
           });

       }
       
       $scope.$watch('transQuot.mlo', function(newValue, oldValue) {
           if (newValue != '' && newValue != undefined) {

               var mloList = $filter('filter')($scope.mloList, {
                   id : newValue
               });

               $scope.transQuot.paymentTerms = mloList[0].paymentTerms;
               $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                   $scope.payerList = datas;

               }).error(function(data) {

               });
               
               $http.post('app/customerRateRequest/getCustCategory', newValue).success(function(data) {
                   
                   if(data)
                       {
                       $scope.isccat =true;
                       console.log($scope.isccat);
                       }
                   else
                       {
                       $scope.isccat =false;
                       console.log($scope.isccat);
                       }
                   
                   
               }).error(function(data) {

               });

           } else {

           }
       });
       $scope.getQuotationType = function() { 
           $http.get('app/customerRateRequest/quotType').success(function(data) {

           $scope.quotationTypeList = data.commonUtilityBean;

       }).error(function(data) {

       });
           }
       $scope.containerTypeList=[];
       $scope.containerTypeBillingList=[];
       $scope.getTermsOfShipment = function() {

           var data = {};
           data["id"] = "FIFO";
           data["text"] = "FI/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/FO";
           data["text"] = "CY/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/CY";
           data["text"] = "FI/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/HK";
           data["text"] = "FI/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/FO";
           data["text"] = "HK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/CY";
           data["text"] = "HK/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/HK";
           data["text"] = "CY/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/CY";
           data["text"] = "CY/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/TK";
           data["text"] = "FI/TK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "TK/FO";
           data["text"] = "TK/FO";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "CY/TK";
           data["text"] = "CY/TK";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "TK/CY";
           data["text"] = "TK/CY";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "HK/TK";
           data["text"] = "HK/TK";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "TK/HK";
           data["text"] = "TK/HK";
           $scope.termsofshipmentList.push(data);
           
          
           
           data = {};
           data["id"] = "HK/HK";
           data["text"] = "HK/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "OOG";
           data["text"] = "OOG";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BREAKBULK";
           data["text"] = "BREAKBULK";
           $scope.containerTypeList.push(data);
        
           data = {};
           data["id"] = "LUMPSUM";
           data["text"] = "LUMPSUM";
           $scope.containerTypeList.push(data);
           
           
           data = {};
           data["id"] = "SPECIAL RATE";
           data["text"] = "SPECIAL RATE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "MUNTAJAT CARGO";
           data["text"] = "MUNTAJAT CARGO";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "HELIUM TANKS";
           data["text"] = "HELIUM TANKS";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "LPG TANKS";
           data["text"] = "LPG TANKS";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "T/S";
           data["text"] = "T/S";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "CAR";
           data["text"] = "CAR";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "FLEXI GENERAL";
           data["text"] = "FLEXI GENERAL";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "ANIMAL FEED";
           data["text"] = "ANIMAL FEED";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "MESSAID CARGO";
           data["text"] = "MESSAID CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S HAZ";
           data["text"] = "T/S HAZ";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S REEFER";
           data["text"] = "T/S REEFER";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "OOG SPECIAL";
           data["text"] = "OOG SPECIAL";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "GWADAR";
           data["text"] = "GWADAR";
           $scope.containerTypeList.push(data);

//           data = {};
//           data["id"] = "JV TBL";
//           data["text"] = "JV TBL";
//           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "WET BLUE SHIPMENTS";
           data["text"] = "WET BLUE SHIPMENTS";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "MIXED IMCO";
           data["text"] = "MIXED IMCO";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "REEFER+OOG";
           data["text"] = "REEFER+OOG";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "PALLET WIDE";
           data["text"] = "PALLET WIDE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BITUTAINER";
           data["text"] = "BITUTAINER";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BOROUGE";
           data["text"] = "BOROUGE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "IKEA BIZ";
           data["text"] = "IKEA BIZ";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "T/S REEFER AND IMCO";
           data["text"] = "T/S REEFER AND IMCO";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "QATALUM CARGO";
           data["text"] = "QATALUM CARGO";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "REEFER SPECIAL RATE";
           data["text"] = "REEFER SPECIAL RATE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT";
           data["text"] = "T/S ON CUSTOMER ACCOUNT";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL";
           $scope.containerTypeList.push(data);
//           data = {};
//           data["id"] = "REEFER BAF";
//           data["text"] = "REEFER BAF";
//           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "SPECIAL RATE";
           data["text"] = "SPECIAL RATE";
           $scope.containerTypeBillingList.push(data);

           data = {};
           data["id"] = "JV TBL";
           data["text"] = "JV TBL";
           $scope.containerTypeBillingList.push(data);
           
       }

       $scope.addRow = function() {

           var data = {
               termsofshipment : 'FIFO',
               pol : '',
               potList : [ {
                   pot : ''
               } ],
               fpod : '',
               subValidfroms : '',
               subValidTos : '',
               qty1:0,
               qty2:0,
               qty3:0,
               rate1:0,
               rate2:0,
               rate3:0,
               pricingremarks:''
           }
           $scope.transQuot.chargesDetails.push(data);
           var len = $scope.transQuot.chargesDetails.length;
           $http.get('app/commonUtility/getSector').success(function(datas) {
               $scope.sectorList = datas.commonUtilityBean;
               $http.get('app/TransQuot/handsonData').success(function(datas) {
                   if (datas.success == true) {
                       var data = datas.ldata;
                       $scope.surcharge = data[0].surchargeDefault;
                       $scope.surchargesData = data[0].surchargeDefault;
                       $scope.defaultdata = angular.copy($scope.surchargesData);
                       $scope.container = data[0].container;
                       $scope.getSurchargeNOTDefault = data[0].surcharge;
                       $scope.accountheadData = data[0].accountheaddata;
                       var ser = len - 1
                       $('#service0' + ser).selectivity({
                           allowClear : true,
                           items : $scope.sectorList,
                           placeholder : '',
                           showSearchInputInDropdown : false
                       })
                       $('#service1' + ser).selectivity({
                           allowClear : true,
                           items : $scope.sectorList,
                           placeholder : '',
                           showSearchInputInDropdown : false
                       })

                       $('#subValidToDate' + ser).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       })
                       $("#subValidToDate" + ser).on("dp.change", function(e) {
                           var date = from.split("/");
                           from = new Date(date[2], date[1] - 1, date[0]);
                           var to = e.date._d;
                           if (to < from) {
                               logger.logError("Please Select Valid To greater then  Valid From");
                               $("#subValidTo" + ser).val('')
                           }

                       });
                       $('#subValidfromDate' + ser).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       })
                       $("#subValidfromDate" + ser).on("dp.change", function(e) {
                           var to = $("#subValidTo" + ser).val();
                           var date = to.split("/");
                           to = new Date(date[2], date[1] - 1, date[0]);

                           var from = e.date._d;
                           if (to < from) {
                               logger.logError("Please Select Valid From less then  Valid To");
                               $("#subValidfrom" + ser).val('')
                           }

                       });

                       var ln = len - 1;
                       var total = angular.copy($scope.container);
                       total[0] = "TYPE OF CHARGES (TOTAL)";
                       hideActivePapers(0 + "" + ln, 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[len - 1].potList, ln);
                       hideActivePapers(ln, 'handsonresult', [], total, $scope.transQuot.chargesDetails[len - 1].potList, ln);

                       colHeaderList = $("#handsonresult" + ln).handsontable("getColHeader");
                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                           colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                           $("#handsonresult" + ln).handsontable("updateSettings", {
                               colHeaders : colHeaderList
                           });
                       }
                       $('#handson0' + ln).css("z-index", 999999);
                       angular.forEach($scope.transQuot.chargesDetails[len - 1].potList, function(potList, index) {
                           var idx = index + 1;

                           var surchargesData = 'surchargesData' + index;
                           $('#handson' + idx + "" + ln).css("z-index", $('#handson' + idx + "" + ln).css("z-index") - 1000);

                           $scope["surchargesData" + index] = [];
                           $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                           hideActivePapers(idx + "" + ln, 'handson', $scope["surchargesData" + index], $scope.container, $scope.transQuot.chargesDetails[len - 1].potList);

                       })

                   }
               }).error(function(data) {

               });
           }).error(function(data) {

           });
       }

       $scope.voyagefunc = function(list) {
           $('#voyage_id').selectivity({
               allowClear : true,
               items : list,
               placeholder : '',
               value : $scope.transQuot.voyage,
               showSearchInputInDropdown : false,
               multiple : true
           }).on('selectivity-selected', function(obj) {
               //var data = $('#voyage_id').selectivity('val');
               var data = ($('#voyage_id').selectivity('val') || []).filter(v => v); //removing null and empty
               $scope.transQuot.voyage = data.join();
               data = data.join("','")

               $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#voyage_id').selectivity('remove', value);
                   var data = $('#voyage_id').selectivity('val');
                   $scope.transQuot.voyage = data.join();
                   data = data.join("','")

               });
           }).find(':text').blur(function() {
               $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#voyage_id').selectivity('remove', value);
                   var data = $('#voyage_id').selectivity('val');
                   $scope.transQuot.voyage = data.join();
                   data = data.join("','")

               });
           });
       }

       $scope.vesselfunc = function(list) {
           $('#vessel_id').selectivity({
               allowClear : true,
               items : list,
               placeholder : '',
               value : $scope.transQuot.vessel,
               showSearchInputInDropdown : false,
               multiple : true
           }).on('selectivity-selected', function(obj) {
               console.log($('#vessel_id').selectivity('val'));

               var data = $('#vessel_id').selectivity('val');
               $scope.transQuot.vessel = data.join();
               data = data.join("','")

               $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                   $scope.voyageList = datas;
                   $scope.voyagefunc($scope.voyageList);
               }).error(function(data) {

               });
               $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#vessel_id').selectivity('remove', value);
                   var data = $('#vessel_id').selectivity('val');
                   $scope.voyageList = [];

                   if (data.length > 0) {
                       $scope.transQuot.vessel = data.join();
                       data = data.join("','");

                       $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                           $scope.voyageList = datas;
                           $scope.voyagefunc($scope.voyageList);
                       }).error(function(data) {

                       });
                   } else {
                       $scope.transQuot.vessel = '';
                       $scope.voyagefunc($scope.voyageList);
                   }
               });
           }).find(':text').blur(function() {
               $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');

                   $('#vessel_id').selectivity('remove', value);

                   var data = $('#vessel_id').selectivity('val');

                   $scope.voyageList = [];

                   if (data.length > 0) {
                       $scope.transQuot.vessel = data.join();
                       data = data.join("','");

                       $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                           $scope.voyageList = datas;
                           $scope.voyagefunc($scope.voyageList);
                       }).error(function(data) {

                       });
                   } else {
                       $scope.transQuot.vessel = '';
                       $scope.voyagefunc($scope.voyageList);
                   }

               });
           });

       }
       $scope.phcpayerList=[];
       $scope.getDropdownValues = function() {

           $scope.getQuotationType();
           $scope.getTermsOfShipment();
           //  $scope.getMloList();
           $http.get('app/commonUtility/getSector').success(function(datas) {
               $scope.sectorList = datas.commonUtilityBean;
               $('#service00').selectivity({
                   allowClear : true,
                   items : $scope.sectorList,
                   placeholder : '',
                   showSearchInputInDropdown : false
               })
               $('#service10').selectivity({
                   allowClear : true,
                   items : $scope.sectorList,
                   placeholder : '',
                   showSearchInputInDropdown : false
               })
           }).error(function(data) {

           });
           $http.get('app/Quotation/getPayer').success(function(datas) {
               $scope.phcpayerList = datas;
           }).error(function(data) {

           });
           $scope.vesselfunc($scope.vesselList);
           $scope.voyagefunc($scope.voyageList);
           $http.get('app/TransQuot/getVessel').success(function(datas) {
               $scope.vesselList = datas;
               $scope.vesselfunc($scope.vesselList);
           }).error(function(data) {

           });
           $http.get('app/TransQuot/getPod').success(function(datas) {
               $scope.portList = datas;
           }).error(function(data) {

           });
           $http.get('app/TransQuot/getPotPort').success(function(datas) {
               $scope.portpotList = datas;
           }).error(function(data) {

           });
           $http.get('app/customerRateRequest/polport').success(function(datas) {
               $scope.polPort = datas.commonUtilityBean;
           }).error(function(data) {

           });
           $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
               $scope.mloList = datas.lQuotationBean;
           }).error(function(data) {

           });
           

           var today = new Date();
               var dd = today.getDate();
               var mm = today.getMonth() + 1; // January is 0!
               var yyyy = today.getFullYear();
               if (dd < 10) {
                   dd = '0' + dd;
               }
               if (mm < 10) {
                   mm = '0' + mm;
               }
               var todayDate = dd + '/' + mm + '/' + yyyy;
           $scope.transQuot = {
               dataOfIssues : '',
               mlo : '',
               remarks : '',
               currencyCode:'',
               payerName : '',
               vessel : '',
               voyage : '', 
               quotationType : '',
               phcPayer:'',
               custEmailId:'',
               teus:0,
               projVolume:0,
               prmoc:false,
               tsJalAc:false,
               allinrate:true,
               containerType:'',
               containerTypeBilling:'',
               chargesDetails : [ {
                   termsofshipment : 'FIFO',
                   pol : '',
                   potList : [ {
                       pot : ''
                   } ],
                   fpod : '',
                   subValidfroms :todayDate,
                   subValidTos : todayDate,
                   qty1:0,
                   qty2:0,
                   qty3:0,
                   rate1:0,
                   rate2:0,
                   rate3:0,
                   pricingremarks:''
               } ]
           }
           $scope.today();
           $http.get('app/TransQuot/handsonData').success(function(datas) {
               if (datas.success == true) {
                   var data = datas.ldata;
                   $scope.surcharge = data[0].surchargeDefault;
                   $scope.surchargesData = data[0].surchargeDefault;
                   $scope.defaultdata = angular.copy($scope.surchargesData);
                   $scope.container = data[0].container;
                   $scope.getSurchargeNOTDefault = data[0].surcharge;
                   $scope.accountheadData = data[0].accountheaddata;
                   $('#subValidToDate0').datetimepicker({
                       format : 'DD/MM/YYYY',
                       pickTime : false,
                       minDate: "01/01/2015"
                   })
                   $("#subValidToDate0").on("dp.change", function(e) {
                       var from = $("#subValidfrom0").val();
                       var date = from.split("/");
                       from = new Date(date[2], date[1] - 1, date[0]);
                       var to = e.date._d;
                       if (to < from) {
                           logger.logError("Please Select Valid To greater then  Valid From");
                           $("#subValidTo0").val('')
                       }

                   });
                   $('#subValidfromDate0').datetimepicker({
                       format : 'DD/MM/YYYY',
                       pickTime : false,
                       minDate: "01/01/2015"
                   })
                   $("#subValidfromDate0").on("dp.change", function(e) {
                       var to = $("#subValidTo0").val();
                       var date = to.split("/");
                       to = new Date(date[2], date[1] - 1, date[0]);

                       var from = e.date._d;
                       if (to < from) {
                           logger.logError("Please Select Valid From less then  Valid To");
                           $("#subValidfrom0").val('')
                       }

                   });

                   hideActivePapers("00", 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[0].potList, "0");

                   var total = angular.copy($scope.container);
                   total[0] = "TYPE OF CHARGES (TOTAL)";
                   hideActivePapers("0", 'handsonresult', [], total, $scope.transQuot.chargesDetails[0].potList, "0");

                   colHeaderList = $("#handsonresult0").handsontable("getColHeader");
                   if (colHeaderList != undefined && colHeaderList.length > 0) {
                       colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                       $("#handsonresult0").handsontable("updateSettings", {
                           colHeaders : colHeaderList
                       });
                   }
                   $('#handson00').css("z-index", 999999);
                   angular.forEach($scope.transQuot.chargesDetails[0].potList, function(potList, index) {
                       var idx = index + 1;
                       $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                       $scope["surchargesData" + index] = [];
                       $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                       hideActivePapers(idx + "0", 'handson', angular.copy($scope.surchargesData), angular.copy($scope.container), $scope.transQuot.chargesDetails[0].potList, "0");
                   });

               }
           }).error(function(data) {

           });

       }

       $scope.data = function() {
           $scope.id = $stateParams.quotationId;
          
               $scope.edittransData();
         
       }
       $scope.data();
       function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

           var hot = $("#" + handsontable + "" + index).handsontable({
               data : data,
               fillHandle : false,

               minSpareRows : 1,
               colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ,"NIL"],
               colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90,90 ],
               columns : [ {

                   "data" : "Type",
                   "type" : 'autocomplete',
                   "source" : $scope.getSurchargeNOTDefault,
                   "strict" : false
               }, {
                   "data" : "M20",
                   "format" : "0.00",
                   "type" : "numeric",
                   "default" : 0.0
               }, {
                   "data" : "M40",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "M45",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D20",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D40",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D45",
                   "format" : "0.00",
                   "type" : "numeric"
               },  {

                   "data" : "nilvalues",
                   "type" : 'autocomplete',
                   "source" : ["NIL"],
                   "strict" : false
               }],
               autoWrapRow : true,
               contextMenu : true,
               onChange : function(changes, source) {

                   if (index.length > 1) {
                       $scope.sumofhandson(potList, index.substr(1, 2));
                       source = 'convert';
                   }

               },

               afterChange : function(changes, source) {

                   if (source === 'convert')
                       return;

                   var r, g, b, hex, i = 0, len, value;
                   if (changes != null) {

                       value = changes[i][3];
                       console.log(i);
                       var columnHeader = changes[i][1];
                       var rownum = changes[i][0];

                       var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                       var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                    
                       var newval = changes[i][3];

                       if (columnHeader == 'Type') {

                           if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                               $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                               $scope.sumofhandson(potList, index.substr(1, 2));
                               return;
                           }
                           if (changes[i][3] != changes[i][2]) {
                               var data = $("#" + handsontable + "" + index).handsontable('getData');

                               var vaild = false;
                               angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                   if (handsondata!=null){
                                   if (handsondata.trim() == changes[i][3].trim()) {
                                       vaild = true;
                                   }
                                   }
                               });

                               if (!vaild) {
                                   $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                   $scope.sumofhandson(potList, index.substr(1, 2));
                                   logger.logError(changes[i][3] + " Surcharge not present in system");
                                   return;
                               }
                               var evaild = true;
                               angular.forEach(data, function(handsondata, index) {
                                   if (index != rownum) {
                                       if (handsondata.Type!=null){
                                       if (handsondata.Type.trim() == changes[i][3].trim()) {
                                           evaild = false;
                                       }
                                       }
                                   }

                               });

                               if (!evaild) {
                                   $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                   $scope.sumofhandson(potList, index.substr(1, 2));
                                   logger.logError(changes[i][3] + " Already exists");
                                   return;
                               }

                               for (var i = 1; i <= 6; i++) {
                                   $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                               }
                           }

                           angular.forEach(potList, function(potList, potindex) {
                               if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                   var ipotindex = potindex + 1;
                                   var jsondata = {
                                       'Type' : value,
                                       'M20' : 0.00,
                                       'M40' : 0.00,
                                       'M45' : 0.00,
                                       'D20' : 0.00,
                                       'D40' : 0.00,
                                       'D45' : 0.00,
                                       'nilvalues':''
                                   };
                                   var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                   var filtereslab = '';
                                   angular.forEach(data, function(handson, hix) {
                                       if (handson.Type == value) {
                                           filtereslab = handson;
                                       }
                                   });

                                   if (filtereslab == undefined || filtereslab.length == 0) {

                                     //  data[data.length - 1] = jsondata;
                                       // $("#handson"+ipotindex +
                                       // parentIndex).handsontable('alter',parseInt(data.length-1),1);

                                       // $("#handson"+ipotindex +
                                       // parentIndex).handsontable("render");

                                     //  $("#handson" + ipotindex + parentIndex).handsontable("loadData", angular.copy(data));
                                   }

                               }

                           });

                       }
                       if (columnHeader == "M20") {
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                           //$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                       }

                       if (columnHeader == "D20") {
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                          // $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                       }
                       if(columnHeader ==  "nilvalues"  && value == "NIL"){
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                       }
                       var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                       if(nilvaludata  ==  "NIL"){

                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                       
                       }
                   }

               },
               cells : function(r, c, prop) {
                   var cellProperties = {};
                   // var row= 2;

                   /*
                    * var len = $scope.defaultdata.length;
                    * 
                    * for (var i = 0; i < len; i++) { if (r === i && c === 0)
                    * cellProperties.readOnly = true; }
                    */
                   return cellProperties;
               }

           });

       }

       $scope.sumofhandson = function(potList, index) {
           var griddata = [];
           var resultdata = [];
           var first = [];
           var valueWhole = [];
           griddata = $('#handson0' + '' + index).handsontable('getData');
           resultdata = angular.copy(griddata);
           $scope.redata=[];
        /*   for ( var key in resultdata) {

               if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                   first[resultdata[key].Type] = resultdata[key];                
                  

               }
               if (resultdata[key].Type == null) {
                   resultdata.splice(key, 1);
               }

           }*/
           
           angular.forEach(resultdata, function(bean, key) {
               if (resultdata[key] != undefined ) {
                   first[resultdata[key].Type] = resultdata[key];                
                  

               }
               if (resultdata[key].Type == null) {
                   resultdata.splice(key, 1);
               }
           });
           
           angular.forEach(potList, function(potList, indx) {
               var secdata = [];
               var temp = [];
               indx = indx + 1;

               secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
               for ( var key in secdata) {
                   if (secdata[key] != undefined && secdata[key].Type != null)
                       temp[secdata[key].Type] = secdata[key];

               }

               for ( var key in resultdata) {
                   if (resultdata[key] != undefined)
                       var value = temp[resultdata[key].Type];

                   if (value != undefined) {
                       resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                       resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                       resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                       resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                       resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                       resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                       resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                       resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                    
                       
                 
                   }

               }
               for ( var key in secdata) {
                   if (secdata[key] != undefined && secdata[key].Type != null) {
                       temp[secdata[key].Type] = secdata[key];
                       var value = first[secdata[key].Type];
                       var vlWhl = valueWhole[secdata[key].Type];
                       if (value == undefined)
                           resultdata.push(secdata[key]);
                       valueWhole[secdata[key].Type] = secdata[key];

                   }

               }

           });
           var fullData = [];
           angular.forEach(resultdata, function(frtlist, fidx) {
               var type = [];
               type[0] = frtlist.Type;
               if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                   type = frtlist.Type.split("-");
               }
               angular.forEach(resultdata, function(seclist, sidx) {
                   var type1 = [];
                   type1[0] = seclist.Type;
                   if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                       type1 = seclist.Type.split("-");
                   }

                   if (sidx != fidx && type[0] == type1[0]) {
                       var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                       var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                       var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                       var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                       var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                       var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                       
                       
                       //var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                       
                       var data = {};
                       data = {
                           Type : type1[0],
                           M20 : M20,
                           M40 : M40,
                           M45 : M45,
                           D20 : D20,
                           D40 : D40,
                           D45 : D45,
                         //  nilvalues:nilvalues
                       }

                       var filtereslab = $filter('filter')(fullData, {
                           Type : type1[0]
                       });
                       if (filtereslab == undefined || filtereslab.length == 0) {
                           fullData.push(data);
                       }

                   }
               })
           })

             angular.forEach(resultdata, function(frtlist, sidx) {
                 var type = [];
                 type[0] = frtlist.Type;
                 if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                     type = frtlist.Type.split("-");
                 }
                
                 var filtereslab = $filter('filter')(fullData, {
                     Type : type[0]
                 });
               var  data = {
                         Type : type[0],
                         M20 : M20,
                         M40 : M40,
                         M45 : M45,
                         D20 : D20,
                         D40 : D40,
                         D45 : D45,
                       //  nilvalues:''
                     }
                 if (filtereslab == undefined || filtereslab.length == 0) {
                     fullData.push(frtlist);
                 }
                     
             });
               
          
                 
           var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
           var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
           var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
           var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
           var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
           angular.forEach(resultdata, function(list, indx) {

               M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
               M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
               M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
               D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
               D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
               D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
              // nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
               if (list.Type != null && list.Type != undefined) {
                   if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                       RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                       RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                       RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                       RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                       RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                       RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                       //Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }
                   if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                       IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                       IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                       IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                       IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                       IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                       IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //   IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }

                   if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                       OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                       OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                       OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                       OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                       OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                       OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                    //   OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }
                   if (list.Type.indexOf('T/S THC') != -1) {

                       THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                       THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                       THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                       THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                       THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                       THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
                 //      THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                   }
               }
           });

           angular.forEach(resultdata, function(frtlist, fidx) {
               var exist = true;

               angular.forEach(fullData, function(full, idx) {

                   if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                       exist = false;
                   }

               });
               if (exist) {
                   fullData.push(frtlist);
               }
           });

           fullData.push({
               "Type" : 'TOTAL T/S THC',
               "M20" : THCM20,
               "M40" : THCM40,
               "M45" : THCM45,
               "D20" : THCD20,
               "D40" : THCD40,
               "D45" : THCD45,
               //"nilvalues":THCnilvalues

           })
           fullData.push({
               "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
               "M20" : OFM20,
               "M40" : OFM40,
               "M45" : OFM45,
               "D20" : OFD20,
               "D40" : OFD40,
               "D45" : OFD45,
              // "nilvalues":OFnilvalues
           })
            angular.forEach(fullData, function(data, sidx) {
              data.nilvalues='';
          })
           $("#handsonresult" + index).handsontable("loadData", fullData);
           
           $("#handsonresult" + index).handsontable("updateSettings",{
               cells: function (row, col, prop) {
                   var cellProperties = {};
                   cellProperties.readOnly = true;
               
               
                   return cellProperties;
                 }
               });


       }
       $scope.removeRow = function() {
           $scope.tablerow = [];
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
               var check = row.select;// $('#section' + index + ':checked').val();
               console.log(index);
               if (check == undefined || check == "") {
                   $scope.tablerow.push(row);
               } else {

               }
           });
           $scope.transQuot.chargesDetails = $scope.tablerow;
       };

       $scope.cancel = function() {
           $location.path("/tscustRateRequest/list").search({'quotationNo': $stateParams.quotationId});

       };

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



});

    
app.controller('TransCRRAddCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller, sfsRateService) {

 var colHeaderList =[];
    $scope.edit = false;
    $scope.quotationTypeList = [];
    $scope.termsofshipmentList = [];
    $scope.payerList = [];
    $scope.vesselList = [];
    $scope.portpotList = [];
    $scope.porttList = [];
    $scope.voyageList = [];

	$scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
    
    $scope.id = $stateParams.quotationId;

    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
  
    
    $scope.slotList = [];    
    $http.get('app/Quotation/getSlot').success(function(datas) {
       
        $scope.slotList = datas.lQuotationBean;
        console.log($scope.slotList);
    }).error(function(data) {

    });
    
    
$scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.transQuot.mlo='';
            $('#mlo_id .selectivityId').click();
        }
      
        else if(obj=='PAYER'){
            $scope.transQuot.payerName='';
            $('#payerName_id .selectivityId').click();
        }
        else if(obj=='QUOTYPE'){
            $scope.transQuot.quotationType='';
            $('#quotationType_id .selectivityId').click();
        } else if(obj=='PHCPAYER'){
            $scope.transQuot.phcPayer='';
            $('#phcPayer_id .selectivityId').click();
        }else if (obj == 'SLOTTYPE') {
            $scope.transQuot.subslot = '';
            $('#subslot_id .selectivityId').click();
        }else if(obj=='CURRENCY'){
            	$scope.transQuot.currencyCode='';
            	$('#currency_id .selectivityId').click();
        	 }
        
       
    }
    
    $scope.copyQuot = function(index, row) {
        var idx = index - 1;
        
        if(row.termsofshipment!='' && row.termsofshipment!=undefined  &&  row.termsofshipment != $scope.transQuot.chargesDetails[idx].termsofshipment){
            logger.logError("ROW " +(index +1)+" Terms Of Shipment should be "+$scope.transQuot.chargesDetails[idx].termsofshipment);
            return false;
        }
        var warning="Please select required fields before  copy";
        var invalid=false;
        
        if(row.pol == undefined || row.pol == '' || row.pol == 'null' || row.pol == null   ){
            warning =warning+"<li>POL</li>"
            invalid=true;
            }          
        if(row.fpod == undefined || row.fpod == '' || row.fpod == 'null' || row.fpod == null){
            warning =warning+"<li>POL</li>"
            invalid=true;
        } if(row.potList.length != $scope.transQuot.chargesDetails[idx].potList.length){
            warning =warning+"<li>Number of POT in Row "+idx+" Should be same in Row "+index+" </li>";
            vinvalid=true;
        }else{            
            angular.forEach(row.potList, function(potList, findex) {
                if(potList.pot  == undefined || potList.pot  == '' || potList.pot == 'null' || potList.pot  == null){
                    warning =warning+"<li>POT </li>";
                    invalid=true;
                }
            });
        }
      
        if(invalid){
            logger.logError(warning);
        }else{
            
            
            
            $scope.curhand=angular.copy($("#handson0"  +  index).handsontable("getData"));            
            $scope.nethand=angular.copy($("#handson0"  +  idx).handsontable("getData"));
            
            $scope.temp=[];
            
            angular.forEach($scope.nethand, function(hand, hidx) {              
               if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1){
                   var obj = $filter('filter')($scope.curhand, {
                       Type : hand.Type
                   },true);
                   
                   if(obj ==undefined || obj.length == 0){
                       $scope.curhand.push(hand);
                       
                       $scope.curhand.move($scope.curhand.length-1,hidx);
                   }
                   
                  
               }
                
                
            });
            if($scope.curhand.length == $scope.nethand.length){
                angular.forEach($scope.nethand, function(hand, hidx) {  
                    
                    $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                    $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                    $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                    $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                    $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                    $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                    $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                    
                });
                
                

                $("#handson0"  +  index).handsontable("loadData", angular.copy($scope.curhand));
            }
          
            
            angular.forEach(row.potList, function(potList, poridx) {

                var pot=poridx+1;
                $scope.curhand=angular.copy($("#handson"+pot  +  index).handsontable("getData"));            
                $scope.nethand=angular.copy($("#handson"+pot +  idx).handsontable("getData"));
                
                angular.forEach($scope.nethand, function(hand, hidx) {              
                   if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1 ){
                       var obj = $filter('filter')($scope.curhand, {
                           Type : hand.Type
                       });
                       
                       if(obj ==undefined || obj.length == 0){
                           $scope.curhand.push(hand);
                           
                           $scope.curhand.move($scope.curhand.length-1,hidx);
                       }
                   }
                    
                    
                });
                if($scope.curhand.length == $scope.nethand.length){
                    angular.forEach($scope.nethand, function(hand, hidx) {  
                        
                        $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                        $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                        $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                        $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                        $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                        $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                        $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                        
                    });
                    

                    $("#handson"+pot   +  index).handsontable("loadData", angular.copy($scope.curhand));
                }
              
                
                
            });
            
            
            
            $scope.sumofhandson(row.potList, index);
          
            
        }
            
           

       
    }

    Array.prototype.move = function(from,to){
        this.splice(to,0,this.splice(from,1)[0]);
        return this;
      };
      $scope.phcpayerList =[];
    $scope.transQuot = {
        dataOfIssues : '',
        mlo : '',
        remarks : '',
        payerName : '',
        vessel : '',
        voyage : '',
        quotationType : '',  
        chargesDetails : [],
        allinrate:true,
        phcPayer:'',
        custEmailId:'',
        prmoc:false,
        tsJalAc:false,
        containerType:'',
        containerTypeBilling:'',
        teus:0,
        projVolume:0,
        files:[]
    }
    $scope.transQuot.currencyCode = 'USD';
    
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0 || value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.transQuot.files=[];
    $scope.adduploadfiles=function(){
        var obj =[]
        
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.transQuot.files, {
				filename: $scope.excelfile.name
			}, true);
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
							if ($scope.transQuot.files == undefined || $scope.transQuot.files == null || $scope.transQuot.files == '') {
								$scope.transQuot.files = [];
							}
							$scope.transQuot.files.push({
								filename: $scope.excelfile.name,
								filepath: '', quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.transQuot.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.transQuot.files=$scope.tempfilename;
        
    }

    $scope.downloadNewFile = function(id) {
        $("#tbnewExport"+id).bind('click', function() {
            //  alert('clicked');

        });
        $("#tbnewExport"+id).simulateClick('click');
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
    $scope.disabled=false;
    $scope.tsthccost =[];
    $scope.sinports =[];
    $http.get('app/transCustrateReq/transThcCost').success(function(datas) {
        $scope.tsthccost = datas.ldata;
    }).error(function(data) {

    });
    
    $http.get('app/transCustrateReq/sinports').success(function(datas) {
        $scope.sinports = datas.commonUtilityBean;
    }).error(function(data) {

    });
    $scope.edittransData = function() {

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        //  $scope.getMloList();
        $scope.voyagefunc($scope.voyageList);
        $scope.vesselfunc($scope.vesselList);
        $http.get('app/customerRateRequest/polport').success(function(datas) {
            $scope.polPort = datas.commonUtilityBean;

        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.phcpayerList = datas;
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
            $scope.vesselfunc($scope.vesselList);

            $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getPod').success(function(datas) {
                    $scope.portList = datas;

                    $http.get('app/TransQuot/getPotPort').success(function(datas) {
                        $scope.portpotList = datas;

                        $http.get('app/TransQuot/handsonData').success(function(datas) {
                            if (datas.success == true) {
                                var data = datas.ldata;
                                $scope.surcharge = data[0].surchargeDefault;
                                $scope.surchargesData = data[0].surchargeDefault;
                                $scope.defaultdata = angular.copy($scope.surchargesData);
                                $scope.container = data[0].container;
                                $scope.getSurchargeNOTDefault = data[0].surcharge;
                                $scope.accountheadData = data[0].accountheaddata;
                                $http.post('app/transCustrateReq/edit', $scope.id).success(function(datas) {

                                    $scope.transQuots = datas.lTransQuotBean[0];

                                    $scope.transQuot.mloName = $scope.transQuots.mloName;
                                    $scope.transQuot.mlo = $scope.transQuots.mlo;

                                    $scope.transQuot.dataOfIssues = $scope.transQuots.dataOfIssue;
                                    $scope.transQuot.payerName = $scope.transQuots.payername;
									$scope.transQuot.currencyCode = $scope.transQuots.currencyCode;
                                    $scope.transQuot.remarks = $scope.transQuots.remarks;
                                    $scope.transQuot.vessel = $scope.transQuots.vessel;
                                    $scope.transQuot.voyage = $scope.transQuots.voyage;
                                    $scope.transQuot.approveby=$scope.transQuots.approveby;
                                    $scope.transQuot.updateHistory=$scope.transQuots.updateHistory;
                                    $scope.transQuot.allinrate=$scope.transQuots.allinrate;
                                    $scope.transQuot.phcPayer = $scope.transQuots.phcPayer;  
                                    $scope.transQuot.custEmailId = $scope.transQuots.custEmailId;  
                                    $scope.transQuot.teus = $scope.transQuots.teus;
                                    $scope.transQuot.projVolume=$scope.transQuot.projVolume;
                                    $scope.transQuot.customerapprovedate=$scope.transQuots.customerapprovedate;
                                    $scope.transQuot.files = $scope.transQuots.files;                                   
                                    $scope.transQuot.subslot = $scope.transQuots.subslot;
                                    if($scope.transQuot.approveby!='' && $scope.transQuot.approveby !=null && $scope.transQuot.approveby!=undefined && $scope.transQuot.approveby!='null'){
                                       $scope.disabled=true;
                                    }
                                    
                                    $('#vessel_id').selectivity('value',[]);
                                    $('#voyage_id').selectivity('value',[]);
                                    if ($scope.transQuot.vessel != '' && $scope.transQuot.vessel != 'undefined') {
                                    $('#vessel_id').selectivity('value', $scope.transQuot.vessel.split(','))
                                    $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                
                                        $http.get('app/commonUtility/voyageList?vesselCode='+$scope.transQuots.vessel.split(",").join("','")).success(function(datas) {
                                            $scope.voyageList = datas;
                                            $scope.voyagefunc($scope.voyageList);
                                            $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                        }).error(function(data) {

                                        });
                                    }

                                    $scope.transQuot.quotationType = $scope.transQuots.quotationType;
                                    $scope.transQuot.prmoc=$scope.transQuots.prmoc;
                                    $scope.transQuot.tsJalAc=$scope.transQuots.tsJalAc
                                    $scope.transQuot.containerType=$scope.transQuots.containerType;
                                    $scope.transQuot.containerTypeBilling= $scope.transQuots.containerTypeBilling; 
                                    angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {
                                        var table = {
                                            select : '',
                                            service : chargesDetail.sectorCode,
                                            pol : chargesDetail.pol,
                                            potList : chargesDetail.potList,
                                            fpod : chargesDetail.pod,
                                            subValidfrom : new Date(),
                                            subValidTo : new Date(),
                                            subValidfroms : chargesDetail.validFrom,
                                            subValidTos : chargesDetail.validTill,
                                            dateFrom : 'subValidfrom' + index,
                                            dateTo : 'subValidTo' + index,
                                            rowheader : [],
                                            handson : chargesDetail.handson,
                                            termsofshipment : chargesDetail.termsofshipment,
                                            qty1:chargesDetail.qty1,
                                            qty2:chargesDetail.qty2,
                                            qty3:chargesDetail.qty3,
                                            rate1:chargesDetail.rate1,
                                            rate2:chargesDetail.rate2,
                                            rate3:chargesDetail.rate3,
                                            pricingremarks:chargesDetail.pricingremarks
                                        }
                                        $scope.transQuot.chargesDetails.push(table);
                                    });

                                    // $scope.transQuot.paymentTerms =
                                    // obj.item.paymentTerms;
                                    $http.post('app/Quotation/getPayerForMLO', $scope.transQuots.mlo).success(function(datas) {
                                        $scope.payerList = datas;
                                        $scope.transQuot.payerName = $scope.transQuots.payerName;
                                    }).error(function(data) {

                                    });

                                    $http.get('app/commonUtility/getSector').success(function(datas) {
                                        $scope.sectorList = datas.commonUtilityBean;
                                        angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {

                                            $('#subValidToDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate: "01/01/2015"
                                            })
                                            $("#subValidToDate" + index).on("dp.change", function(e) {
                                                var from = $("#subValidfrom" + index).val();
                                                var date = from.split("/");
                                                from = new Date(date[2], date[1] - 1, date[0]);
                                                var to = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid To greater then  Valid From");
                                                    $("#subValidTo" + index).val('')
                                                }

                                            });
                                            $('#subValidfromDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate: "01/01/2015"
                                            })
                                            $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                var to = $("#subValidTo" + index).val();
                                                var date = to.split("/");
                                                to = new Date(date[2], date[1] - 1, date[0]);

                                                var from = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid From less then  Valid To");
                                                    $("#subValidfrom" + index).val('')
                                                }

                                            });

                                            var serviceList = chargesDetail.serviceList;
                                            hideActivePapers('0' + index, 'handson', chargesDetail.handson[0]['handson0' + index], $scope.container, chargesDetail.potList, index);
                                            $('#handson0' + index).css("z-index", 999999);
                                            var total = angular.copy($scope.container);
                                            total[0] = "TYPE OF CHARGES (TOTAL)";
                                            hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList, index);

                                            var colHeaderList = []
                                            colHeaderList = $("#handson0" + index).handsontable("getColHeader");
                                            if (colHeaderList != undefined && colHeaderList.length > 0 && chargesDetail.potList.length > 0) {
                                                colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                                                $("#handson0" + index).handsontable("updateSettings", {
                                                    colHeaders : colHeaderList
                                                });
                                            } else {
                                                if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                    colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.pod + ")";
                                                    $("#handson0" + index).handsontable("updateSettings", {
                                                        colHeaders : colHeaderList
                                                    });
                                                }

                                                $scope.sumofhandson(chargesDetail.potList, index);
                                            }

                                            colHeaderList = $("#handsonresult" + index).handsontable("getColHeader");
                                            if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                                                $("#handsonresult" + index).handsontable("updateSettings", {
                                                    colHeaders : colHeaderList
                                                });
                                            }

                                            $('#service0' + index).selectivity({
                                                allowClear : true,
                                                items : $scope.sectorList,
                                                placeholder : '',
                                                showSearchInputInDropdown : false
                                            })
                                            if (serviceList.length >= 1) {

                                                $('#service0' + index).selectivity('val', serviceList[0]);
                                            }

                                            angular.forEach(chargesDetail.potList, function(potList, potindex) {

                                                var idx = potindex + 1;
                                                $('#handson' + idx + "" + index).css("z-index", $('#handson' + idx + "" + index).css("z-index") - 1000);
                                                hideActivePapers(idx + "" + index, 'handson', chargesDetail.handson[0]['handson' + idx + "" + index], $scope.container, chargesDetail.potList, index);

                                                var idxs = idx + 1;
                                                $('#service' + idx + "" + index).selectivity({
                                                    allowClear : true,
                                                    items : $scope.sectorList,
                                                    placeholder : '',
                                                    showSearchInputInDropdown : false
                                                })

                                                if (serviceList.length >= idx) {

                                                    $('#service' + idx + index).selectivity('val', serviceList[idx]);
                                                }

                                                if (potindex == chargesDetail.potList.length - 1) {
                                                    colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                        colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.pod + ")";
                                                        $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                            colHeaders : colHeaderList
                                                        });
                                                    }

                                                } else {
                                                    colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                        colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.potList[potindex + 1].pot + ")";
                                                        $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                            colHeaders : colHeaderList
                                                        });
                                                    }

                                                }

                                            });

                                        });
                                    }).error(function(data) {
                                        logger.logError("Error Please Try Again");
                                    });

                                });
                            }
                        }).error(function(data) {

                        });
                    }).error(function(data) {

                    });

                }).error(function(data) {

                });
            }).error(function(data) {

            });

        }).error(function(data) {

        });
        
        }).error(function(data) {

        });
        
        }).error(function(data) {

        });
    }
    $scope.checkdataexist = function(port, value) {
       

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        });

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
    $scope.removePort = function(portList, indx, table) {
        var lenth = $scope.transQuot.chargesDetails[indx].potList.length - 1;
        var data = [];
        angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(obj, index) {
            if (index != lenth) {
                data.push(obj);
            }
        });
        $scope.transQuot.chargesDetails[indx].potList = data;
        var fpod = $scope.transQuot.chargesDetails[indx].fpod;
        var pol = $scope.transQuot.chargesDetails[indx].pol;

        lenth = $scope.transQuot.chargesDetails[indx].potList.length;
        if ($scope.transQuot.chargesDetails[indx].potList.length != undefined && $scope.transQuot.chargesDetails[indx].potList.length > 0) {

            angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                if (potList.pot != '') {
                    var index = $scope.$parent.$parent.$index;
                    var len = $scope.transQuot.chargesDetails[indx].potList.length;

                    var idxs = idx + 1;

                    if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                        var colHeaderList = []
                        colHeaderList = $("#handson" + len + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[len - 1].pot + '-' + fpod + ")";
                            $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    } else if (idx != len - 1) {
                        var idxs = idx + 1;
                        var colHeaderList = []
                        colHeaderList = $("#handson" + idxs + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[idx].pot + '-' + $scope.transQuot.chargesDetails[indx].potList[idxs].pot + ")";
                            $("#handson" + idxs + indx).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    }

                }
            });

            var colHeaderList = []
            colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.transQuot.chargesDetails[indx].potList[0].pot + ")";
                $("#handson0" + indx).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }

            var length = $scope.transQuot.chargesDetails[indx].potList.length;

            $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));
            angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                var idxs = idx + 1

                $("#handson" + idxs + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + indx).handsontable("getData"), potList.pot));

            });

            if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });
                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                }

            } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY' 
                || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                    $scope.transQuot.chargesDetails[indx].fpod = '';
                    return false;
                }
                $("#handson" + length + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Loading"));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Discharge"));

            } else if ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FIFO' ||  $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/TK') {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {

                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }
                    }

                });
            }
            $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);

        } else {
            $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

            colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].pol + '-' + $scope.transQuot.chargesDetails[indx].fpod + ")";
                $("#handson0" + indx).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }

            var pol = $scope.transQuot.chargesDetails[indx].pol;
            var fpod = $scope.transQuot.chargesDetails[indx].fpod;
            if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {

                if (pol != '' && pol != null && pol != 'null') {

                    $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                }

            } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY'
                || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {
                $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), fpod));

                if (fpod != '' && fpod != null && fpod != 'null') {
                    if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                        $scope.transQuot.chargesDetails[indx].fpod = '';
                        return false;
                    }

                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Discharge"));
                }

            }

            $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);
        }
    }
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }
    $scope.addHandsonchange = function(index,data, port, Type) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        });

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
            "nilvalues":''

        }
        var singaport=false;
        
        var sinportspol = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].pol
        },true);
        
        var sinportsfpod = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].fpod
        },true);
        
        if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
            singaport=true;
        }
        
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                
                var sinportspot = $filter('filter')($scope.sinports, {
                    id : row.pot
                },true);
                
                if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                    singaport=true;                       
                }

            });
        }
      /*  if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
            || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
            || $scope.transQuot.chargesDetails[index].pol=='PSA'
            || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
            || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
            || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
            singaport=true;
        }
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                    singaport=true;                       
                }

            });
        }*/
        
        if(singaport){
            
            var filtereslab = $filter('filter')($scope.tsthccost, {
                ACCOUNT_HEAD : value
            });
            if(filtereslab!=undefined && filtereslab.length>0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" : filtereslab[0].m20,
                        "M40" :filtereslab[0].m40,
                        "M45" : filtereslab[0].m45,
                        "D20" : filtereslab[0].d20,
                        "D40" : filtereslab[0].d40,
                        "D45" : filtereslab[0].d45,
                      
                    }
            }
          
        }
        if (Type == 'Loading'  && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge' && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        return list;
    }

    $scope.addHandsoncyfoficy = function(index,data, port, Type) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        },true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
            "nilvalues":''
        }

        var singaport=false;
        
         
        
        var sinportspol = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].pol
        },true);
        
        var sinportsfpod = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].fpod
        },true);
        
        if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
            singaport=true;
        }
        
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                
                var sinportspot = $filter('filter')($scope.sinports, {
                    id : row.pot
                },true);
                
                if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                    singaport=true;                       
                }

            });
        }
        
       /* if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
            || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
            || $scope.transQuot.chargesDetails[index].pol=='PSA'
            || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
            || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
            || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
            singaport=true;
        }
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                    singaport=true;                       
                }

            });
        }*/
        
        if(singaport){
            
            var filtereslab = $filter('filter')($scope.tsthccost, {
                ACCOUNT_HEAD : value
            });
            if(filtereslab!=undefined && filtereslab.length>0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" : filtereslab[0].m20,
                        "M40" :filtereslab[0].m40,
                        "M45" : filtereslab[0].m45,
                        "D20" : filtereslab[0].d20,
                        "D40" : filtereslab[0].d40,
                        "D45" : filtereslab[0].d45,
                      
                    }
            }
          
        }
        list.push(newdate);

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        return list;
    }
    $scope.potportCheck = function(port, object) {
        if (port != '' && port != null && port != "null") {
            var filtereslab = $filter('filter')($scope.portpotList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }
        }
        return true;
    }

    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.addPort = function(portList, indx, table) {

        var lenth = $scope.transQuot.chargesDetails[indx].potList.length;
        var pot = '';
        if (lenth > 0) {
            pot = $scope.transQuot.chargesDetails[indx].potList[lenth - 1].pot;
        }

        if (pot != null && pot != "" && pot != undefined) {
            $scope.transQuot.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.transQuot.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else if (lenth == 0) {
            $scope.transQuot.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.transQuot.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else {
            logger.logError("Please select last  POT");
        }

    }
    
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.ratecontrolList = [];   
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    var url = 'app/ratecontrol/validlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.ratecontrolList= data.lRateControlBean;
        } else {
            logger.logError("Error Please Try Again");
        }
    
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    
    	$scope.checkValidation = function() {
		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";

		if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.teus)) {
			msg = msg + "<li>TEUS :Field is required.</li>";
		} if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.projVolume)) {
			msg = msg + "<li>Projected Volume :Field is required.</li>";
		}
		
		/*if($scope.checkundefined($scope.transQuot.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        } else{
            var email=$scope.transQuotForm["custEmailId"];
            var emarr=$scope.transQuot.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });
          if (!$scope.edit && !$scope.transQuot.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/

		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
	}
    
    $scope.submit = function(transQuotForm) {

        var data = [];
        angular.forEach($scope.transQuotForm.$validationSummary, function(obj, index) {
            var voya = {
                field : "voyage_id",
                formName : "transQuotForm",
                friendlyName : "VOYAGE",
                message : "Field is required.",

            }

            var vess = {
                field : "vessel_id",
                formName : "transQuotForm",
                friendlyName : "VESSEL",
                message : "Field is required.",

            }

            if (obj.field == voya.field && obj.formName == voya.formName && obj.friendlyName == voya.friendlyName && obj.message == voya.message) {

            } else if (obj.field == vess.field && obj.formName == vess.formName && obj.friendlyName == vess.friendlyName && obj.message == vess.message) {

            } else {
                data.push(obj);
            }
        });
        
        
        var alertmsg=$scope.checkValidation();

        $scope.transQuotForm.$validationSummary = data;
        if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
            $scope.save(transQuotForm);
        } else {

            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
             logger.logError(alertmsg);
        }
    };

    $scope.updatesubmit = function(transQuotForm) {
	
        var alertmsg=$scope.checkValidation();

        if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
            $scope.update(transQuotForm);
        } else {
            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
             logger.logError(alertmsg);
        }
    };
    $scope.submitAccept = function(transQuotForm) {
		var alertmsg = $scope.checkValidation();

		if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
            $scope.updateAccept(transQuotForm);
        } else {
            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
             logger.logError(alertmsg);
        }
    };
    $scope.updateAccept = function(transQuotForm) {


        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var validRemarks="";
        var isvalid = true;
        var rvalid=false;
        var html="";
        var msg = "";
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];
            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            handsonDatavalida.push(gtJSON);
            angular.forEach(gtJSON, function(json, maidx) {
                if(json.Type=='OF'){
                    if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                        isvalid = false;
                        msg = "please add OF charges";
                    }

                }
            });
            service.push($('#service0' + index).selectivity('val'));
            
            row["pot1"]="";
            row["pot2"]="";
            row["pot3"]="";
            row["pot4"]="";

            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                var iportindex = portindex + 1;
                row["pot"+iportindex]=potList.pot;
                var data = $("#handson" + iportindex + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson' + iportindex + index] = gtJSON;
                handsonDatavalida.push(gtJSON);
                if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                angular.forEach(gtJSON, function(json, maidx) {
                    if(json.Type=='OF'){
                        if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 &&  json.nilvalues!="NIL") {


                            isvalid = false;
                            msg = "Please add OF charges";
                        }

                    }
                });
                }

                service.push($('#service' + iportindex + index).selectivity('val'));
            });
            validRemarks= validRemarks+ " V.F "+row.subValidfroms +", V.T: "+row.subValidTos;
            if(index>0){
                validRemarks= validRemarks+ " / ";
            }
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            
            

            gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
            var gtJSON = JSON.parse(gtdata);
            row['handsonresult' + index] = gtJSON;
            row['service'] = service;

            // SFS RATE (F3895): refuse anything filed below the customer's floor.
            try {
                var sfsMessages = sfsRateService.compare(row.sfsFloor, gtJSON, "Row " + (index + 1) + ": ");
                if (sfsMessages.length > 0) {
                    isvalid = false;
                    msg = "Below the SFS rate filed for this customer: " + sfsMessages.join(" ");
                }
            } catch (e) {
                // A failure in the check itself must not block the save.
                console.error("SFS floor check failed:", e);
            }
            
            
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF' &&   (handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL")) {

                                    if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) || (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) ) {

                                        isvalid = false;
                                        msg = "please add charges for" + handsonnext.Type;
                                    }

                                }

                            });
                        }
                    });
                });
            });
            }
        });
        
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

            angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                            subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        isvalid=false;
                    }
                }
            });
            if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                isvalid=false;
            }
            
            
            $scope.obj={
                    mlo:$scope.transQuot.mlo,
                    pol:row.pol,
                    pod:row.fpod
            }
            var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.status="WAITING";
            row.autoapprove="N";
            angular.forEach(gtJSON, function(json, maidx) {

                
                if(json.Type!=null && json.Type=='OF'){
                    
                    var mloCategory = $filter('filter')($scope.mloList, {
                        id : $scope.transQuot.mlo
                    });
                  /*  var dats = $filter('filter')($scope.ratecontrolList, {
                        category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                    });
                    
                    if($scope.companydetails.text=='C0003'){*/
                    var  dats = $filter('filter')($scope.ratecontrolList, {
                           pol:row.pol,pod:row.fpod
                        });
                   // }
                    if(dats !=undefined && dats.length !=0){
                        var date = row.subValidfroms.split("/");
                        var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                        date = row.subValidTos.split("/");
                        var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                        
                        var date = dats[0].fromdate.split("/");
                        var fromdate = new Date(date[2], date[1] - 1, date[0]);
                        date =dats[0].todate.split("/");
                        var todate = new Date(date[2], date[1] - 1, date[0]);
                        
                        
                        
                        
                    }
                    
                    if(dats ==undefined || dats.length ==0){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }
                    else{
                        if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                               && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                       &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                         ) {
                            row.status="ACCEPTED";
                            row.autoapprove="Y";
                        }else{
                          //  rvalid=true;
                        }
                    if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                            dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                            
                    || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                    dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                        var maxvalue=0;
                        var minvalue=0;
                        var raterequ=0;
                        if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                            maxvalue=dats[0].m20ceil;
                            minvalue=dats[0].m20floor;
                            raterequ=json.M20;
                        }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                            maxvalue=dats[0].m40ceil;
                            minvalue=dats[0].m40floor;
                            raterequ=json.M40;
                        }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                            maxvalue=dats[0].m45ceil;
                            minvalue=dats[0].m45floor;
                            raterequ=json.M45;
                        }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                            maxvalue=dats[0].d20ceil;
                            minvalue=dats[0].d20floor;
                            raterequ=json.D20;
                        }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                            maxvalue=dats[0].d40ceil;
                            minvalue=dats[0].d40floor;
                            raterequ=json.D40;
                        }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                            maxvalue=dats[0].d45ceil;
                            minvalue=dats[0].d45floor;
                            raterequ=json.D40;
                        }
                        
                        
                        
                       html=html+"<tr>"+
                        "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                        "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                        "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                        "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                        "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                        "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                         
                        
                       // rvalid = true;
                        msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                    }
                    }
                    row.status="WAITING";
                    row.autoapprove="N";
                }
            
        
            });
        });
        
$scope.transQuot.validRemarks=validRemarks;
        $scope.id = $stateParams.quotationId;
        $scope.transQuot.quotationNo = $stateParams.quotationId;
        if (!isvalid) {
            logger.logError(msg);
        }else if(rvalid){
            

            ngDialog.openConfirm({            
                template:
                    
       ' <div class="modal-header">CONFIRMATION</div> '+
                    '  <div class="row"> '+
                    '  <div class="col-lg-12"> '+
                    '   <div class="col-lg-12"> '+
                    '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                    '    </div> '+
                    '   </div>  '+
                    '  </div> '+
                    '  <div class="modal-footer">'+

                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                    '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                    '  </div>'
                     ,
                plain: true,
                scope:$scope           
            }).then(function(value){
                rvalid = false;          


                $http.post('app/transCustrateReq/updateAccept', $scope.transQuot).success(function(data) {
                    if(data.success==true){
                        
   if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            var frmData1 = new FormData();
                            frmData1.append("file", files);
                            frmData1.append("quotation", data.lTransQuotBean[0].newQuot);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData1,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                            logger.logSuccess("Quotation Created Successfully");
                            $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }else{
                                    logger.logSuccess("Quotation Created Successfully");
                                    $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }
   
                       
                    }else{
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
            
            },function(reject){
                console.log(reject);
                
                
            });
        
        
        }  else {
	
	if ($scope.transQuot.files.length > 0) {
		if ($scope.transQuot.customerapprovedate !== '' && typeof $scope.transQuot.customerapprovedate !== 'undefined' && $scope.transQuot.customerapprovedate !== null) {
            $http.post('app/transCustrateReq/updateAccept', $scope.transQuot).success(function(data) {
                if(data.success==true){
                    if($scope.transQuot.files.length>0){
                        
                        
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                        var frmData1 = new FormData();
                        frmData1.append("file", files);
                        frmData1.append("quotation", data.lTransQuotBean[0].newQuot);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData1,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                        });
                        logger.logSuccess("Quotation Created Successfully");
                        $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }else{
                                logger.logSuccess("Quotation Created Successfully");
                                $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }

                }else{
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            } else {
                    logger.logError("Approval Date Mandatory.Quotation Not Saved");
                } 
            
            }
            else{
	             logger.logError("File Upload Mandatory.Quotation Not Saved");
	
            }
        }
    
    
    }
    $scope.save = function(transQuotForm) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var msg = "";
        var isvalid = true;
        var rvalid=false;
        var html="";
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];

            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            
            angular.forEach(gtJSON, function(json, jsindex) {                     
                
                if (json.Type != null && json.Type.trim().indexOf("T/S THC") >=0
                    && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                    && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                    msg = "Please add charges for  T/S THC Surcharges";
                    isvalid = false;
                }

            });
 
            angular.forEach(gtJSON, function(json, maidx) {
                if(json.Type=='OF'){
                    if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                        isvalid = false;
                        msg = "please add OF charges";
                    }

                }
            });

            handsonDatavalida.push(gtJSON);

            service.push($('#service0' + index).selectivity('val'))
            row["pot1"]="";
            row["pot2"]="";
            row["pot3"]="";
            row["pot4"]="";
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                var iportindex = portindex + 1;
                row["pot"+iportindex]=potList.pot;
                var data = $("#handson" + iportindex + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson' + iportindex + index] = gtJSON;

                service.push($('#service' + iportindex + index).selectivity('val'));
                handsonDatavalida.push(gtJSON);
                if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                angular.forEach(gtJSON, function(json, maidx) {
                    if(json.Type=='OF'){
                        if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                            isvalid = false;
                            msg = "please add OF charges";
                        }

                    }
                });
                }
            });
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();

            gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
            var gtJSON = JSON.parse(gtdata);
            row['handsonresult' + index] = gtJSON;
            row['service'] = service;

            // SFS RATE (F3895): refuse anything filed below the customer's floor.
            try {
                var sfsMessages = sfsRateService.compare(row.sfsFloor, gtJSON, "Row " + (index + 1) + ": ");
                if (sfsMessages.length > 0) {
                    isvalid = false;
                    msg = "Below the SFS rate filed for this customer: " + sfsMessages.join(" ");
                }
            } catch (e) {
                // A failure in the check itself must not block the save.
                console.error("SFS floor check failed:", e);
            }
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF') {
                                    if(handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL"){
                                    if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || 
                                            (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || 
                                            (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || 
                                            (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || 
                                            (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) ||
                                            (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) 
                                            ) {

                                        isvalid = false;
                                        msg = "Please add charges for " + handsonnext.Type + ".";
                                    }
                                    }

                                }

                            });
                        }
                    });
                });
            });
            }
            
            $scope.obj={
                    mlo:$scope.transQuot.mlo,
                    pol:row.pol,
                    pod:row.fpod
            }
            var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.status="WAITING";
            angular.forEach(gtJSON, function(json, maidx) {

                
                if(json.Type!=null && json.Type=='OF'){
                    
                    var mloCategory = $filter('filter')($scope.mloList, {
                        id : $scope.transQuot.mlo
                    });
                  /*  var dats = $filter('filter')($scope.ratecontrolList, {
                        category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                    });
                    
                    if($scope.companydetails.text=='C0003'){*/
                    var    dats = $filter('filter')($scope.ratecontrolList, {
                           pol:row.pol,pod:row.fpod
                        });
                    //}
                    if(dats !=undefined && dats.length !=0){
                        var date = row.subValidfroms.split("/");
                        var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                        date = row.subValidTos.split("/");
                        var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                        
                        var date = dats[0].fromdate.split("/");
                        var fromdate = new Date(date[2], date[1] - 1, date[0]);
                        date =dats[0].todate.split("/");
                        var todate = new Date(date[2], date[1] - 1, date[0]);
                        
                        
                        
                        
                    }
                    
                    if(dats ==undefined || dats.length ==0){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }
                    else{
                        if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                               && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                       &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                         ) {
                            row.status="ACCEPTED";
                                row.autoapprove="Y";
                        }else{
                         //   rvalid=true;
                        }
                    if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                            dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                            
                    || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                    dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                        var maxvalue=0;
                        var minvalue=0;
                        var raterequ=0;
                        if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                            maxvalue=dats[0].m20ceil;
                            minvalue=dats[0].m20floor;
                            raterequ=json.M20;
                        }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                            maxvalue=dats[0].m40ceil;
                            minvalue=dats[0].m40floor;
                            raterequ=json.M40;
                        }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                            maxvalue=dats[0].m45ceil;
                            minvalue=dats[0].m45floor;
                            raterequ=json.M45;
                        }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                            maxvalue=dats[0].d20ceil;
                            minvalue=dats[0].d20floor;
                            raterequ=json.D20;
                        }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                            maxvalue=dats[0].d40ceil;
                            minvalue=dats[0].d40floor;
                            raterequ=json.D40;
                        }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                            maxvalue=dats[0].d45ceil;
                            minvalue=dats[0].d45floor;
                            raterequ=json.D40;
                        }
                        
                        
                        
                       html=html+"<tr>"+
                        "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                        "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                        "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                        "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                        "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                        "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                         
                        
                     //   rvalid = true;
                        msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                    }
                    }
                    row.status="WAITING";
                    row.autoapprove="N";
                }
            
        
            });
        });
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

            angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                            subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        isvalid=false;
                    }
                }
            });
            if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                isvalid=false;
            }
        });
        console.log($scope.transQuot);
        if (!isvalid) {
            logger.logError(msg);
        }else if(rvalid){
            

            ngDialog.openConfirm({            
                template:
                    
       ' <div class="modal-header">CONFIRMATION</div> '+
                    '  <div class="row"> '+
                    '  <div class="col-lg-12"> '+
                    '   <div class="col-lg-12"> '+
                    '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                    '    </div> '+
                    '   </div>  '+
                    '  </div> '+
                    '  <div class="modal-footer">'+

                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                    '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                    '  </div>'
                     ,
                plain: true,
                scope:$scope           
            }).then(function(value){
                rvalid = false;          

				let refQuotationNo = $stateParams.quotationId;
				$scope.transQuot.refQuotationNo = (refQuotationNo == undefined) ? null : refQuotationNo;
                $http.post('app/transCustrateReq/save', $scope.transQuot).success(function(data) {
                    if(data.success==true){
                        
                        if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }else{
                                    logger.logSuccess("Data Saved Successfully");
                                    $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }
                        
                      
                    }else{
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });  
            
            
            },function(reject){
                console.log(reject);
                
                
            });
        
        
        } else {
			let refQuotationNo = $stateParams.quotationId;
			$scope.transQuot.refQuotationNo = (refQuotationNo == undefined) ? null : refQuotationNo;
            $http.post('app/transCustrateReq/save', $scope.transQuot).success(function(data) {
                if(data.success==true){
                    if($scope.files.length>0){
                        
                        
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                        });
                        logger.logSuccess("Data Saved Successfully");
                        $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }else{
                                logger.logSuccess("Data Saved Successfully");
                                $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }
                }else{
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

    $scope.update = function(transQuotForm) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var validRemarks="";
        var isvalid = true;
        var rvalid=false;
        var html="";
        var msg = "";
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];
            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            handsonDatavalida.push(gtJSON);
            angular.forEach(gtJSON, function(json, maidx) {
                if(json.Type=='OF'){
                    if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                        isvalid = false;
                        msg = "please add OF charges";
                    }

                }
            });
            service.push($('#service0' + index).selectivity('val'));
            
            row["pot1"]="";
            row["pot2"]="";
            row["pot3"]="";
            row["pot4"]="";

            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                var iportindex = portindex + 1;
                row["pot"+iportindex]=potList.pot;
                var data = $("#handson" + iportindex + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson' + iportindex + index] = gtJSON;
                handsonDatavalida.push(gtJSON);
                if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                angular.forEach(gtJSON, function(json, maidx) {
                    if(json.Type=='OF'){
                        if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 &&  json.nilvalues!="NIL") {


                            isvalid = false;
                            msg = "Please add OF charges";
                        }

                    }
                });
                }

                service.push($('#service' + iportindex + index).selectivity('val'));
            });
            validRemarks= validRemarks+ " V.F "+row.subValidfroms +", V.T: "+row.subValidTos;
            if(index>0){
                validRemarks= validRemarks+ " / ";
            }
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            
            

            gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
            var gtJSON = JSON.parse(gtdata);
            row['handsonresult' + index] = gtJSON;
            row['service'] = service;

            // SFS RATE (F3895): refuse anything filed below the customer's floor.
            try {
                var sfsMessages = sfsRateService.compare(row.sfsFloor, gtJSON, "Row " + (index + 1) + ": ");
                if (sfsMessages.length > 0) {
                    isvalid = false;
                    msg = "Below the SFS rate filed for this customer: " + sfsMessages.join(" ");
                }
            } catch (e) {
                // A failure in the check itself must not block the save.
                console.error("SFS floor check failed:", e);
            }
            
            
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF' &&   (handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL")) {

                                    if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) || (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) ) {

                                        isvalid = false;
                                        msg = "please add charges for" + handsonnext.Type;
                                    }

                                }

                            });
                        }
                    });
                });
            });
            }
        });
        
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

            angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                
                if(subindex!=index){
                    if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                            subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                        msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                        isvalid=false;
                    }
                }
            });
            if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                isvalid=false;
            }
            
            
            $scope.obj={
                    mlo:$scope.transQuot.mlo,
                    pol:row.pol,
                    pod:row.fpod
            }
            var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.status="WAITING";
            row.autoapprove="N";
            angular.forEach(gtJSON, function(json, maidx) {

                
                if(json.Type!=null && json.Type=='OF'){
                    
                    var mloCategory = $filter('filter')($scope.mloList, {
                        id : $scope.transQuot.mlo
                    });
                  /*  var dats = $filter('filter')($scope.ratecontrolList, {
                        category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                    });
                    
                    if($scope.companydetails.text=='C0003'){*/
                    var  dats = $filter('filter')($scope.ratecontrolList, {
                           pol:row.pol,pod:row.fpod
                        });
                   // }
                    if(dats !=undefined && dats.length !=0){
                        var date = row.subValidfroms.split("/");
                        var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                        date = row.subValidTos.split("/");
                        var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                        
                        var date = dats[0].fromdate.split("/");
                        var fromdate = new Date(date[2], date[1] - 1, date[0]);
                        date =dats[0].todate.split("/");
                        var todate = new Date(date[2], date[1] - 1, date[0]);
                        
                        
                        
                        
                    }
                    
                    if(dats ==undefined || dats.length ==0){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                        row.status="WAITING";
                        row.autoapprove="N";
                    }
                    else{
                        if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                               && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                       &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                         ) {
                            row.status="ACCEPTED";
                            row.autoapprove="Y";
                        }else{
                          //  rvalid=true;
                        }
                    if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                            dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                            
                    || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                    dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                        var maxvalue=0;
                        var minvalue=0;
                        var raterequ=0;
                        if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                            maxvalue=dats[0].m20ceil;
                            minvalue=dats[0].m20floor;
                            raterequ=json.M20;
                        }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                            maxvalue=dats[0].m40ceil;
                            minvalue=dats[0].m40floor;
                            raterequ=json.M40;
                        }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                            maxvalue=dats[0].m45ceil;
                            minvalue=dats[0].m45floor;
                            raterequ=json.M45;
                        }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                            maxvalue=dats[0].d20ceil;
                            minvalue=dats[0].d20floor;
                            raterequ=json.D20;
                        }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                            maxvalue=dats[0].d40ceil;
                            minvalue=dats[0].d40floor;
                            raterequ=json.D40;
                        }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                            maxvalue=dats[0].d45ceil;
                            minvalue=dats[0].d45floor;
                            raterequ=json.D40;
                        }
                        
                        
                        
                       html=html+"<tr>"+
                        "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                        "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                        "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                        "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                        "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                        "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                         
                        
                       // rvalid = true;
                        msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                    }
                    }
                    row.status="WAITING";
                    row.autoapprove="N";
                }
            
        
            });
        });
        
$scope.transQuot.validRemarks=validRemarks;
        $scope.id = $stateParams.quotationId;
        $scope.transQuot.quotationNo = $stateParams.quotationId;
        if (!isvalid) {
            logger.logError(msg);
        }else if(rvalid){
            

            ngDialog.openConfirm({            
                template:
                    
       ' <div class="modal-header">CONFIRMATION</div> '+
                    '  <div class="row"> '+
                    '  <div class="col-lg-12"> '+
                    '   <div class="col-lg-12"> '+
                    '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                    '    </div> '+
                    '   </div>  '+
                    '  </div> '+
                    '  <div class="modal-footer">'+

                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                    '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                    '  </div>'
                     ,
                plain: true,
                scope:$scope           
            }).then(function(value){
                rvalid = false;          


                $http.post('app/transCustrateReq/update', $scope.transQuot).success(function(data) {
                    if(data.success==true){
                        
   if($scope.files.length>0){
                            
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                            });
                            logger.logSuccess("Data Updated Successfully");
                            $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }else{
                                    logger.logSuccess("Data Updated Successfully");
                                    $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                                }
   
                       
                    }else{
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
            
            },function(reject){
                console.log(reject);
                
                
            });
        
        
        }  else {
            $http.post('app/transCustrateReq/update', $scope.transQuot).success(function(data) {
                if(data.success==true){
                    if($scope.files.length>0){
                        
                        
                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lTransQuotBean[0].quotationNo);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                        });
                        logger.logSuccess("Data Updated Successfully");
                        $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }else{
                                logger.logSuccess("Data Updated Successfully");
                                $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                            }

                }else{
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    }
    $('#dataOfIssuesDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    });

    $("#dataOfIssuesDate").on("dp.change", function(e) {
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
    });
    $scope.today = function() {
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.transQuot.dataOfIssues = today;
        $scope.transQuot.currencyCode = 'USD';
    }

    $scope.getMloList = function() {

        $('#mloMaster').selectivity({
            ajax : {
                url : 'app/deadFreightQuotation/mlomaster',
                dataType : 'json',
                minimumInputLength : 2,
                quietMillis : 250,
                params : function(term, offset) {
                    return {
                        mlo : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                },
                processItem : function(item) {
                    return {
                        id : item.id,
                        text : item.text,
                        paymentTerms : item.paymentTerm
                    };
                },
                results : function(data, offset) {
                    return {
                        results : data.commonUtilityBean,
                        more : (offset + data.commonUtilityBean.length > data.total_count)
                    };
                }
            },
            allowClear : true,
            showSearchInputInDropdown : false,
            placeholder : ' ',
            templates : {
                resultItem : function(item) {
                    return (

                    '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>'

                    );
                }
            }
        }).on('selectivity-selected', function(obj) {
            console.log(obj);
            $scope.transQuot.paymentTerms = obj.item.paymentTerms;
            $http.post('app/Quotation/getPayerForMLO', obj.id).success(function(datas) {
                $scope.payerList = datas;

            }).error(function(data) {

            });

        }).find(':text').blur(function() {
            var value = $(this).val();
            if (value.length == 0) {
                $scope.payerList = [];

            }
        });

    }
    $scope.$watch('transQuot.mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var mloList = $filter('filter')($scope.mloList, {
                id : newValue
            });

            $scope.transQuot.paymentTerms = mloList[0].paymentTerms;
            $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                $scope.payerList = datas;

            }).error(function(data) {

            });
        } else {

        }
    });
    $scope.getQuotationType = function() { 
        $http.get('app/customerRateRequest/quotType').success(function(data) {

        $scope.quotationTypeList = data.commonUtilityBean;

    }).error(function(data) {

    });
        }
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);
        
       
        
        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "OOG";
        data["text"] = "OOG";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "BREAKBULK";
        data["text"] = "BREAKBULK";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "LUMPSUM";
        data["text"] = "LUMPSUM";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "SPECIAL RATE";
        data["text"] = "SPECIAL RATE";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "MUNTAJAT CARGO";
        data["text"] = "MUNTAJAT CARGO";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "HELIUM TANKS";
        data["text"] = "HELIUM TANKS";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "LPG TANKS";
        data["text"] = "LPG TANKS";
        $scope.containerTypeList.push(data);

        data = {};
        data["id"] = "T/S";
        data["text"] = "T/S";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "CAR";
        data["text"] = "CAR";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "Flexi General";
        data["text"] = "Flexi General";
        $scope.containerTypeList.push(data);

        data = {};
        data["id"] = "ANIMAL FEED";
        data["text"] = "ANIMAL FEED";
        $scope.containerTypeList.push(data);

        data = {};
        data["id"] = "MESSAID CARGO";
        data["text"] = "MESSAID CARGO";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "T/S HAZ";
        data["text"] = "T/S HAZ";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "T/S REEFER";
        data["text"] = "T/S REEFER";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "OOG SPECIAL";
        data["text"] = "OOG SPECIAL";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "GWADAR";
        data["text"] = "GWADAR";
        $scope.containerTypeList.push(data);
        
//        data = {};
//        data["id"] = "JV TBL";
//        data["text"] = "JV TBL";
//        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "WET BLUE SHIPMENTS";
        data["text"] = "WET BLUE SHIPMENTS";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "REEFER+OOG";
        data["text"] = "REEFER+OOG";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "PALLET WIDE";
        data["text"] = "PALLET WIDE";
        $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BITUTAINER";
           data["text"] = "BITUTAINER";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BOROUGE";
           data["text"] = "BOROUGE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "IKEA BIZ";
           data["text"] = "IKEA BIZ";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "T/S REEFER AND IMCO";
           data["text"] = "T/S REEFER AND IMCO";
           $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "QATALUM CARGO";
        data["text"] = "QATALUM CARGO";
        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "REEFER SPECIAL RATE";
        data["text"] = "REEFER SPECIAL RATE";
        $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT";
           data["text"] = "T/S ON CUSTOMER ACCOUNT";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL";
           $scope.containerTypeList.push(data);

           data = {};
           data["id"] = "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL";
           data["text"] = "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL";
           $scope.containerTypeList.push(data);
//        data = {};
//        data["id"] = "REEFER BAF";
//        data["text"] = "REEFER BAF";
//        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "SPECIAL RATE";
        data["text"] = "SPECIAL RATE";
        $scope.containerTypeBillingList.push(data);
        
        data = {};
        data["id"] = "JV TBL";
        data["text"] = "JV TBL";
        $scope.containerTypeBillingList.push(data);
        
        
    }


    var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1; // January is 0!
        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd;
        }
        if (mm < 10) {
            mm = '0' + mm;
        }
        var todayDate = dd + '/' + mm + '/' + yyyy;
    $scope.addRow = function() {

        var data = {
            termsofshipment : 'FIFO',
            pol : '',
            potList : [ {
                pot : ''
            } ],
            fpod : '',
            subValidfroms : todayDate,
            subValidTos : todayDate,
            qty1:0,
            qty2:0,
            qty3:0,
            rate1:0,
            rate2:0,
            rate3:0,
            pricingremarks:''
        }
        $scope.transQuot.chargesDetails.push(data);
        var len = $scope.transQuot.chargesDetails.length;
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $http.get('app/TransQuot/handsonData').success(function(datas) {
                if (datas.success == true) {
                    var data = datas.ldata;
                    $scope.surcharge = data[0].surchargeDefault;
                    $scope.surchargesData = data[0].surchargeDefault;
                    $scope.defaultdata = angular.copy($scope.surchargesData);
                    $scope.container = data[0].container;
                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                    $scope.accountheadData = data[0].accountheaddata;
                    var ser = len - 1
                    $('#service0' + ser).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    })
                    $('#service1' + ser).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    })

                    $('#subValidToDate' + ser).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime : false,
                        minDate: "01/01/2015"
                    })
                    $("#subValidToDate" + ser).on("dp.change", function(e) {
                        var from = $("#subValidfrom"+ ser).val();
                        var date = from.split("/");
                        from = new Date(date[2], date[1] - 1, date[0]);
                        var to = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid To greater then  Valid From");
                            $("#subValidTo" + ser).val('')
                        }

                    });
                    $('#subValidfromDate' + ser).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime : false,
                        minDate: "01/01/2015"
                    })
                    $("#subValidfromDate" + ser).on("dp.change", function(e) {
                        var to = $("#subValidTo" + ser).val();
                        var date = to.split("/");
                        to = new Date(date[2], date[1] - 1, date[0]);

                        var from = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid From less then  Valid To");
                            $("#subValidfrom" + ser).val('')
                        }

                    });

                    var ln = len - 1;
                    var total = angular.copy($scope.container);
                    total[0] = "TYPE OF CHARGES (TOTAL)";
                    hideActivePapers(0 + "" + ln, 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[len - 1].potList, ln);
                    hideActivePapers(ln, 'handsonresult', [], total, $scope.transQuot.chargesDetails[len - 1].potList, ln);

                    colHeaderList = $("#handsonresult" + ln).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                        $("#handsonresult" + ln).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                    $('#handson0' + ln).css("z-index", 999999);
                    angular.forEach($scope.transQuot.chargesDetails[len - 1].potList, function(potList, index) {
                        var idx = index + 1;

                        var surchargesData = 'surchargesData' + index;
                        $('#handson' + idx + "" + ln).css("z-index", $('#handson' + idx + "" + ln).css("z-index") - 1000);

                        $scope["surchargesData" + index] = [];
                        $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                        hideActivePapers(idx + "" + ln, 'handson', $scope["surchargesData" + index], $scope.container, $scope.transQuot.chargesDetails[len - 1].potList);

                    })

                }
            }).error(function(data) {

            });
        }).error(function(data) {

        });
    }

    $scope.voyagefunc = function(list) {
        $('#voyage_id').selectivity({
            allowClear : true,
            items : list,
            placeholder : '',
            value : $scope.transQuot.voyage,
            showSearchInputInDropdown : false,
            multiple : true
        }).on('selectivity-selected', function(obj) {
            //var data = $('#voyage_id').selectivity('val');
            var data = ($('#voyage_id').selectivity('val') || []).filter(v => v); //removing null and empty
            $scope.transQuot.voyage = data.join();
            data = data.join("','")

            $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                $('#voyage_id').selectivity('remove', value);
                var data = $('#voyage_id').selectivity('val');
                $scope.transQuot.voyage = data.join();
                data = data.join("','")

            });
        }).find(':text').blur(function() {
            $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                $('#voyage_id').selectivity('remove', value);
                var data = $('#voyage_id').selectivity('val');
                $scope.transQuot.voyage = data.join();
                data = data.join("','")

            });
        });
    }

    $scope.vesselfunc = function(list) {
        $('#vessel_id').selectivity({
            allowClear : true,
            items : list,
            placeholder : '',
            value : $scope.transQuot.vessel,
            showSearchInputInDropdown : false,
            multiple : true
        }).on('selectivity-selected', function(obj) {
            console.log($('#vessel_id').selectivity('val'));

            var data = $('#vessel_id').selectivity('val');
            $scope.transQuot.vessel = data.join();
            data = data.join("','")

            $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                $scope.voyageList = datas;
                $scope.voyagefunc($scope.voyageList);
            }).error(function(data) {

            });
            $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                $('#vessel_id').selectivity('remove', value);
                var data = $('#vessel_id').selectivity('val');
                $scope.voyageList = [];

                if (data.length > 0) {
                    $scope.transQuot.vessel = data.join();
                    data = data.join("','");

                    $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                        $scope.voyageList = datas;
                        $scope.voyagefunc($scope.voyageList);
                    }).error(function(data) {

                    });
                } else {
                    $scope.transQuot.vessel = '';
                    $scope.voyagefunc($scope.voyageList);
                }
            });
        }).find(':text').blur(function() {
            $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');

                $('#vessel_id').selectivity('remove', value);

                var data = $('#vessel_id').selectivity('val');

                $scope.voyageList = [];

                if (data.length > 0) {
                    $scope.transQuot.vessel = data.join();
                    data = data.join("','");

                    $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                        $scope.voyageList = datas;
                        $scope.voyagefunc($scope.voyageList);
                    }).error(function(data) {

                    });
                } else {
                    $scope.transQuot.vessel = '';
                    $scope.voyagefunc($scope.voyageList);
                }

            });
        });

    }
    $scope.phcpayerList=[];
    $scope.getDropdownValues = function() {

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        //  $scope.getMloList();
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $('#service00').selectivity({
                allowClear : true,
                items : $scope.sectorList,
                placeholder : '',
                showSearchInputInDropdown : false
            })
            $('#service10').selectivity({
                allowClear : true,
                items : $scope.sectorList,
                placeholder : '',
                showSearchInputInDropdown : false
            })
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.phcpayerList = datas;
        }).error(function(data) {

        });
        $scope.vesselfunc($scope.vesselList);
        $scope.voyagefunc($scope.voyageList);
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.vesselfunc($scope.vesselList);
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getPod').success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getPotPort').success(function(datas) {
            $scope.portpotList = datas;
        }).error(function(data) {

        });
        $http.get('app/customerRateRequest/polport').success(function(datas) {
            $scope.polPort = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $scope.transQuot = {
            dataOfIssues : '',
            mlo : '',
            remarks : '',
            payerName : '',
            vessel : '',
            voyage : '', 
            quotationType : '',
            phcPayer:'',
            custEmailId:'',
            teus:0,
            projVolume:0,
            prmoc:false,
            tsJalAc:false,
            allinrate:true,
            containerType:'',
            containerTypeBilling:'',
            chargesDetails : [ {
                termsofshipment : 'FIFO',
                pol : '',
                potList : [ {
                    pot : ''
                } ],
                fpod : '',
                subValidfroms : todayDate,
                subValidTos : todayDate,
                qty1:0,
                qty2:0,
                qty3:0,
                rate1:0,
                rate2:0,
                rate3:0,
                pricingremarks:''
            } ]
        }
        $scope.today();
        $http.get('app/TransQuot/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;
                $scope.accountheadData = data[0].accountheaddata;
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('');
                    }

                });
                $scope.test= function(fromdate,todate,index){
                    /*alert(fromdate.length);
                    alert(todate.length);*/
                    var date = todate.split("/");
                    var to = new Date(date[2], date[1] - 1, date[0]);

                    var date1 =  $("#subValidfrom0").val().split("/");
                    var  from = new Date(date1[2], date1[1] - 1, date1[0]);
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $scope.transQuot.chargesDetails[index].subValidTos="";
                    }

                }
                $scope.test1= function(fromdate,todate,index){
                    /*alert(fromdate.length);
                    alert(todate.length);*/
                    var date = fromdate.split("/");
                    var from = new Date(date[2], date[1] - 1, date[0]);

                    var date1 =  $("#subValidTo0").val().split("/");
                    var  to = new Date(date1[2], date1[1] - 1, date1[0]);
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $scope.transQuot.chargesDetails[index].subValidfroms="";
                    }

                }
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate: "01/01/2015"
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('')
                    }

                });

                hideActivePapers("00", 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[0].potList, "0");

                var total = angular.copy($scope.container);
                total[0] = "TYPE OF CHARGES (TOTAL)";
                hideActivePapers("0", 'handsonresult', [], total, $scope.transQuot.chargesDetails[0].potList, "0");

                colHeaderList = $("#handsonresult0").handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                    $("#handsonresult0").handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
                $('#handson00').css("z-index", 999999);
                angular.forEach($scope.transQuot.chargesDetails[0].potList, function(potList, index) {
                    var idx = index + 1;
                    $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                    $scope["surchargesData" + index] = [];
                    $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                    hideActivePapers(idx + "0", 'handson', angular.copy($scope.surchargesData), angular.copy($scope.container), $scope.transQuot.chargesDetails[0].potList, "0");
                });

            }
        }).error(function(data) {

        });

    }

    $scope.data = function() {
        $scope.id = $stateParams.quotationId;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.edittransData();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.getDropdownValues();
        }
    }
    $scope.data();
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ,"NIL"],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90,90 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            },  {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            }],
            autoWrapRow : true,
            contextMenu : true,
            onChange : function(changes, source) {

                if (index.length > 1) {
                    $scope.sumofhandson(potList, index.substr(1, 2));
                    source = 'convert';
                }

            },

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];

                    var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                    var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                 
                    var newval = changes[i][3];

                    if (columnHeader == 'Type') {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            $scope.sumofhandson(potList, index.substr(1, 2));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata!=null){
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type!=null){
                                    if (handsondata.Type.trim() == changes[i][3].trim()) {
                                        evaild = false;
                                    }
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                        angular.forEach(potList, function(potList, potindex) {
                            if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                var ipotindex = potindex + 1;
                                var jsondata = {
                                    'Type' : value,
                                    'M20' : 0.00,
                                    'M40' : 0.00,
                                    'M45' : 0.00,
                                    'D20' : 0.00,
                                    'D40' : 0.00,
                                    'D45' : 0.00,
                                    'nilvalues':''
                                };
                                var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                var filtereslab = '';
                                angular.forEach(data, function(handson, hix) {
                                    if (handson.Type == value) {
                                        filtereslab = handson;
                                    }
                                });

                                if (filtereslab == undefined || filtereslab.length == 0) {

                                  //  data[data.length - 1] = jsondata;
                                    // $("#handson"+ipotindex +
                                    // parentIndex).handsontable('alter',parseInt(data.length-1),1);

                                    // $("#handson"+ipotindex +
                                    // parentIndex).handsontable("render");

                                  //  $("#handson" + ipotindex + parentIndex).handsontable("loadData", angular.copy(data));
                                }

                            }

                        });

                    }
                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        //$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                       // $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }
                    if(columnHeader ==  "nilvalues"  && value == "NIL"){
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                    }
                    var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                    if(nilvaludata  ==  "NIL"){

                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                    
                    }
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};
                // var row= 2;

                /*
                 * var len = $scope.defaultdata.length;
                 * 
                 * for (var i = 0; i < len; i++) { if (r === i && c === 0)
                 * cellProperties.readOnly = true; }
                 */
                return cellProperties;
            }

        });

    }

    $scope.sumofhandson = function(potList, index) {
        var griddata = [];
        var resultdata = [];
        var first = [];
        var valueWhole = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata=[];
     /*   for ( var key in resultdata) {

            if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }

        }*/
        
        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined ) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });
        
        angular.forEach(potList, function(potList, indx) {
            var secdata = [];
            var temp = [];
            indx = indx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                 
                    
              
                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    var vlWhl = valueWhole[secdata[key].Type];
                    if (value == undefined && vlWhl == undefined )
                        resultdata.push(secdata[key]);
                        valueWhole[secdata[key].Type] = secdata[key];
                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    
                    
                    //var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                    
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45,
                      //  nilvalues:nilvalues
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    },true);
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

          angular.forEach(resultdata, function(frtlist, sidx) {
              var type = [];
              type[0] = frtlist.Type;
              if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                  type = frtlist.Type.split("-");
              }
             
              var filtereslab = $filter('filter')(fullData, {
                  Type : type[0]
              },true);
            var  data = {
                      Type : type[0],
                      M20 : M20,
                      M40 : M40,
                      M45 : M45,
                      D20 : D20,
                      D40 : D40,
                      D45 : D45,
                    //  nilvalues:''
                  }
              if (filtereslab == undefined || filtereslab.length == 0) {
                  fullData.push(frtlist);
              }
                  
          });
            
       
              
        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
           // nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                 //   IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                 //   OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
              //      THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,
            //"nilvalues":THCnilvalues

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
           // "nilvalues":OFnilvalues
        })
         angular.forEach(fullData, function(data, sidx) {
           data.nilvalues='';
       })
        $("#handsonresult" + index).handsontable("loadData", fullData);
        
        $("#handsonresult" + index).handsontable("updateSettings",{
            cells: function (row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;
            
            
                return cellProperties;
              }
            });


    }
    $scope.removeRow = function() {
        $scope.tablerow = [];
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.transQuot.chargesDetails = $scope.tablerow;
    };

    $scope.cancel = function() {
        $location.path("/tscustRateRequest/list").search({'quotationNo': $stateParams.quotationId});

    };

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


});
app.controller('TransCRRQuotationCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {


    var colHeaderList =[];
       $scope.edit = false;
       $scope.quotationTypeList = [];
       $scope.termsofshipmentList = [];
       $scope.payerList = [];
       $scope.vesselList = [];
       $scope.portpotList = [];
       $scope.porttList = [];
       $scope.voyageList = [];

		$scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
    $scope.transQuot.currencyCode = 'USD';
       $scope.id = $stateParams.quotationId;

       $scope.doubleshowTable = function(index, row) {

           var n = $("#handsondiv" + index).css("display");
           if (n == 'none') {
               $("#handsondiv" + index).css("display", "block");
               $scope.addindex = index;
           } else if (n == 'block') {

               $("#handsondiv" + index).css("display", "none");
           }

       }
   $scope.clearData=function(obj){
           
           if(obj=='MLO'){
               $scope.transQuot.mlo='';
               $('#mlo_id .selectivityId').click();
           }
         
           else if(obj=='PAYER'){
               $scope.transQuot.payerName='';
               $('#payerName_id .selectivityId').click();
           }
           else if(obj=='QUOTYPE'){
               $scope.transQuot.quotationType='';
               $('#quotationType_id .selectivityId').click();
           } else if(obj=='PHCPAYER'){
               $scope.transQuot.phcPayer='';
               $('#phcPayer_id .selectivityId').click();
           }else if (obj == 'SLOTTYPE') {
               $scope.transQuot.subslot = '';
               $('#subslot_id .selectivityId').click();
           }else if(obj=='CURRENCY'){
            	$scope.transQuot.currencyCode='';
            	$('#currency_id .selectivityId').click();
        	 }
           
          
       }
       
       $scope.copyQuot = function(index, row) {
           var idx = index - 1;
           
           if(row.termsofshipment!='' && row.termsofshipment!=undefined  &&  row.termsofshipment != $scope.transQuot.chargesDetails[idx].termsofshipment){
               logger.logError("ROW " +(index +1)+" Terms Of Shipment should be "+$scope.transQuot.chargesDetails[idx].termsofshipment);
               return false;
           }
           var warning="Please select required fields before  copy";
           var invalid=false;
           
           if(row.pol == undefined || row.pol == '' || row.pol == 'null' || row.pol == null   ){
               warning =warning+"<li>POL</li>"
               invalid=true;
               }          
           if(row.fpod == undefined || row.fpod == '' || row.fpod == 'null' || row.fpod == null){
               warning =warning+"<li>POL</li>"
               invalid=true;
           } if(row.potList.length != $scope.transQuot.chargesDetails[idx].potList.length){
               warning =warning+"<li>Number of POT in Row "+idx+" Should be same in Row "+index+" </li>";
               vinvalid=true;
           }else{            
               angular.forEach(row.potList, function(potList, findex) {
                   if(potList.pot  == undefined || potList.pot  == '' || potList.pot == 'null' || potList.pot  == null){
                       warning =warning+"<li>POT </li>";
                       invalid=true;
                   }
               });
           }
         
           if(invalid){
               logger.logError(warning);
           }else{
               
               
               
               $scope.curhand=angular.copy($("#handson0"  +  index).handsontable("getData"));            
               $scope.nethand=angular.copy($("#handson0"  +  idx).handsontable("getData"));
               
               $scope.temp=[];
               
               angular.forEach($scope.nethand, function(hand, hidx) {              
                  if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1){
                      var obj = $filter('filter')($scope.curhand, {
                          Type : hand.Type
                      },true);
                      
                      if(obj ==undefined || obj.length == 0){
                          $scope.curhand.push(hand);
                          
                          $scope.curhand.move($scope.curhand.length-1,hidx);
                      }
                      
                     
                  }
                   
                   
               });
               if($scope.curhand.length == $scope.nethand.length){
                   angular.forEach($scope.nethand, function(hand, hidx) {  
                       
                       $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                       $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                       $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                       $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                       $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                       $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                       $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                       
                   });
                   
                   

                   $("#handson0"  +  index).handsontable("loadData", angular.copy($scope.curhand));
               }
             
               
               angular.forEach(row.potList, function(potList, poridx) {

                   var pot=poridx+1;
                   $scope.curhand=angular.copy($("#handson"+pot  +  index).handsontable("getData"));            
                   $scope.nethand=angular.copy($("#handson"+pot +  idx).handsontable("getData"));
                   
                   angular.forEach($scope.nethand, function(hand, hidx) {              
                      if( hand.Type!=null && hand.Type!=undefined && hand.Type.indexOf("T/S THC") == -1 ){
                          var obj = $filter('filter')($scope.curhand, {
                              Type : hand.Type
                          });
                          
                          if(obj ==undefined || obj.length == 0){
                              $scope.curhand.push(hand);
                              
                              $scope.curhand.move($scope.curhand.length-1,hidx);
                          }
                      }
                       
                       
                   });
                   if($scope.curhand.length == $scope.nethand.length){
                       angular.forEach($scope.nethand, function(hand, hidx) {  
                           
                           $scope.curhand[hidx].M20=$scope.nethand[hidx].M20;
                           $scope.curhand[hidx].M40=$scope.nethand[hidx].M40;
                           $scope.curhand[hidx].M45=$scope.nethand[hidx].M45;
                           $scope.curhand[hidx].D20=$scope.nethand[hidx].D20;
                           $scope.curhand[hidx].D40=$scope.nethand[hidx].D40;
                           $scope.curhand[hidx].D45=$scope.nethand[hidx].D45;
                           $scope.curhand[hidx].nilvalues=$scope.nethand[hidx].nilvalues;
                           
                       });
                       

                       $("#handson"+pot   +  index).handsontable("loadData", angular.copy($scope.curhand));
                   }
                 
                   
                   
               });
               
               
               
               $scope.sumofhandson(row.potList, index);
             
               
           }
               
              

          
       }

       Array.prototype.move = function(from,to){
           this.splice(to,0,this.splice(from,1)[0]);
           return this;
         };
         $scope.phcpayerList =[];
       $scope.transQuot = {
           dataOfIssues : '',
           mlo : '',
           remarks : '',
           payerName : '',
           vessel : '',
           voyage : '',
           quotationType : '',  
           chargesDetails : [],
           allinrate:true,
           phcPayer:'',
           custEmailId:'',
           prmoc:false,
           tsJalAc:false,
           containerType:'',
           containerTypeBilling:'',
           teus:0,
           projVolume:0
       }
       
       $scope.disabled=false;
       $scope.tsthccost =[];
       $scope.sinports =[];
       $http.get('app/transCustrateReq/transThcCost').success(function(datas) {
           $scope.tsthccost = datas.ldata;
       }).error(function(data) {

       });
       
       $http.get('app/transCustrateReq/sinports').success(function(datas) {
           $scope.sinports = datas.commonUtilityBean;
       }).error(function(data) {

       });
       $scope.edittransData = function() {

           $scope.getQuotationType();
           $scope.getTermsOfShipment();
           //  $scope.getMloList();
           $scope.voyagefunc($scope.voyageList);
           $scope.vesselfunc($scope.vesselList);
           $http.get('app/customerRateRequest/polport').success(function(datas) {
               $scope.polPort = datas.commonUtilityBean;

           $http.get('app/Quotation/getPayer').success(function(datas) {
               $scope.phcpayerList = datas;
           $http.get('app/TransQuot/getVessel').success(function(datas) {
               $scope.vesselList = datas;
               $scope.defaultvesselList = angular.copy($scope.vesselList);
               $scope.vesselfunc($scope.vesselList);

               $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                   $scope.mloList = datas.lQuotationBean;

                   $http.get('app/TransQuot/getPod').success(function(datas) {
                       $scope.portList = datas;

                       $http.get('app/TransQuot/getPotPort').success(function(datas) {
                           $scope.portpotList = datas;

                           $http.get('app/TransQuot/handsonData').success(function(datas) {
                               if (datas.success == true) {
                                   var data = datas.ldata;
                                   $scope.surcharge = data[0].surchargeDefault;
                                   $scope.surchargesData = data[0].surchargeDefault;
                                   $scope.defaultdata = angular.copy($scope.surchargesData);
                                   $scope.container = data[0].container;
                                   $scope.getSurchargeNOTDefault = data[0].surcharge;
                                   $scope.accountheadData = data[0].accountheaddata;
                                   $http.post('app/transCustrateReq/edit', $scope.id).success(function(datas) {

                                       $scope.transQuots = datas.lTransQuotBean[0];

                                       $scope.transQuot.mloName = $scope.transQuots.mloName;
                                       $scope.transQuot.mlo = $scope.transQuots.mlo;

                                       $scope.transQuot.dataOfIssues = $scope.transQuots.dataOfIssue;
                                       $scope.transQuot.payerName = $scope.transQuots.payername;
										$scope.transQuot.currencyCode = $scope.transQuots.currencyCode;
                                       $scope.transQuot.remarks = $scope.transQuots.remarks;
                                       $scope.transQuot.vessel = $scope.transQuots.vessel;
                                       $scope.transQuot.voyage = $scope.transQuots.voyage;
                                       $scope.transQuot.approveby=$scope.transQuots.approveby;
                                       $scope.transQuot.updateHistory=$scope.transQuots.updateHistory;
                                       $scope.transQuot.allinrate=$scope.transQuots.allinrate;
                                       $scope.transQuot.phcPayer = $scope.transQuots.phcPayer;  
                                       $scope.transQuot.custEmailId = $scope.transQuots.custEmailId;  
                                       $scope.transQuot.teus = $scope.transQuots.teus;
                                       $scope.transQuot.projVolume=$scope.transQuot.projVolume;
                                       //if($scope.transQuot.approveby!='' && $scope.transQuot.approveby !=null && $scope.transQuot.approveby!=undefined && $scope.transQuot.approveby!='null'){
                                          $scope.disabled=true;
                                      // }
                                       
                                       $('#vessel_id').selectivity('value',[]);
                                       $('#voyage_id').selectivity('value',[]);
                                       if ($scope.transQuot.vessel != '' && $scope.transQuot.vessel != 'undefined') {
                                       $('#vessel_id').selectivity('value', $scope.transQuot.vessel.split(','))
                                       $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                   
                                           $http.get('app/commonUtility/voyageList?vesselCode='+$scope.transQuots.vessel.split(",").join("','")).success(function(datas) {
                                               $scope.voyageList = datas;
                                               $scope.voyagefunc($scope.voyageList);
                                               $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                           }).error(function(data) {

                                           });
                                       }

                                       $scope.transQuot.quotationType = $scope.transQuots.quotationType;
                                       $scope.transQuot.prmoc= $scope.transQuots.prmoc;
                                       $scope.transQuot.tsJalAc=$scope.transQuots.tsJalAc;
                                       $scope.transQuot.containerType= $scope.transQuots.containerType;
                                       $scope.transQuot.containerTypeBilling= $scope.transQuots.containerTypeBilling; 
                                       angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {
                                           var table = {
                                               select : '',
                                               service : chargesDetail.sectorCode,
                                               pol : chargesDetail.pol,
                                               potList : chargesDetail.potList,
                                               fpod : chargesDetail.pod,
                                               subValidfrom : new Date(),
                                               subValidTo : new Date(),
                                               subValidfroms : chargesDetail.validFrom,
                                               subValidTos : chargesDetail.validTill,
                                               dateFrom : 'subValidfrom' + index,
                                               dateTo : 'subValidTo' + index,
                                               rowheader : [],
                                               handson : chargesDetail.handson,
                                               termsofshipment : chargesDetail.termsofshipment,
                                               qty1:chargesDetail.qty1,
                                               qty2:chargesDetail.qty2,
                                               qty3:chargesDetail.qty3,
                                               rate1:chargesDetail.rate1,
                                               rate2:chargesDetail.rate2,
                                               rate3:chargesDetail.rate3,
                                               pricingremarks:chargesDetail.pricingremarks
                                           }
                                           $scope.transQuot.chargesDetails.push(table);
                                       });

                                       // $scope.transQuot.paymentTerms =
                                       // obj.item.paymentTerms;
                                       $http.post('app/Quotation/getPayerForMLO', $scope.transQuots.mlo).success(function(datas) {
                                           $scope.payerList = datas;
                                           $scope.transQuot.payerName = $scope.transQuots.payerName;
                                       }).error(function(data) {

                                       });

                                       $http.get('app/commonUtility/getSector').success(function(datas) {
                                           $scope.sectorList = datas.commonUtilityBean;
                                           angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {

                                               $('#subValidToDate' + index).datetimepicker({
                                                   format : 'DD/MM/YYYY',
                                                   pickTime : false,
                                                   minDate: "01/01/2015"
                                               })
                                               $("#subValidToDate" + index).on("dp.change", function(e) {
                                                   var from = $("#subValidfrom" + index).val();
                                                   var date = from.split("/");
                                                   from = new Date(date[2], date[1] - 1, date[0]);
                                                   var to = e.date._d;
                                                   if (to < from) {
                                                       logger.logError("Please Select Valid To greater then  Valid From");
                                                       $("#subValidTo" + index).val('')
                                                   }

                                               });
                                               $('#subValidfromDate' + index).datetimepicker({
                                                   format : 'DD/MM/YYYY',
                                                   pickTime : false,
                                                   minDate: "01/01/2015"
                                               })
                                               $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                   var to = $("#subValidTo" + index).val();
                                                   var date = to.split("/");
                                                   to = new Date(date[2], date[1] - 1, date[0]);

                                                   var from = e.date._d;
                                                   if (to < from) {
                                                       logger.logError("Please Select Valid From less then  Valid To");
                                                       $("#subValidfrom" + index).val('')
                                                   }

                                               });

                                               var serviceList = chargesDetail.serviceList;
                                               hideActivePapers('0' + index, 'handson', chargesDetail.handson[0]['handson0' + index], $scope.container, chargesDetail.potList, index);
                                               $('#handson0' + index).css("z-index", 999999);
                                               var total = angular.copy($scope.container);
                                               total[0] = "TYPE OF CHARGES (TOTAL)";
                                               hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList, index);

                                               var colHeaderList = []
                                               colHeaderList = $("#handson0" + index).handsontable("getColHeader");
                                               if (colHeaderList != undefined && colHeaderList.length > 0 && chargesDetail.potList.length > 0) {
                                                   colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                                                   $("#handson0" + index).handsontable("updateSettings", {
                                                       colHeaders : colHeaderList
                                                   });
                                               } else {
                                                   if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                       colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.pod + ")";
                                                       $("#handson0" + index).handsontable("updateSettings", {
                                                           colHeaders : colHeaderList
                                                       });
                                                   }

                                                   $scope.sumofhandson(chargesDetail.potList, index);
                                               }

                                               colHeaderList = $("#handsonresult" + index).handsontable("getColHeader");
                                               if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                   colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                                                   $("#handsonresult" + index).handsontable("updateSettings", {
                                                       colHeaders : colHeaderList
                                                   });
                                               }

                                               $('#service0' + index).selectivity({
                                                   allowClear : true,
                                                   items : $scope.sectorList,
                                                   placeholder : '',
                                                   showSearchInputInDropdown : false
                                               })
                                               if (serviceList.length >= 1) {

                                                   $('#service0' + index).selectivity('val', serviceList[0]);
                                               }

                                               angular.forEach(chargesDetail.potList, function(potList, potindex) {

                                                   var idx = potindex + 1;
                                                   $('#handson' + idx + "" + index).css("z-index", $('#handson' + idx + "" + index).css("z-index") - 1000);
                                                   hideActivePapers(idx + "" + index, 'handson', chargesDetail.handson[0]['handson' + idx + "" + index], $scope.container, chargesDetail.potList, index);

                                                   var idxs = idx + 1;
                                                   $('#service' + idx + "" + index).selectivity({
                                                       allowClear : true,
                                                       items : $scope.sectorList,
                                                       placeholder : '',
                                                       showSearchInputInDropdown : false
                                                   })

                                                   if (serviceList.length >= idx) {

                                                       $('#service' + idx + index).selectivity('val', serviceList[idx]);
                                                   }

                                                   if (potindex == chargesDetail.potList.length - 1) {
                                                       colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                           colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.pod + ")";
                                                           $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                               colHeaders : colHeaderList
                                                           });
                                                       }

                                                   } else {
                                                       colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                           colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.potList[potindex + 1].pot + ")";
                                                           $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                               colHeaders : colHeaderList
                                                           });
                                                       }

                                                   }

                                               });

                                           });
                                       }).error(function(data) {
                                           logger.logError("Error Please Try Again");
                                       });

                                   });
                               }
                           }).error(function(data) {

                           });
                       }).error(function(data) {

                       });

                   }).error(function(data) {

                   });
               }).error(function(data) {

               });

           }).error(function(data) {

           });
           
           }).error(function(data) {

           });
           
           }).error(function(data) {

           });
       }
       $scope.checkdataexist = function(port, value) {
          

           var filtereThc = $filter('filter')($scope.accountheadData, {
               text : value
           });

           if (filtereThc == undefined || filtereThc.length == 0) {
               return false;
           } else {
               return true;
           }

       }
       $scope.removePort = function(portList, indx, table) {
           var lenth = $scope.transQuot.chargesDetails[indx].potList.length - 1;
           var data = [];
           angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(obj, index) {
               if (index != lenth) {
                   data.push(obj);
               }
           });
           $scope.transQuot.chargesDetails[indx].potList = data;
           var fpod = $scope.transQuot.chargesDetails[indx].fpod;
           var pol = $scope.transQuot.chargesDetails[indx].pol;

           lenth = $scope.transQuot.chargesDetails[indx].potList.length;
           if ($scope.transQuot.chargesDetails[indx].potList.length != undefined && $scope.transQuot.chargesDetails[indx].potList.length > 0) {

               angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                   if (potList.pot != '') {
                       var index = $scope.$parent.$parent.$index;
                       var len = $scope.transQuot.chargesDetails[indx].potList.length;

                       var idxs = idx + 1;

                       if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                           var colHeaderList = []
                           colHeaderList = $("#handson" + len + indx).handsontable("getColHeader");
                           if (colHeaderList != undefined && colHeaderList.length > 0) {
                               colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[len - 1].pot + '-' + fpod + ")";
                               $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                   colHeaders : colHeaderList
                               });
                           }
                       } else if (idx != len - 1) {
                           var idxs = idx + 1;
                           var colHeaderList = []
                           colHeaderList = $("#handson" + idxs + indx).handsontable("getColHeader");
                           if (colHeaderList != undefined && colHeaderList.length > 0) {
                               colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].potList[idx].pot + '-' + $scope.transQuot.chargesDetails[indx].potList[idxs].pot + ")";
                               $("#handson" + idxs + indx).handsontable("updateSettings", {
                                   colHeaders : colHeaderList
                               });
                           }
                       }

                   }
               });

               var colHeaderList = []
               colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
               if (colHeaderList != undefined && colHeaderList.length > 0) {
                   colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.transQuot.chargesDetails[indx].potList[0].pot + ")";
                   $("#handson0" + indx).handsontable("updateSettings", {
                       colHeaders : colHeaderList
                   });
               }

               var length = $scope.transQuot.chargesDetails[indx].potList.length;

               $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));
               angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                   var idxs = idx + 1

                   $("#handson" + idxs + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + indx).handsontable("getData"), potList.pot));

               });

               if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {
                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                       var idex = idx + 1;
                       if (potList.pot != '') {
                           if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }

                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }

                       }

                   });
                   if (pol != '' && pol != null && pol != 'null') {

                       if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                           $scope.transQuot.chargesDetails[indx].pol = '';
                           return false;
                       }
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                   }

               } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY' 
                   || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                       || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {

                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                       var idex = idx;
                       if (potList.pot != '') {

                           if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }

                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }

                       }

                   });

                   if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                       $scope.transQuot.chargesDetails[indx].fpod = '';
                       return false;
                   }
                   $("#handson" + length + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Loading"));
                   $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Discharge"));

               } else if ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FIFO' ||  $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/TK') {
                   angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                       if (potList.pot != '') {

                           if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                               $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                               return false;
                           }
                           if (idx == 0) {
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           } else {

                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                               $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                           }

                           if (idx == length - 1) {

                               var incre = idx + 1;
                               $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange(indx,$("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                           }
                       }

                   });
               }
               $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);

           } else {
               $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

               colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
               if (colHeaderList != undefined && colHeaderList.length > 0) {
                   colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[indx].pol + '-' + $scope.transQuot.chargesDetails[indx].fpod + ")";
                   $("#handson0" + indx).handsontable("updateSettings", {
                       colHeaders : colHeaderList
                   });
               }

               var pol = $scope.transQuot.chargesDetails[indx].pol;
               var fpod = $scope.transQuot.chargesDetails[indx].fpod;
               if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {

                   if (pol != '' && pol != null && pol != 'null') {

                       $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

                       if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                           $scope.transQuot.chargesDetails[indx].pol = '';
                           return false;
                       }
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                   }

               } else if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY'
                   || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY'
                       || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {
                   $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), fpod));

                   if (fpod != '' && fpod != null && fpod != 'null') {
                       if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                           $scope.transQuot.chargesDetails[indx].fpod = '';
                           return false;
                       }

                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Loading"));
                       $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy(indx,$("#handson0" + indx).handsontable("getData"), fpod, "Discharge"));
                   }

               }

               $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);
           }
       }
       $scope.removeHandsonchange = function(data, port) {
           var list = [];
           angular.forEach(data, function(row, index) {
               if (row.Type != null) {
                   if (row.Type.indexOf("T/S THC ") == -1) {
                       list.push(row);
                   }
               } else {
                   list.push(row);
               }

           });
           return list;
       }
       $scope.addHandsonchange = function(index,data, port, Type) {

           var filtereslab = $filter('filter')($scope.portList, {
               portCode : port
           });

           var value = "T/S THC " + filtereslab[0].portDesc;
           var exist = false;
           var list = [];
           var typeval
           if (Type != undefined && Type != "" && Type != null && Type != "null") {
               typeval = "-" + Type.toUpperCase();
           }
           var newdate = {
               "Type" : value + typeval,
               "M20" : 0.00,
               "M40" : 0.00,
               "M45" : 0.00,
               "D20" : 0.00,
               "D40" : 0.00,
               "D45" : 0.00,
               "nilvalues":''

           }
           var singaport=false;
           
           var sinportspol = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].pol
           },true);
           
           var sinportsfpod = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].fpod
           },true);
           
           if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                   || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
               singaport=true;
           }
           
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   
                   var sinportspot = $filter('filter')($scope.sinports, {
                       id : row.pot
                   },true);
                   
                   if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                       singaport=true;                       
                   }

               });
           }
         /*  if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
               || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].pol=='PSA'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
               singaport=true;
           }
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                       singaport=true;                       
                   }

               });
           }*/
           
           if(singaport){
               
               var filtereslab = $filter('filter')($scope.tsthccost, {
                   ACCOUNT_HEAD : value
               });
               if(filtereslab!=undefined && filtereslab.length>0){
                   newdate = {
                           "Type" : value + typeval,
                           "M20" : filtereslab[0].m20,
                           "M40" :filtereslab[0].m40,
                           "M45" : filtereslab[0].m45,
                           "D20" : filtereslab[0].d20,
                           "D40" : filtereslab[0].d40,
                           "D45" : filtereslab[0].d45,
                         
                       }
               }
             
           }
           if (Type == 'Loading'  && $scope.transQuot.tsJalAc==false) {
               list.push(newdate);
           }

           angular.forEach(data, function(row, index) {
               if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                   //    if (row.Type.indexOf("T/S THC") == -1) {
                   list.push(row);
                   //  }
               }

           });

           if (Type == 'Discharge' && $scope.transQuot.tsJalAc==false) {
               list.push(newdate);
           }

           return list;
       }

       $scope.addHandsoncyfoficy = function(index,data, port, Type) {

           var filtereslab = $filter('filter')($scope.portList, {
               portCode : port
           },true);

           var value = "T/S THC " + filtereslab[0].portDesc;
           var exist = false;
           var list = [];
           var typeval
           if (Type != undefined && Type != "" && Type != null && Type != "null") {
               typeval = "-" + Type.toUpperCase();
           }
           var newdate = {
               "Type" : value + typeval,
               "M20" : 0.00,
               "M40" : 0.00,
               "M45" : 0.00,
               "D20" : 0.00,
               "D40" : 0.00,
               "D45" : 0.00,
               "nilvalues":''
           }

           var singaport=false;
           
            
           
           var sinportspol = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].pol
           },true);
           
           var sinportsfpod = $filter('filter')($scope.sinports, {
               id : $scope.transQuot.chargesDetails[index].fpod
           },true);
           
           if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                   || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
               singaport=true;
           }
           
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   
                   var sinportspot = $filter('filter')($scope.sinports, {
                       id : row.pot
                   },true);
                   
                   if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                       singaport=true;                       
                   }

               });
           }
           
          /* if($scope.transQuot.chargesDetails[index].pol=='MYPKG'
               || $scope.transQuot.chargesDetails[index].pol=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].pol=='PSA'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKG'
               || $scope.transQuot.chargesDetails[index].fpod=='MYPKL' 
               || $scope.transQuot.chargesDetails[index].fpod=='PSA'){
               singaport=true;
           }
           if(!singaport){
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                   if (row.pot == 'MYPKG' || row.pot =='MYPKL' || row.pot =='PSA') {
                       singaport=true;                       
                   }

               });
           }*/
           
           if(singaport){
               
               var filtereslab = $filter('filter')($scope.tsthccost, {
                   ACCOUNT_HEAD : value
               });
               if(filtereslab!=undefined && filtereslab.length>0){
                   newdate = {
                           "Type" : value + typeval,
                           "M20" : filtereslab[0].m20,
                           "M40" :filtereslab[0].m40,
                           "M45" : filtereslab[0].m45,
                           "D20" : filtereslab[0].d20,
                           "D40" : filtereslab[0].d40,
                           "D45" : filtereslab[0].d45,
                         
                       }
               }
             
           }
           list.push(newdate);

           angular.forEach(data, function(row, index) {
               if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                   //    if (row.Type.indexOf("T/S THC") == -1) {
                   list.push(row);
                   //  }
               }

           });

           return list;
       }
       $scope.potportCheck = function(port, object) {
           if (port != '' && port != null && port != "null") {
               var filtereslab = $filter('filter')($scope.portpotList, {
                   portCode : port
               });
               var value = "T/S THC " + filtereslab[0].portDesc;

               var result = $scope.checkdataexist(port, value);
               if (!result) {
                   object = "";

                   logger.logError("Please Add Account for" + value);
                   return false;

               }
           }
           return true;
       }

       $scope.portCheck = function(port, object) {

           if (port != '' && port != null && port != "null") {

               var filtereslab = $filter('filter')($scope.portList, {
                   portCode : port
               });
               var value = "T/S THC " + filtereslab[0].portDesc;

               var result = $scope.checkdataexist(port, value);
               if (!result) {
                   object = "";

                   logger.logError("Please Add Account for" + value);
                   return false;

               }

           }
           return true;
       }
       $scope.addPort = function(portList, indx, table) {

           var lenth = $scope.transQuot.chargesDetails[indx].potList.length;
           var pot = '';
           if (lenth > 0) {
               pot = $scope.transQuot.chargesDetails[indx].potList[lenth - 1].pot;
           }

           if (pot != null && pot != "" && pot != undefined) {
               $scope.transQuot.chargesDetails[indx].potList.push({
                   pot : ''
               });
               var length = $scope.transQuot.chargesDetails[indx].potList.length;
               $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                   $scope["surchargesData" + length] = [];
                   $scope["surchargesData" + length] = datas;
                   var service = lenth + 1;
                   $('#service' + service + indx).selectivity({
                       allowClear : true,
                       items : $scope.sectorList,
                       placeholder : '',
                       showSearchInputInDropdown : false
                   })

                   var idx = length;
                   var surchargesData = 'surchargesData' + length;
                   hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

               }).error(function(data) {

               });

           } else if (lenth == 0) {
               $scope.transQuot.chargesDetails[indx].potList.push({
                   pot : ''
               });
               var length = $scope.transQuot.chargesDetails[indx].potList.length;
               $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                   $scope["surchargesData" + length] = [];
                   $scope["surchargesData" + length] = datas;
                   var service = lenth + 1;
                   $('#service' + service + indx).selectivity({
                       allowClear : true,
                       items : $scope.sectorList,
                       placeholder : '',
                       showSearchInputInDropdown : false
                   })

                   var idx = length;
                   var surchargesData = 'surchargesData' + length;
                   hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

               }).error(function(data) {

               });

           } else {
               logger.logError("Please select last  POT");
           }

       }
       
       $scope.companydetails={};
       $http.get('app/commonUtility/companyName').success(function(datas) {
           $scope.companydetails = datas;
       }).error(function(datas) {
    });
       $scope.ratecontrolList = [];   
       $scope.offsetCount = 0;
       $scope.limitCount = 1000;
       var url = 'app/ratecontrol/validlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
       $http.get(url).success(function(data) {
           if (data.success == true) {
               $scope.ratecontrolList= data.lRateControlBean;
           } else {
               logger.logError("Error Please Try Again");
           }
       
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
       
	$scope.checkValidation = function() {
		var alertmsg = "<ui><h4>Please fill the required fields</h4>";
		var msg = "";

		if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.teus)) {
			msg = msg + "<li>TEUS :Field is required.</li>";
		} if (!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.projVolume)) {
			msg = msg + "<li>Projected Volume :Field is required.</li>";
		}
		
		/*if($scope.checkundefined($scope.transQuot.custEmailId)){
            msg=msg+"<li>EMAIL :Field is required.</li>";
        } else{
            var email=$scope.transQuotForm["custEmailId"];
            var emarr=$scope.transQuot.custEmailId.split(",");
            var re = /^[_a-zA-Z0-9]+(\.[_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-z]{2,4})$/;
            angular.forEach(emarr, function(e, index) {    
                if (e.trim()  == '' || $scope.checkundefined(e.trim().match(re)) || e.trim().match(re).length==0)
                {
                    msg=msg+"<li>"+e+ " - Email format wrong.Please enter a valid email address..</li>";
                    
                }
            });
          if (!$scope.edit && !$scope.transQuot.custEmailId.toUpperCase().includes($scope.userDetails.email.toUpperCase())) {
                    msg=msg+"<li> Email is not matching with your login ID.</li>";
			}
         
        }*/

		alertmsg = alertmsg + msg + "</ui>";
		if ($scope.checkundefined(msg)) {
			return '';
		} else {
			return alertmsg;
		}
	}

       $scope.submit = function(transQuotForm) {

           var data = [];
           angular.forEach($scope.transQuotForm.$validationSummary, function(obj, index) {
               var voya = {
                   field : "voyage_id",
                   formName : "transQuotForm",
                   friendlyName : "VOYAGE",
                   message : "Field is required.",

               }

               var vess = {
                   field : "vessel_id",
                   formName : "transQuotForm",
                   friendlyName : "VESSEL",
                   message : "Field is required.",

               }

               if (obj.field == voya.field && obj.formName == voya.formName && obj.friendlyName == voya.friendlyName && obj.message == voya.message) {

               } else if (obj.field == vess.field && obj.formName == vess.formName && obj.friendlyName == vess.friendlyName && obj.message == vess.message) {

               } else {
                   data.push(obj);
               }
           });

		   $scope.transQuotForm.$validationSummary = data;
		   var alertmsg = $scope.checkValidation();

		   if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
               $scope.save(transQuotForm);
           } else {

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                   var voya = {
                       field : "voyage_id",
                       formName : "transQuotForm",
                       friendlyName : "VOYAGE",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(voya);
               }

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                   var vess = {
                       field : "vessel_id",
                       formName : "transQuotForm",
                       friendlyName : "VESSEL",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(vess);
               }
               toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
                logger.logError(alertmsg);
           }
       };

       $scope.updatesubmit = function(transQuotForm) {

		   var alertmsg = $scope.checkValidation();

		   if (new validationService().checkFormValidity($scope.transQuotForm) && $scope.checkundefined(alertmsg)) {
               $scope.update(transQuotForm);
           } else {
               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                   var voya = {
                       field : "voyage_id",
                       formName : "transQuotForm",
                       friendlyName : "VOYAGE",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(voya);
               }

               if ($scope.transQuot.quotationType == 'ONEOFF' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                   var vess = {
                       field : "vessel_id",
                       formName : "transQuotForm",
                       friendlyName : "VESSEL",
                       message : "Field is required.",

                   }
                   $scope.transQuotForm.$validationSummary.push(vess);
               }
               toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
                logger.logError(alertmsg);
           }
       };

       $scope.save = function(transQuotForm) {
           $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
           var msg = "";
           var isvalid = true;
           var rvalid=false;
           var html="";
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
               var service = [];

               var handsonDatavalida = [];

               var data = $("#handson0" + index).handsontable("getData");
               var gtdata = JSON.stringify(data);
               var gtJSON = JSON.parse(gtdata);
               row['handson0' + index] = gtJSON;
               
               angular.forEach(gtJSON, function(json, maidx) {
                   if(json.Type=='OF'){
                       if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                           isvalid = false;
                           msg = "please add OF charges";
                       }

                   }
               });

               handsonDatavalida.push(gtJSON);

               service.push($('#service0' + index).selectivity('val'))
               row["pot1"]="";
               row["pot2"]="";
               row["pot3"]="";
               row["pot4"]="";
               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                   var iportindex = portindex + 1;
                   row["pot"+iportindex]=potList.pot;
                   var data = $("#handson" + iportindex + index).handsontable("getData");
                   var gtdata = JSON.stringify(data);
                   var gtJSON = JSON.parse(gtdata);
                   row['handson' + iportindex + index] = gtJSON;

                   service.push($('#service' + iportindex + index).selectivity('val'));
                   handsonDatavalida.push(gtJSON);
                   if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                   angular.forEach(gtJSON, function(json, maidx) {
                       if(json.Type=='OF'){
                           if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                               isvalid = false;
                               msg = "please add OF charges";
                           }

                       }
                   });
                   }
               });
               row.subValidfroms = $('#subValidfrom' + index).val();
               row.subValidTos = $('#subValidTo' + index).val();

               gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
               var gtJSON = JSON.parse(gtdata);
               row['handsonresult' + index] = gtJSON;
               row['service'] = service;
               if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
               angular.forEach(handsonDatavalida, function(maindata, maidx) {
                   angular.forEach(maindata, function(handsonDatav, hadindex) {
                       angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                           if (maidx != nexidx) {
                               angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                   if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF') {
                                       if(handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL"){
                                       if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || 
                                               (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || 
                                               (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || 
                                               (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || 
                                               (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) ||
                                               (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) 
                                               ) {

                                           isvalid = false;
                                           msg = "Please add charges for " + handsonnext.Type + ".";
                                       }
                                       }

                                   }

                               });
                           }
                       });
                   });
               });
               }
               
               $scope.obj={
                       mlo:$scope.transQuot.mlo,
                       pol:row.pol,
                       pod:row.fpod
               }
               var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
               var gtJSON = JSON.parse(gtdata);
               row.status="WAITING";
               angular.forEach(gtJSON, function(json, maidx) {

                   
                   if(json.Type!=null && json.Type=='OF'){
                       
                       var mloCategory = $filter('filter')($scope.mloList, {
                           id : $scope.transQuot.mlo
                       });
                     /*  var dats = $filter('filter')($scope.ratecontrolList, {
                           category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                       });
                       
                       if($scope.companydetails.text=='C0003'){*/
                       var    dats = $filter('filter')($scope.ratecontrolList, {
                              pol:row.pol,pod:row.fpod
                           });
                       //}
                       if(dats !=undefined && dats.length !=0){
                           var date = row.subValidfroms.split("/");
                           var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                           date = row.subValidTos.split("/");
                           var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                           
                           var date = dats[0].fromdate.split("/");
                           var fromdate = new Date(date[2], date[1] - 1, date[0]);
                           date =dats[0].todate.split("/");
                           var todate = new Date(date[2], date[1] - 1, date[0]);
                           
                           
                           
                           
                       }
                       
                       if(dats ==undefined || dats.length ==0){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }
                       else{
                           if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                   && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                   (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                   &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                  && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                          &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                            ) {
                               row.status="ACCEPTED";
                                   row.autoapprove="Y";
                           }else{
                             //  rvalid=true;
                           }
                       if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                               dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                               
                       || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                       dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                           var maxvalue=0;
                           var minvalue=0;
                           var raterequ=0;
                           if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                               maxvalue=dats[0].m20ceil;
                               minvalue=dats[0].m20floor;
                               raterequ=json.M20;
                           }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                               maxvalue=dats[0].m40ceil;
                               minvalue=dats[0].m40floor;
                               raterequ=json.M40;
                           }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                               maxvalue=dats[0].m45ceil;
                               minvalue=dats[0].m45floor;
                               raterequ=json.M45;
                           }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                               maxvalue=dats[0].d20ceil;
                               minvalue=dats[0].d20floor;
                               raterequ=json.D20;
                           }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                               maxvalue=dats[0].d40ceil;
                               minvalue=dats[0].d40floor;
                               raterequ=json.D40;
                           }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                               maxvalue=dats[0].d45ceil;
                               minvalue=dats[0].d45floor;
                               raterequ=json.D40;
                           }
                           
                           
                           
                          html=html+"<tr>"+
                           "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                           "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                           "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                           "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                           "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                           "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                            
                           
                        //   rvalid = true;
                           msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                       }
                       }

                   }
               
           
               });
           });
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

               angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                   
                   if(subindex!=index){
                       if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                               subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                           msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                           isvalid=false;
                       }
                   }
               });
               if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                   msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                   isvalid=false;
               }
           });
           console.log($scope.transQuot);
           if (!isvalid) {
               logger.logError(msg);
           }else if(rvalid){
               

               ngDialog.openConfirm({            
                   template:
                       
          ' <div class="modal-header">CONFIRMATION</div> '+
                       '  <div class="row"> '+
                       '  <div class="col-lg-12"> '+
                       '   <div class="col-lg-12"> '+
                       '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                       '    </div> '+
                       '   </div>  '+
                       '  </div> '+
                       '  <div class="modal-footer">'+

                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                       '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                       '  </div>'
                        ,
                   plain: true,
                   scope:$scope           
               }).then(function(value){
                   rvalid = false;          

				   let refQuotationNo = $stateParams.quotationId;
				   $scope.transQuot.refQuotationNo = (refQuotationNo == undefined) ? null : refQuotationNo;
                   $http.post('app/transCustrateReq/save', $scope.transQuot).success(function(data) {
                       if(data.success==true){
                           logger.logSuccess("Data Saved Successfully");
                           $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                       }else{
                           logger.logError(data.message);
                       }

                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });  
               
               
               },function(reject){
                   console.log(reject);
                   
                   
               });
           
           
           } else {
               $scope.transQuot.oldQuotation=$stateParams.quotationId;
               $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                   if(data.success==true){
                       $scope.quotation={
                               quotationNo:'',
                               oldQuotationNo:''
                       }
                       $scope.quotation.quotationNo=data.lTransQuotBean[0].quotationNo;
                       $scope.quotation.oldQuotationNo = $stateParams.quotationId
                       $http.post('app/customerRateRequest/insertQuotation', $scope.quotation).success(function(datas) {
                           if (datas.success == true) {
                               logger.logSuccess("Data Saved Successfully");
                               $location.path('/tscustRateRequest/list');
                           }
                       }).error(function(data) {
                           logger.logError("Error Please Try Again");
                       });
                   
                       
                     
                   }else{
                       logger.logError(data.message);
                   }

               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           }

       }

       $scope.update = function(transQuotForm) {
           $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
           var validRemarks="";
           var isvalid = true;
           var rvalid=false;
           var html="";
           var msg = "";
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
               var service = [];
               var handsonDatavalida = [];

               var data = $("#handson0" + index).handsontable("getData");
               var gtdata = JSON.stringify(data);
               var gtJSON = JSON.parse(gtdata);
               row['handson0' + index] = gtJSON;
               handsonDatavalida.push(gtJSON);
               angular.forEach(gtJSON, function(json, maidx) {
                   if(json.Type=='OF'){
                       if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 && json.nilvalues!="NIL") {


                           isvalid = false;
                           msg = "please add OF charges";
                       }

                   }
               });
               service.push($('#service0' + index).selectivity('val'));
               
               row["pot1"]="";
               row["pot2"]="";
               row["pot3"]="";
               row["pot4"]="";

               angular.forEach($scope.transQuot.chargesDetails[index].potList, function(potList, portindex) {

                   var iportindex = portindex + 1;
                   row["pot"+iportindex]=potList.pot;
                   var data = $("#handson" + iportindex + index).handsontable("getData");
                   var gtdata = JSON.stringify(data);
                   var gtJSON = JSON.parse(gtdata);
                   row['handson' + iportindex + index] = gtJSON;
                   handsonDatavalida.push(gtJSON);
                   if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
                   angular.forEach(gtJSON, function(json, maidx) {
                       if(json.Type=='OF'){
                           if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 &&  json.nilvalues!="NIL") {


                               isvalid = false;
                               msg = "Please add OF charges";
                           }

                       }
                   });
                   }

                   service.push($('#service' + iportindex + index).selectivity('val'));
               });
               validRemarks= validRemarks+ " V.F "+row.subValidfroms +", V.T: "+row.subValidTos;
               if(index>0){
                   validRemarks= validRemarks+ " / ";
               }
               row.subValidfroms = $('#subValidfrom' + index).val();
               row.subValidTos = $('#subValidTo' + index).val();
               
               

               gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
               var gtJSON = JSON.parse(gtdata);
               row['handsonresult' + index] = gtJSON;
               row['service'] = service;
               
               
               if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
               angular.forEach(handsonDatavalida, function(maindata, maidx) {
                   angular.forEach(maindata, function(handsonDatav, hadindex) {
                       angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                           if (maidx != nexidx) {
                               angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                   if (handsonnext.Type == handsonDatav.Type  && handsonDatav.Type=='OF' &&   (handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL")) {

                                       if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) || (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) ) {

                                           isvalid = false;
                                           msg = "please add charges for" + handsonnext.Type;
                                       }

                                   }

                               });
                           }
                       });
                   });
               });
               }
           });
           
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {

               angular.forEach($scope.transQuot.chargesDetails, function(subrow, subindex) {
                   
                   if(subindex!=index){
                       if(subrow.pol ==row.pol && subrow.fpod ==row.fpod  && subrow.pot1 ==row.pot1 && 
                               subrow.pot2 ==row.pot2 && subrow.pot3 ==row.pot3 && subrow.pot4 == row.pot4  ){
                           msg ="Row #: "+(subindex+1) +" Row #: " +(index+1) +" Duplication Port Pair in for same Quotation";
                           isvalid=false;
                       }
                   }
               });
               if(row.termsofshipment=='FIFO' && (row.pot1=='' || row.pot1==undefined || row.pot1==null || row.pot1=='null') ){
                   msg = " Row #: " +(index+1) +" POT mandatory for shipment FIFO .Please add POT.";
                   isvalid=false;
               }
               
               
               $scope.obj={
                       mlo:$scope.transQuot.mlo,
                       pol:row.pol,
                       pod:row.fpod
               }
               var gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"));
               var gtJSON = JSON.parse(gtdata);
               row.status="WAITING";
               angular.forEach(gtJSON, function(json, maidx) {

                   
                   if(json.Type!=null && json.Type=='OF'){
                       
                       var mloCategory = $filter('filter')($scope.mloList, {
                           id : $scope.transQuot.mlo
                       });
                     /*  var dats = $filter('filter')($scope.ratecontrolList, {
                           category :mloCategory[0].mloCategory,pol:row.pol,pod:row.pod
                       });
                       
                       if($scope.companydetails.text=='C0003'){*/
                       var  dats = $filter('filter')($scope.ratecontrolList, {
                              pol:row.pol,pod:row.fpod
                           });
                      // }
                       if(dats !=undefined && dats.length !=0){
                           var date = row.subValidfroms.split("/");
                           var subValidfroms = new Date(date[2], date[1] - 1, date[0]);
                           date = row.subValidTos.split("/");
                           var subValidTos = new Date(date[2], date[1] - 1, date[0]);
                           
                           var date = dats[0].fromdate.split("/");
                           var fromdate = new Date(date[2], date[1] - 1, date[0]);
                           date =dats[0].todate.split("/");
                           var todate = new Date(date[2], date[1] - 1, date[0]);
                           
                           
                           
                           
                       }
                       
                       if(dats ==undefined || dats.length ==0){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }else if(!(((subValidfroms>=fromdate &&  subValidfroms <=todate) && (subValidTos>=fromdate &&  subValidTos<=todate)))){
                           row.status="WAITING";
                           row.autoapprove="N";
                       }
                       else{
                           if (((json.M20==undefined || json.M20==null || json.M20==0 || (dats[0].m20floor!=undefined && dats[0].m20floor!=null && dats[0].m20floor!=0 && dats[0].m20floor<=json.M20))  
                                   && (json.M40==undefined || json.M40==null ||  json.M40==0 ||   (dats[0].m40floor!=undefined && dats[0].m40floor!=null && dats[0].m40floor!=0 &&  dats[0].m40floor<=json.M40))    &&                                        
                                   (json.M45==undefined || json.M45==null ||   json.M45==0 ||  (dats[0].m45floor!=undefined && dats[0].m45floor!=null && dats[0].m45floor!=0 && dats[0].m45floor<=json.M45))   
                                   &&  (json.D20==undefined || json.D20==null ||  json.D20==0 ||  (dats[0].d20floor!=undefined && dats[0].d20floor!=null && dats[0].d20floor!=0 && dats[0].d20floor<=json.D20))  
                                  && (json.D40==undefined || json.D40==null ||   json.D40==0 ||   (dats[0].d40floor!=undefined && dats[0].d40floor!=null && dats[0].d40floor!=0 &&  dats[0].d40floor<=json.D40) )  
                                          &&    (json.D45==undefined || json.D45==null || json.D45==0 ||  (dats[0].d45floor!=undefined && dats[0].d45floor!=null && dats[0].d45floor!=0 && dats[0].d45floor<=json.D45))) 
                            ) {
                               row.status="ACCEPTED";
                               row.autoapprove="Y";
                           }else{
                               //rvalid=true;
                           }
                       if ((dats[0].m20floor!=json.M20   || dats[0].m40floor!=json.M40    ||
                               dats[0].m45floor!=json.M45   || dats[0].d20floor!=json.D20  || dats[0].d40floor!=json.D40   ||    dats[0].d45floor!=json.D40) 
                               
                       || (dats[0].m20ceil!=json.M20   || dats[0].m40ceil!=json.M40    ||
                       dats[0].m45ceil!=json.M45   || dats[0].d20ceil!=json.D20  || dats[0].d40ceil!=json.D40   ||    dats[0].d45ceil!=json.D40) ) {
                           var maxvalue=0;
                           var minvalue=0;
                           var raterequ=0;
                           if(dats[0].m20floor!=json.M20 || dats[0].m20ceil!=json.M20){
                               maxvalue=dats[0].m20ceil;
                               minvalue=dats[0].m20floor;
                               raterequ=json.M20;
                           }else  if(dats[0].m40floor!=json.M40 || dats[0].m40ceil!=json.M40){
                               maxvalue=dats[0].m40ceil;
                               minvalue=dats[0].m40floor;
                               raterequ=json.M40;
                           }else  if(dats[0].m45floor!=json.M45 || dats[0].m45ceil!=json.M45){
                               maxvalue=dats[0].m45ceil;
                               minvalue=dats[0].m45floor;
                               raterequ=json.M45;
                           }else  if(dats[0].d20floor!=json.D20 || dats[0].d20ceil!=json.D20){
                               maxvalue=dats[0].d20ceil;
                               minvalue=dats[0].d20floor;
                               raterequ=json.D20;
                           }else  if(dats[0].d40floor!=json.D40 || dats[0].d40ceil!=json.D40){
                               maxvalue=dats[0].d40ceil;
                               minvalue=dats[0].d40floor;
                               raterequ=json.D40;
                           }else  if(dats[0].d45floor!=json.D45 || dats[0].d45ceil!=json.D45 ){
                               maxvalue=dats[0].d45ceil;
                               minvalue=dats[0].d45floor;
                               raterequ=json.D40;
                           }
                           
                           
                           
                          html=html+"<tr>"+
                           "<tr><td  > <b>Maximum Value </b>" +maxvalue+ "</td></tr>"+
                           "<tr><td  > <b>Minimum Value </b>" +minvalue+ "</td></tr>"+
                           "<tr><td  > <b>Requested Value </b>" +raterequ+ "</td></tr>"+
                           "<tr><td   > <b>CUSTOMER </b>" +mloCategory[0].text+ "</td></tr>"+
                           "<tr><td  > <b>POL </b>" +row.pol+ "</td></tr>"+
                           "<tr><td  > <b>POD </b>" +row.fpod+ "</td></tr>";                          
                            
                           
                          // rvalid = true;
                           msg ="Row "+(index+1)+": OF Rate should not be greater then Rate Control .";
                       }
                       }

                   }
               
           
               });
           });
           
   $scope.transQuot.validRemarks=validRemarks;
           $scope.id = $stateParams.quotationId;
           $scope.transQuot.quotationNo = $stateParams.quotationId;
           if (!isvalid) {
               logger.logError(msg);
           }else if(rvalid){
               

               ngDialog.openConfirm({            
                   template:
                       
          ' <div class="modal-header">CONFIRMATION</div> '+
                       '  <div class="row"> '+
                       '  <div class="col-lg-12"> '+
                       '   <div class="col-lg-12"> '+
                       '  OF Rate less than or greater than rate control rate.Are you want to continue? '+
                       '    </div> '+
                       '   </div>  '+
                       '  </div> '+
                       '  <div class="modal-footer">'+

                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                       '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                       '  </div>'
                        ,
                   plain: true,
                   scope:$scope           
               }).then(function(value){
                   rvalid = false;          


                   $http.post('app/transCustrateReq/update', $scope.transQuot).success(function(data) {
                       if(data.success==true){
                           logger.logSuccess("Data Updated Successfully");
                           $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                       }else{
                           logger.logError(data.message);
                       }

                   }).error(function(data) {
                       logger.logError("Error Please Try Again");
                   });
               
               
               },function(reject){
                   console.log(reject);
                   
                   
               });
           
           
           }  else {
               $http.post('app/transCustrateReq/update', $scope.transQuot).success(function(data) {
                   if(data.success==true){
                       logger.logSuccess("Data Updated Successfully");
                       $location.path('/tscustRateRequest/view/' + data.lTransQuotBean[0].quotationNo);
                   }else{
                       logger.logError(data.message);
                   }

               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
           }
       }
       $('#dataOfIssuesDate').datetimepicker({
           format : 'DD/MM/YYYY',
           pickTime : false,
           minDate: "01/01/2015"
       });

       $("#dataOfIssuesDate").on("dp.change", function(e) {
           $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
       });
       $scope.today = function() {
           var today = new Date();
           var dd = today.getDate();
           var mm = today.getMonth() + 1;

           var yyyy = today.getFullYear();
           if (dd < 10) {
               dd = '0' + dd
           }
           if (mm < 10) {
               mm = '0' + mm
           }
           var today = dd + '/' + mm + '/' + yyyy;
           $scope.transQuot.dataOfIssues = today;
       }

       $scope.getMloList = function() {

           $('#mloMaster').selectivity({
               ajax : {
                   url : 'app/deadFreightQuotation/mlomaster',
                   dataType : 'json',
                   minimumInputLength : 2,
                   quietMillis : 250,
                   params : function(term, offset) {
                       return {
                           mlo : term,
                           page : 1 + Math.floor(offset / 30)
                       };
                   },
                   processItem : function(item) {
                       return {
                           id : item.id,
                           text : item.text,
                           paymentTerms : item.paymentTerm
                       };
                   },
                   results : function(data, offset) {
                       return {
                           results : data.commonUtilityBean,
                           more : (offset + data.commonUtilityBean.length > data.total_count)
                       };
                   }
               },
               allowClear : true,
               showSearchInputInDropdown : false,
               placeholder : ' ',
               templates : {
                   resultItem : function(item) {
                       return (

                       '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + item.text + '</l>' + '</div>'

                       );
                   }
               }
           }).on('selectivity-selected', function(obj) {
               console.log(obj);
               $scope.transQuot.paymentTerms = obj.item.paymentTerms;
               $http.post('app/Quotation/getPayerForMLO', obj.id).success(function(datas) {
                   $scope.payerList = datas;

               }).error(function(data) {

               });

           }).find(':text').blur(function() {
               var value = $(this).val();
               if (value.length == 0) {
                   $scope.payerList = [];

               }
           });

       }
       $scope.$watch('transQuot.mlo', function(newValue, oldValue) {
           if (newValue != '' && newValue != undefined) {

               var mloList = $filter('filter')($scope.mloList, {
                   id : newValue
               });

               $scope.transQuot.paymentTerms = mloList[0].paymentTerms;
               $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                   $scope.payerList = datas;

               }).error(function(data) {

               });
           } else {

           }
       });
       $scope.getQuotationType = function() {
           $http.get('app/customerRateRequest/quotType').success(function(data) {

               $scope.quotationTypeList = data.commonUtilityBean;

           }).error(function(data) {

           });       }
       $scope.containerTypeList=[];
       $scope.containerTypeBillingList=[];
       $scope.getTermsOfShipment = function() {

           var data = {};
           data["id"] = "FIFO";
           data["text"] = "FI/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/FO";
           data["text"] = "CY/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/CY";
           data["text"] = "FI/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/HK";
           data["text"] = "FI/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/FO";
           data["text"] = "HK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/CY";
           data["text"] = "HK/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/HK";
           data["text"] = "CY/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/CY";
           data["text"] = "CY/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/TK";
           data["text"] = "FI/TK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "TK/FO";
           data["text"] = "TK/FO";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "CY/TK";
           data["text"] = "CY/TK";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "TK/CY";
           data["text"] = "TK/CY";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "HK/TK";
           data["text"] = "HK/TK";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "TK/HK";
           data["text"] = "TK/HK";
           $scope.termsofshipmentList.push(data);
           
          
           
           data = {};
           data["id"] = "HK/HK";
           data["text"] = "HK/HK";
           $scope.termsofshipmentList.push(data);
           
           data = {};
           data["id"] = "OOG";
           data["text"] = "OOG";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "BREAKBULK";
           data["text"] = "BREAKBULK";
           $scope.containerTypeList.push(data);
        
           data = {};
           data["id"] = "LUMPSUM";
           data["text"] = "LUMPSUM";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "SPECIAL RATE";
           data["text"] = "SPECIAL RATE";
           $scope.containerTypeList.push(data);
           
           data = {};
           data["id"] = "SPECIAL RATE";
           data["text"] = "SPECIAL RATE";
           $scope.containerTypeBillingList.push(data);
           
           data = {};
           data["id"] = "JV TBL";
           data["text"] = "JV TBL";
           $scope.containerTypeBillingList.push(data);
           
       }

       $scope.addRow = function() {

           var data = {
               termsofshipment : 'FIFO',
               pol : '',
               potList : [ {
                   pot : ''
               } ],
               fpod : '',
               subValidfroms : '',
               subValidTos : '',
               qty1:0,
               qty2:0,
               qty3:0,
               rate1:0,
               rate2:0,
               rate3:0,
               chargesDetail:''
           }
           $scope.transQuot.chargesDetails.push(data);
           var len = $scope.transQuot.chargesDetails.length;
           $http.get('app/commonUtility/getSector').success(function(datas) {
               $scope.sectorList = datas.commonUtilityBean;
               $http.get('app/TransQuot/handsonData').success(function(datas) {
                   if (datas.success == true) {
                       var data = datas.ldata;
                       $scope.surcharge = data[0].surchargeDefault;
                       $scope.surchargesData = data[0].surchargeDefault;
                       $scope.defaultdata = angular.copy($scope.surchargesData);
                       $scope.container = data[0].container;
                       $scope.getSurchargeNOTDefault = data[0].surcharge;
                       $scope.accountheadData = data[0].accountheaddata;
                       var ser = len - 1
                       $('#service0' + ser).selectivity({
                           allowClear : true,
                           items : $scope.sectorList,
                           placeholder : '',
                           showSearchInputInDropdown : false
                       })
                       $('#service1' + ser).selectivity({
                           allowClear : true,
                           items : $scope.sectorList,
                           placeholder : '',
                           showSearchInputInDropdown : false
                       })

                       $('#subValidToDate' + ser).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       })
                       $("#subValidToDate" + ser).on("dp.change", function(e) {
                           var date = from.split("/");
                           from = new Date(date[2], date[1] - 1, date[0]);
                           var to = e.date._d;
                           if (to < from) {
                               logger.logError("Please Select Valid To greater then  Valid From");
                               $("#subValidTo" + ser).val('')
                           }

                       });
                       $('#subValidfromDate' + ser).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       })
                       $("#subValidfromDate" + ser).on("dp.change", function(e) {
                           var to = $("#subValidTo" + ser).val();
                           var date = to.split("/");
                           to = new Date(date[2], date[1] - 1, date[0]);

                           var from = e.date._d;
                           if (to < from) {
                               logger.logError("Please Select Valid From less then  Valid To");
                               $("#subValidfrom" + ser).val('')
                           }

                       });

                       var ln = len - 1;
                       var total = angular.copy($scope.container);
                       total[0] = "TYPE OF CHARGES (TOTAL)";
                       hideActivePapers(0 + "" + ln, 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[len - 1].potList, ln);
                       hideActivePapers(ln, 'handsonresult', [], total, $scope.transQuot.chargesDetails[len - 1].potList, ln);

                       colHeaderList = $("#handsonresult" + ln).handsontable("getColHeader");
                       if (colHeaderList != undefined && colHeaderList.length > 0) {
                           colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                           $("#handsonresult" + ln).handsontable("updateSettings", {
                               colHeaders : colHeaderList
                           });
                       }
                       $('#handson0' + ln).css("z-index", 999999);
                       angular.forEach($scope.transQuot.chargesDetails[len - 1].potList, function(potList, index) {
                           var idx = index + 1;

                           var surchargesData = 'surchargesData' + index;
                           $('#handson' + idx + "" + ln).css("z-index", $('#handson' + idx + "" + ln).css("z-index") - 1000);

                           $scope["surchargesData" + index] = [];
                           $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                           hideActivePapers(idx + "" + ln, 'handson', $scope["surchargesData" + index], $scope.container, $scope.transQuot.chargesDetails[len - 1].potList);

                       })

                   }
               }).error(function(data) {

               });
           }).error(function(data) {

           });
       }

       $scope.voyagefunc = function(list) {
           $('#voyage_id').selectivity({
               allowClear : true,
               items : list,
               placeholder : '',
               value : $scope.transQuot.voyage,
               showSearchInputInDropdown : false,
               multiple : true
           }).on('selectivity-selected', function(obj) {
               //var data = $('#voyage_id').selectivity('val');
               var data = ($('#voyage_id').selectivity('val') || []).filter(v => v); //removing null and empty
               $scope.transQuot.voyage = data.join();
               data = data.join("','")

               $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#voyage_id').selectivity('remove', value);
                   var data = $('#voyage_id').selectivity('val');
                   $scope.transQuot.voyage = data.join();
                   data = data.join("','")

               });
           }).find(':text').blur(function() {
               $('#voyage_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#voyage_id').selectivity('remove', value);
                   var data = $('#voyage_id').selectivity('val');
                   $scope.transQuot.voyage = data.join();
                   data = data.join("','")

               });
           });
       }

       $scope.vesselfunc = function(list) {
           $('#vessel_id').selectivity({
               allowClear : true,
               items : list,
               placeholder : '',
               value : $scope.transQuot.vessel,
               showSearchInputInDropdown : false,
               multiple : true
           }).on('selectivity-selected', function(obj) {
               console.log($('#vessel_id').selectivity('val'));

               var data = $('#vessel_id').selectivity('val');
               $scope.transQuot.vessel = data.join();
               data = data.join("','")

               $http.post('app/TransQuot/getVesselVoyage', data).success(function(datas) {
                   $scope.voyageList = datas;
                   $scope.voyagefunc($scope.voyageList);
               }).error(function(data) {

               });
               $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');
                   $('#vessel_id').selectivity('remove', value);
                   var data = $('#vessel_id').selectivity('val');
                   $scope.voyageList = [];

                   if (data.length > 0) {
                       $scope.transQuot.vessel = data.join();
                       data = data.join("','");

                       $http.post('app/TransQuot/getVesselVoyage', data).success(function(datas) {
                           $scope.voyageList = datas;
                           $scope.voyagefunc($scope.voyageList);
                       }).error(function(data) {

                       });
                   } else {
                       $scope.transQuot.vessel = '';
                       $scope.voyagefunc($scope.voyageList);
                   }
               });
           }).find(':text').blur(function() {
               $('#vessel_id').find('.fa-remove').on('click', function(obj) {
                   var value = $(this).closest('.selectivity-multiple-selected-item').attr('data-item-id');

                   $('#vessel_id').selectivity('remove', value);

                   var data = $('#vessel_id').selectivity('val');

                   $scope.voyageList = [];

                   if (data.length > 0) {
                       $scope.transQuot.vessel = data.join();
                       data = data.join("','");

                       $http.get('app/commonUtility/voyageList?vesselCode='+data).success(function(datas) {
                           $scope.voyageList = datas;
                           $scope.voyagefunc($scope.voyageList);
                       }).error(function(data) {

                       });
                   } else {
                       $scope.transQuot.vessel = '';
                       $scope.voyagefunc($scope.voyageList);
                   }

               });
           });

       }
       $scope.phcpayerList=[];
       $scope.getDropdownValues = function() {

           $scope.getQuotationType();
           $scope.getTermsOfShipment();
           //  $scope.getMloList();
           $http.get('app/commonUtility/getSector').success(function(datas) {
               $scope.sectorList = datas.commonUtilityBean;
               $('#service00').selectivity({
                   allowClear : true,
                   items : $scope.sectorList,
                   placeholder : '',
                   showSearchInputInDropdown : false
               })
               $('#service10').selectivity({
                   allowClear : true,
                   items : $scope.sectorList,
                   placeholder : '',
                   showSearchInputInDropdown : false
               })
           }).error(function(data) {

           });
           $http.get('app/Quotation/getPayer').success(function(datas) {
               $scope.phcpayerList = datas;
           }).error(function(data) {

           });
           $scope.vesselfunc($scope.vesselList);
           $scope.voyagefunc($scope.voyageList);
           $http.get('app/TransQuot/getVessel').success(function(datas) {
               $scope.vesselList = datas;
               $scope.vesselfunc($scope.vesselList);
           }).error(function(data) {

           });
           $http.get('app/TransQuot/getPod').success(function(datas) {
               $scope.portList = datas;
           }).error(function(data) {

           });
           $http.get('app/TransQuot/getPotPort').success(function(datas) {
               $scope.portpotList = datas;
           }).error(function(data) {

           });
           $http.get('app/customerRateRequest/polport').success(function(datas) {
               $scope.polPort = datas.commonUtilityBean;
           }).error(function(data) {

           });
           $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
               $scope.mloList = datas.lQuotationBean;
           }).error(function(data) {

           });
           $scope.transQuot = {
               dataOfIssues : '',
               mlo : '',
               remarks : '',
               payerName : '',
               vessel : '',
               voyage : '', 
               quotationType : '',
               phcPayer:'',
               custEmailId:'',
               prmoc:false,
               tsJalAc:false,
               containerType:'',
               containerTypeBilling:'',
               teus:0,
               projVolume:0,
               allinrate:true,
               chargesDetails : [ {
                   termsofshipment : 'FIFO',
                   pol : '',
                   potList : [ {
                       pot : ''
                   } ],
                   fpod : '',
                   subValidfroms : '',
                   subValidTos : '',
                   qty1:0,
                   qty2:0,
                   qty3:0,
                   rate1:0,
                   rate2:0,
                   rate3:0,
                   chargesDetail:''
               } ]
           }
           $scope.today();
           $http.get('app/TransQuot/handsonData').success(function(datas) {
               if (datas.success == true) {
                   var data = datas.ldata;
                   $scope.surcharge = data[0].surchargeDefault;
                   $scope.surchargesData = data[0].surchargeDefault;
                   $scope.defaultdata = angular.copy($scope.surchargesData);
                   $scope.container = data[0].container;
                   $scope.getSurchargeNOTDefault = data[0].surcharge;
                   $scope.accountheadData = data[0].accountheaddata;
                   $('#subValidToDate0').datetimepicker({
                       format : 'DD/MM/YYYY',
                       pickTime : false,
                       minDate: "01/01/2015"
                   })
                   $("#subValidToDate0").on("dp.change", function(e) {
                       var from = $("#subValidfrom0").val();
                       var date = from.split("/");
                       from = new Date(date[2], date[1] - 1, date[0]);
                       var to = e.date._d;
                       if (to < from) {
                           logger.logError("Please Select Valid To greater then  Valid From");
                           $("#subValidTo0").val('')
                       }

                   });
                   $('#subValidfromDate0').datetimepicker({
                       format : 'DD/MM/YYYY',
                       pickTime : false,
                       minDate: "01/01/2015"
                   })
                   $("#subValidfromDate0").on("dp.change", function(e) {
                       var to = $("#subValidTo0").val();
                       var date = to.split("/");
                       to = new Date(date[2], date[1] - 1, date[0]);

                       var from = e.date._d;
                       if (to < from) {
                           logger.logError("Please Select Valid From less then  Valid To");
                           $("#subValidfrom0").val('')
                       }

                   });

                   hideActivePapers("00", 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.chargesDetails[0].potList, "0");

                   var total = angular.copy($scope.container);
                   total[0] = "TYPE OF CHARGES (TOTAL)";
                   hideActivePapers("0", 'handsonresult', [], total, $scope.transQuot.chargesDetails[0].potList, "0");

                   colHeaderList = $("#handsonresult0").handsontable("getColHeader");
                   if (colHeaderList != undefined && colHeaderList.length > 0) {
                       colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                       $("#handsonresult0").handsontable("updateSettings", {
                           colHeaders : colHeaderList
                       });
                   }
                   $('#handson00').css("z-index", 999999);
                   angular.forEach($scope.transQuot.chargesDetails[0].potList, function(potList, index) {
                       var idx = index + 1;
                       $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                       $scope["surchargesData" + index] = [];
                       $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                       hideActivePapers(idx + "0", 'handson', angular.copy($scope.surchargesData), angular.copy($scope.container), $scope.transQuot.chargesDetails[0].potList, "0");
                   });

               }
           }).error(function(data) {

           });

       }

       $scope.data = function() {
           $scope.id = $stateParams.quotationId;
           if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
               $scope.edittransData();
               $scope.edit = true;
           } else {
               $scope.edit = false;
               $scope.getDropdownValues();
           }
       }
       $scope.data();
       function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

           var hot = $("#" + handsontable + "" + index).handsontable({
               data : data,
               fillHandle : false,

               minSpareRows : 1,
               colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ,"NIL"],
               colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90,90 ],
               columns : [ {

                   "data" : "Type",
                   "type" : 'autocomplete',
                   "source" : $scope.getSurchargeNOTDefault,
                   "strict" : false
               }, {
                   "data" : "M20",
                   "format" : "0.00",
                   "type" : "numeric",
                   "default" : 0.0
               }, {
                   "data" : "M40",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "M45",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D20",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D40",
                   "format" : "0.00",
                   "type" : "numeric"
               }, {
                   "data" : "D45",
                   "format" : "0.00",
                   "type" : "numeric"
               },  {

                   "data" : "nilvalues",
                   "type" : 'autocomplete',
                   "source" : ["NIL"],
                   "strict" : false
               }],
               autoWrapRow : true,
               contextMenu : true,
               onChange : function(changes, source) {

                   if (index.length > 1) {
                       $scope.sumofhandson(potList, index.substr(1, 2));
                       source = 'convert';
                   }

               },

               afterChange : function(changes, source) {

                   if (source === 'convert')
                       return;

                   var r, g, b, hex, i = 0, len, value;
                   if (changes != null) {

                       value = changes[i][3];
                       console.log(i);
                       var columnHeader = changes[i][1];
                       var rownum = changes[i][0];

                       var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                       var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                    
                       var newval = changes[i][3];

                       if (columnHeader == 'Type') {

                           if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                               $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                               $scope.sumofhandson(potList, index.substr(1, 2));
                               return;
                           }
                           if (changes[i][3] != changes[i][2]) {
                               var data = $("#" + handsontable + "" + index).handsontable('getData');

                               var vaild = false;
                               angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                   if (handsondata!=null){
                                   if (handsondata.trim() == changes[i][3].trim()) {
                                       vaild = true;
                                   }
                                   }
                               });

                               if (!vaild) {
                                   $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                   $scope.sumofhandson(potList, index.substr(1, 2));
                                   logger.logError(changes[i][3] + " Surcharge not present in system");
                                   return;
                               }
                               var evaild = true;
                               angular.forEach(data, function(handsondata, index) {
                                   if (index != rownum) {
                                       if (handsondata.Type!=null){
                                       if (handsondata.Type.trim() == changes[i][3].trim()) {
                                           evaild = false;
                                       }
                                       }
                                   }

                               });

                               if (!evaild) {
                                   $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                   $scope.sumofhandson(potList, index.substr(1, 2));
                                   logger.logError(changes[i][3] + " Already exists");
                                   return;
                               }

                               for (var i = 1; i <= 6; i++) {
                                   $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                               }
                           }

                           angular.forEach(potList, function(potList, potindex) {
                               if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                   var ipotindex = potindex + 1;
                                   var jsondata = {
                                       'Type' : value,
                                       'M20' : 0.00,
                                       'M40' : 0.00,
                                       'M45' : 0.00,
                                       'D20' : 0.00,
                                       'D40' : 0.00,
                                       'D45' : 0.00,
                                       'nilvalues':''
                                   };
                                   var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                   var filtereslab = '';
                                   angular.forEach(data, function(handson, hix) {
                                       if (handson.Type == value) {
                                           filtereslab = handson;
                                       }
                                   });

                                   if (filtereslab == undefined || filtereslab.length == 0) {

                                     //  data[data.length - 1] = jsondata;
                                       // $("#handson"+ipotindex +
                                       // parentIndex).handsontable('alter',parseInt(data.length-1),1);

                                       // $("#handson"+ipotindex +
                                       // parentIndex).handsontable("render");

                                     //  $("#handson" + ipotindex + parentIndex).handsontable("loadData", angular.copy(data));
                                   }

                               }

                           });

                       }
                       if (columnHeader == "M20") {
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                       }

                       if (columnHeader == "D20") {
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                       }
                       if(columnHeader ==  "nilvalues"  && value == "NIL"){
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                       }
                       var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                       if(nilvaludata  ==  "NIL"){

                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                           $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                           $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                       
                       }
                   }

               },
               cells : function(r, c, prop) {
                   var cellProperties = {};
                   // var row= 2;



                   cellProperties.readOnly = true;


                   /*
                    * var len = $scope.defaultdata.length;
                    * 
                    * for (var i = 0; i < len; i++) { if (r === i && c === 0)
                    * cellProperties.readOnly = true; }
                    */
                   return cellProperties;
               }

           });

       }

       $scope.sumofhandson = function(potList, index) {
           var griddata = [];
           var resultdata = [];
           var first = [];
           var valueWhole = [];
           griddata = $('#handson0' + '' + index).handsontable('getData');
           resultdata = angular.copy(griddata);
           $scope.redata=[];
        /*   for ( var key in resultdata) {

               if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                   first[resultdata[key].Type] = resultdata[key];                
                  

               }
               if (resultdata[key].Type == null) {
                   resultdata.splice(key, 1);
               }

           }*/
           
           angular.forEach(resultdata, function(bean, key) {
               if (resultdata[key] != undefined ) {
                   first[resultdata[key].Type] = resultdata[key];                
                  

               }
               if (resultdata[key].Type == null) {
                   resultdata.splice(key, 1);
               }
           });
           
           angular.forEach(potList, function(potList, indx) {
               var secdata = [];
               var temp = [];
               indx = indx + 1;

               secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
               for ( var key in secdata) {
                   if (secdata[key] != undefined && secdata[key].Type != null)
                       temp[secdata[key].Type] = secdata[key];

               }

               for ( var key in resultdata) {
                   if (resultdata[key] != undefined)
                       var value = temp[resultdata[key].Type];

                   if (value != undefined) {
                       resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                       resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                       resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                       resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                       resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                       resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                       resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                       resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                    
                       
                 
                   }

               }
               for ( var key in secdata) {
                   if (secdata[key] != undefined && secdata[key].Type != null) {
                       temp[secdata[key].Type] = secdata[key];
                       var value = first[secdata[key].Type];
                       var vlWhl = valueWhole[secdata[key].Type];
                       if (value == undefined)
                           resultdata.push(secdata[key]);
                       valueWhole[secdata[key].Type] = secdata[key];

                   }

               }

           });
           var fullData = [];
           angular.forEach(resultdata, function(frtlist, fidx) {
               var type = [];
               type[0] = frtlist.Type;
               if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                   type = frtlist.Type.split("-");
               }
               angular.forEach(resultdata, function(seclist, sidx) {
                   var type1 = [];
                   type1[0] = seclist.Type;
                   if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                       type1 = seclist.Type.split("-");
                   }

                   if (sidx != fidx && type[0] == type1[0]) {
                       var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                       var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                       var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                       var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                       var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                       var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                       
                       
                       //var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                       
                       var data = {};
                       data = {
                           Type : type1[0],
                           M20 : M20,
                           M40 : M40,
                           M45 : M45,
                           D20 : D20,
                           D40 : D40,
                           D45 : D45,
                         //  nilvalues:nilvalues
                       }

                       var filtereslab = $filter('filter')(fullData, {
                           Type : type1[0]
                       });
                       if (filtereslab == undefined || filtereslab.length == 0) {
                           fullData.push(data);
                       }

                   }
               })
           })

             angular.forEach(resultdata, function(frtlist, sidx) {
                 var type = [];
                 type[0] = frtlist.Type;
                 if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                     type = frtlist.Type.split("-");
                 }
                
                 var filtereslab = $filter('filter')(fullData, {
                     Type : type[0]
                 });
               var  data = {
                         Type : type[0],
                         M20 : M20,
                         M40 : M40,
                         M45 : M45,
                         D20 : D20,
                         D40 : D40,
                         D45 : D45,
                       //  nilvalues:''
                     }
                 if (filtereslab == undefined || filtereslab.length == 0) {
                     fullData.push(frtlist);
                 }
                     
             });
               
          
                 
           var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
           var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
           var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
           var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
           var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
           angular.forEach(resultdata, function(list, indx) {

               M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
               M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
               M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
               D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
               D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
               D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
              // nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
               if (list.Type != null && list.Type != undefined) {
                   if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                       RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                       RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                       RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                       RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                       RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                       RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                       //Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }
                   if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                       IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                       IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                       IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                       IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                       IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                       IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //   IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }

                   if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                       OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                       OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                       OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                       OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                       OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                       OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                    //   OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                   }
                   if (list.Type.indexOf('T/S THC') != -1) {

                       THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                       THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                       THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                       THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                       THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                       THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
                 //      THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                   }
               }
           });

           angular.forEach(resultdata, function(frtlist, fidx) {
               var exist = true;

               angular.forEach(fullData, function(full, idx) {

                   if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                       exist = false;
                   }

               });
               if (exist) {
                   fullData.push(frtlist);
               }
           });

           fullData.push({
               "Type" : 'TOTAL T/S THC',
               "M20" : THCM20,
               "M40" : THCM40,
               "M45" : THCM45,
               "D20" : THCD20,
               "D40" : THCD40,
               "D45" : THCD45,
               //"nilvalues":THCnilvalues

           })
           fullData.push({
               "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
               "M20" : OFM20,
               "M40" : OFM40,
               "M45" : OFM45,
               "D20" : OFD20,
               "D40" : OFD40,
               "D45" : OFD45,
              // "nilvalues":OFnilvalues
           })
            angular.forEach(fullData, function(data, sidx) {
              data.nilvalues='';
          })
           $("#handsonresult" + index).handsontable("loadData", fullData);
           
           $("#handsonresult" + index).handsontable("updateSettings",{
               cells: function (row, col, prop) {
                   var cellProperties = {};
                   cellProperties.readOnly = true;
               
               
                   return cellProperties;
                 }
               });


       }
       $scope.removeRow = function() {
           $scope.tablerow = [];
           angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
               var check = row.select;// $('#section' + index + ':checked').val();
               console.log(index);
               if (check == undefined || check == "") {
                   $scope.tablerow.push(row);
               } else {

               }
           });
           $scope.transQuot.chargesDetails = $scope.tablerow;
       };

       $scope.cancel = function() {
           $location.path("/tscustRateRequest/list").search({'quotationNo': $stateParams.quotationId});

       };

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



});
app.controller('transcrrtableCtrl', function($scope, $http, $filter, logger, sfsRateService) {

    /*
     * SFS RATE (F3895) -- the customer's filed minimum rates for this lane.
     *
     * A T/S request is priced leg by leg, so the floor is compared against the
     * combined POL -> FPOD figures in #handsonresult, which is also what the
     * save paths read. The floor is cached on the row itself and rendered
     * read-only underneath the result grid.
     */
    $scope.$watchCollection(function() {
        if (!$scope.row) {
            return [];
        }
        // The customer is watched too -- it can be picked after the lane.
        return [ $scope.row.pol, $scope.row.fpod, $scope.row.subValidfroms, $scope.row.subValidTos,
                 $scope.transQuot ? $scope.transQuot.mlo : null ];
    }, function(newValues, oldValues) {
        if (angular.equals(newValues, oldValues) || !$scope.row || newValues.length < 5) {
            return;
        }

        var rowIndex = $scope.trIndex;
        var mloCode = newValues[4];

        $scope.row.sfsFloor = null;
        try { $("#handsonSFS" + rowIndex).empty(); } catch (e) { /* grid not rendered yet */ }

        var lookup = sfsRateService.fetchFloor(mloCode, newValues[0], newValues[1], newValues[2], newValues[3]);
        if (!lookup) {
            return;
        }

        lookup.then(function(floor) {
            // Customers without a filed SFS rate are the normal case -- stay quiet.
            if (!floor) {
                return;
            }
            $scope.row.sfsFloor = floor;
            handTransSfs(rowIndex, floor.handson, floor.sfsNo);
        });
    });

    function handTransSfs(index, data, sfsNo) {
        $("#handsonSFS" + index)
            .html('<div class="mrg-header"><strong>SFS Rate: ' + sfsNo + '</strong></div><div class="table-wrapper"></div>');

        $("#handsonSFS" + index + " .table-wrapper").handsontable({
            data : data,
            fillHandle : false,
            minSpareRows : 0,
            contextMenu : false,
            manualColumnResize : false,
            manualRowResize : false,
            readOnly : true,
            disableVisualSelection : true,
            colHeaders : [ "SFS RATE - TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90 ],
            columns : [ {
                "data" : "Type"
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "nilvalues"
            } ],
            autoWrapRow : true
        });
    }

    var handsonjson={};
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90 ,90],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,
            onChange : function(changes, source) {

                if (index.length > 1) {
                    $scope.sumofhandson(potList, index.substr(1, 2));
                    source = 'convert';
                }

            },

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];

                    var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                    var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                    var newval = changes[i][3];

                    if (columnHeader == 'Type') {
                        for (var i = 1; i <= 6; i++) {
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                        }

                        angular.forEach(potList, function(potList, potindex) {
                            if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                var ipotindex = potindex + 1;
                                var jsondata = {
                                    'Type' : value,
                                    'M20' : 0.00,
                                    'M40' : 0.00,
                                    'M45' : 0.00,
                                    'D20' : 0.00,
                                    'D40' : 0.00,
                                    'D45' : 0.00,
                                    //'nilvalues':''
                                };
                                var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                var filtereslab = '';
                                angular.forEach(data, function(handson, hix) {
                                    if (handson.Type == value) {
                                        filtereslab = handson;
                                    }
                                });

                                if (filtereslab == undefined || filtereslab.length == 0) {

                                    data[data.length - 1] = jsondata;
                                    // $("#handson"+ipotindex +
                                    // parentIndex).handsontable('alter',parseInt(data.length-1),1);

                                    // $("#handson"+ipotindex +
                                    // parentIndex).handsontable("render");

                                    $("#handson" + ipotindex + parentIndex).handsontable("loadData", data);
                                }

                            }

                        });

                    }
                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }
                    
                    if(columnHeader ==  "nilvalues"  && value == "NIL"){
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                    }
                    var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                    if(nilvaludata  ==  "NIL"){

                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                    
                    }
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};
                // var row= 2;

                /*
                 * var len = $scope.defaultdata.length;
                 * 
                 * for (var i = 0; i < len; i++) { if (r === i && c === 0)
                 * cellProperties.readOnly = true; }
                 */
                return cellProperties;
            }

        });

    }

    $scope.sumofhandson = function(potList, index) {
        var griddata = [];
        var resultdata = [];
        var first = [];
        var valueWhole = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata=[];
     /*   for ( var key in resultdata) {

            if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }

        }*/
        
        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined ) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });
        
        angular.forEach(potList, function(potList, indx) {
            var secdata = [];
            var temp = [];
            indx = indx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);

                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    var vlWhl = valueWhole[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);
                    valueWhole[secdata[key].Type] = secdata[key];

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    });
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

          angular.forEach(resultdata, function(frtlist, sidx) {
              var type = [];
              type[0] = frtlist.Type;
              if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                  type = frtlist.Type.split("-");
              }
             
              var filtereslab = $filter('filter')(fullData, {
                  Type : type[0]
              });
            var  data = {
                      Type : type[0],
                      M20 : M20,
                      M40 : M40,
                      M45 : M45,
                      D20 : D20,
                      D40 : D40,
                      D45 : D45
                  }
              if (filtereslab == undefined || filtereslab.length == 0) {
                  fullData.push(frtlist);
              }
                  
          });
            
              
        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0;
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0;
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0;
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0;
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0;
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,

        })
       angular.forEach(fullData, function(data, sidx) {
           data.nilvalues='';
       })
        $("#handsonresult" + index).handsontable("loadData", fullData);
        
        $("#handsonresult" + index).handsontable("updateSettings",{
            cells: function (row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;
            
            
                return cellProperties;
              }
            });


    }

    $scope.potportCheck = function(port, object) {
        if (port != '' && port != null && port != "null") {
            var filtereslab = $filter('filter')($scope.portpotList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }
        }
        return true;
    }

    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.$watch('transQuot.chargesDetails[trIndex].termsofshipment', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var fpod = $scope.transQuot.chargesDetails[$scope.$index].fpod;
            var pol = $scope.transQuot.chargesDetails[$scope.$index].pol;

            var portList = $scope.transQuot.chargesDetails[$scope.$index].potList;

            var length = $scope.transQuot.chargesDetails[$scope.$index].potList.length;
            handsonjson={};
            handsonjson['handson0' + $scope.$index]=$("#handson0" + $scope.$index).handsontable("getData");
            
            $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
            
           
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$index]=$("#handson" + idxs + $scope.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

            });
            var length = $scope.transQuot.chargesDetails[$scope.$index].potList.length;
            $scope.transQuot.chargesDetails[$scope.$index].termsofshipment = newValue;
            if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                
                console.log(handsonjson);
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge"),handsonjson['handson' + idx + $scope.$index]);
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                        }

                    }

                });
                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0'  + $scope.$index]));

                }

            } else if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY' 
                || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Loading"));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Discharge"));

            } else if ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/TK') {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });
            } else {
                $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

                });
            }

            $scope.sumofhandson($scope.transQuot.chargesDetails[$scope.$index].potList, $scope.$index);
        } else {

        }
    });
    $scope.$watch('transQuot.chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var pol = newValue;
            var fpod = $scope.transQuot.chargesDetails[$scope.$index].fpod;
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                    if (potList.pot == newValue) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }

            });

          /*  if (fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                if (fpod == newValue) {
                    $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                    logger.logError("Please select different POL ,POT and FPOD");
                    return false;
                }
            }*/
           
            handsonjson={};
            handsonjson['handson0' + $scope.$index]=$("#handson0" + $scope.$index).handsontable("getData");
            
            $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
            
           
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$index]=$("#handson" + idxs + $scope.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

            });
            
            
            var length = $scope.transQuot.chargesDetails[$scope.$index].potList.length;
            if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                
           
                
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$index]));

                }

            } else if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY' 
                || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'+ incre + $scope.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson' + length + $scope.$index]));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson' + length + $scope.$index]));

            } else if ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment ==  'FI/HK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/TK') {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +  idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' +idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + + incre + $scope.$index]));
                        }
                    }

                });
            } else {
                $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

                });
            }

            if ($scope.transQuot.chargesDetails[$scope.$index].potList.length > 0) {
                if ($scope.transQuot.chargesDetails[$scope.$index].potList[0].pot != null && $scope.transQuot.chargesDetails[$scope.$index].potList[0].pot != '' && $scope.transQuot.chargesDetails[$scope.$index].potList[0].pot != undefined && $scope.transQuot.chargesDetails[$scope.$index].potList[0].pot != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson0" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + $scope.transQuot.chargesDetails[$scope.$index].potList[0].pot + ")";
                        $("#handson0" + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            if ($scope.transQuot.chargesDetails[$scope.$index].potList.length == 0) {
                if ($scope.transQuot.chargesDetails[$scope.$index].fpod != null && $scope.transQuot.chargesDetails[$scope.$index].fpod != '' && $scope.transQuot.chargesDetails[$scope.$index].fpod != undefined && $scope.transQuot.chargesDetails[$scope.$index].fpod != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson0" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + fpod + ")";
                        $("#handson0" + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            $scope.sumofhandson($scope.transQuot.chargesDetails[$scope.$index].potList, $scope.$index);
        } else {

        }
    });

    $scope.$watch('transQuot.chargesDetails[trIndex].fpod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var fpod = newValue;
            var pol = $scope.transQuot.chargesDetails[$scope.$index].pol;
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                    if (potList.pot == newValue) {
                        $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }

            });

           /* if (pol != null && pol != '' && pol != undefined && pol != '') {
                if (pol == newValue) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    logger.logError("Please select different POL ,POT and FPOD");
                    return false;
                }
            }*/
            handsonjson={};
            var potindex = $scope.transQuot.chargesDetails[$scope.$index].potList.length;
            handsonjson['handson0' +  $scope.$index]=$("#handson0" + $scope.$index).handsontable("getData");
            $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$index]=$("#handson" + idxs + $scope.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

            });
            
             

            var length = $scope.transQuot.chargesDetails[$scope.$index].potList.length;
            if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||$scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }

                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$index]));

                }

            } else if (($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY' 
                || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$index]));
                        }
                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }

                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson'  + length + $scope.$index]));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$index,$("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson'  + length + $scope.$index]));

            } else if ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/TK') {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson'  + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$index]));
                        }
                    }

                });
            } else {
                $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

                });
            }

            if (potindex > 0) {

                var potidx = potindex - 1;
                if ($scope.transQuot.chargesDetails[$scope.$index].potList[potindex - 1].pot != null && $scope.transQuot.chargesDetails[$scope.$index].potList[potindex - 1].pot != '' && $scope.transQuot.chargesDetails[$scope.$index].potList[potindex - 1].pot != undefined && $scope.transQuot.chargesDetails[$scope.$index].potList[potindex - 1].pot != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson" + potindex + "" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[$scope.$index].potList[potindex - 1].pot + '-' + newValue + ")";
                        $("#handson" + potindex + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }

            if (potindex == 0) {

                if (pol != null && pol != '' && pol != undefined && pol != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson" + potindex + "" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
                        $("#handson" + potindex + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            $scope.sumofhandson($scope.transQuot.chargesDetails[$scope.$index].potList, $scope.$index);
        } else {

        }
    });
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }

    $scope.addHandsoncyfoficy = function(index,data, port, Type,previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        });

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
            //"nilvalues":''
        }
        
        var singaport=false;
        
        var sinportspol = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].pol
        },true);
        
        var sinportsfpod = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].fpod
        },true);
        
        if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
            singaport=true;
        }
        
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                
                var sinportspot = $filter('filter')($scope.sinports, {
                    id : row.pot
                },true);
                
                if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                    singaport=true;                       
                }

            });
        }
        
        if(singaport){
            
            var filtereslab = $filter('filter')($scope.tsthccost, {
                ACCOUNT_HEAD : value
            },true);
            if(filtereslab!=undefined && filtereslab.length>0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" : filtereslab[0].m20,
                        "M40" :filtereslab[0].m40,
                        "M45" : filtereslab[0].m45,
                        "D20" : filtereslab[0].d20,
                        "D40" : filtereslab[0].d40,
                        "D45" : filtereslab[0].d45,
                      
                    }
            }
          
        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            });
            if(filtereslab!=undefined && filtereslab.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :filtereslab[0].M20,
                        "M40" :filtereslab[0].M40,
                        "M45" :filtereslab[0].M45,
                        "D20" :filtereslab[0].D20,
                        "D40" :filtereslab[0].D40,
                        "D45" :filtereslab[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }
           

        }
        list.push(newdate);

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
               
                list.push(row);
               
            }

        });

        return list;
    }
    $scope.addHandsonchange = function(index,data, port, Type,previousdata) {

      
        
        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        });

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
                "Type" : value + typeval,
                "M20" : 0.00,
                "M40" : 0.00,
                "M45" : 0.00,
                "D20" : 0.00,
                "D40" : 0.00,
                "D45" : 0.00,
              
            }
        if(value == 'T/S THC PORT KLANG  WEST PORT'){
            newdate = {
                    "Type" : value + typeval,
                    "M20" : 39.6,
                    "M40" : 59.7,
                    "M45" : 68.4,
                    "D20" : 39.9,
                    "D40" : 59.7,
                    "D45" : 68.4,
                  
                }
               
        }
        if(value == 'T/S THC COLOMBO'  || value == 'T/S THC SOUTH ASIA GATEWAY TERMINAL'){
            newdate = {
                  "Type" : value + typeval,
                  "M20" : 41.00,
                  "M40" : 62.00,
                  "M45" : 75.00,
                  "D20" : 41.00,
                  "D40" : 62.00,
                  "D45" : 75.00,
               
              }
             
      }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            });
            if(filtereslab!=undefined && filtereslab.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :filtereslab[0].M20,
                        "M40" :filtereslab[0].M40,
                        "M45" :filtereslab[0].M45,
                        "D20" :filtereslab[0].D20,
                        "D40" :filtereslab[0].D40,
                        "D45" :filtereslab[0].D45,
                      
                    }
            }
           

        }
       

        if (Type == 'Loading'  && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
               
                list.push(row);
             
            }

        });

        if (Type == 'Discharge' && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        return list;
    }
    
    
    

    $scope.checkdataexist = function(port, value) {   
        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        });

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }

});


app.controller('transCRRtablepotCtrl', function($scope, $http, $filter, logger) {


    $scope.$watch('transQuot.chargesDetails[trIndex].potList[portIndex].pot', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pol = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol;
            var fpod = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod;

            if (pol != null && pol != '' && pol != undefined && pol != '') {
                if (pol == newValue) {
                    $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                    logger.logError("Please select different POL ,POT and FPOD");
                    return false;
                }
            }

            if (fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                if (fpod == newValue) {
                    $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                    logger.logError("Please select different POL ,POT and FPOD");
                    return false;
                }
            }
            angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {
                if (idx != $scope.$index) {
                    if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                        if (potList.pot == newValue) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                            logger.logError("Please select different POL ,POT and FPOD");
                            return false;
                        }
                    }
                }

            });
            
           var handsonjson={}; 

            var potindex = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length;
            handsonjson['handson0' +  $scope.$parent.$parent.$index]=$("#handson0"  +  $scope.$parent.$parent.$index).handsontable("getData");
            $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol));
            angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$parent.$parent.$index]=$("#handson"  + idxs + $scope.$parent.$parent.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot));

            });
            
            
            var polength = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length - 1;
            var length = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length;
            if (($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/FO'  ||$scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/TK'  || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'TK/FO'  || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/HK') && pol != '') {
                var polength = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length - 1;
                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'  + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson'  + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'  +  idx + $scope.$parent.$parent.$index]));
                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$parent.$parent.$index]));
                        }

                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$parent.$parent.$index,$("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$parent.$parent.$index]));
                    $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$parent.$parent.$index,$("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$parent.$parent.$index]));

                }

            } else if (($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/CY' 
                || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'HK/CY'
                    || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' +idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$parent.$parent.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod = '';
                    return false;
                }

                $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$parent.$parent.$index,$("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson' + length + $scope.$parent.$parent.$index]));
                $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($scope.$parent.$parent.$index,$("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson' + length + $scope.$parent.$parent.$index]));

            } else if ($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/HK') {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));

                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($scope.$parent.$parent.$index,$("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
                        }
                    }

                });
            } else {
                $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol));
                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot));

                });
            }

            angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {
                if (potList.pot != '') {
                    var index = $scope.$parent.$parent.$index;
                    var len = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length;

                    var idxs = idx + 1;

                    if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                        var colHeaderList = []
                        colHeaderList = $("#handson" + len + $scope.$parent.$parent.$index).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[len - 1].pot + '-' + fpod + ")";
                            $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    } else if (idx != len - 1) {
                        var idxs = idx + 1;
                        var colHeaderList = []
                        colHeaderList = $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot + '-' + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idxs].pot + ")";
                            $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    }

                }
            });

            var colHeaderList = []
            colHeaderList = $("#handson0" + $scope.$parent.$parent.$index).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[0].pot + ")";
                $("#handson0" + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }
            $scope.sumofhandson($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, $scope.$parent.$parent.$index);

        } else {/*
                    if (($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment  == 'CY/FO' || 
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment  == 'FI/CY' || 
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment  == 'CY/HK' || 
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment  == 'HK/CY')  && 
                            ($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length ==undefined ||  $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[0].pot == '')) {
                        $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList = [];
                        
                        colHeaderList = $("#handson0" + $scope.$parent.$parent.$index).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol + '-' + $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod + ")";
                            $("#handson0" + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                        
                        
                    }
                    var  pol=$scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol;
                    var  fpod=$scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod;
                    if (($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/FO' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/HK') && pol != '') {
                       
                        if (pol != '' && pol != null && pol != 'null') {

                            $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol));
                            
                            if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol)) {
                                $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol = '';
                                return false;
                            }
                            $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Loading"));
                            $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Discharge"));
                            

                        }

                    } else if (($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/CY' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'HK/CY')  && fpod != '') {
                        $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), fpod));
                     
                        if (fpod != '' && fpod != null && fpod != 'null') {
                        if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod = '';
                            return false;
                        }
                        
                        $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Loading"));
                        $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Discharge"));
                        }

                    }
                    
                    $scope.sumofhandson($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, $scope.$parent.$parent.$index);
         */
        }
    });

    $scope.checkdataexist = function(port, value) {
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        });

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }
    $scope.addHandsonchange = function(index,data, port, Type,previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        });

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
         //   "nilvalues":'',

        }
        
        var singaport=false;
            
        var sinportspol = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].pol
        },true);
        
        var sinportsfpod = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].fpod
        },true);
        
        if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
            singaport=true;
        }
        
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                
                var sinportspot = $filter('filter')($scope.sinports, {
                    id : row.pot
                },true);
                
                if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                    singaport=true;                       
                }

            });
        }
            
            if(singaport){
                
                var filtereslab = $filter('filter')($scope.tsthccost, {
                    ACCOUNT_HEAD : value
                });
                if(filtereslab!=undefined && filtereslab.length>0){
                    newdate = {
                            "Type" : value + typeval,
                            "M20" : filtereslab[0].m20,
                            "M40" :filtereslab[0].m40,
                            "M45" : filtereslab[0].m45,
                            "D20" : filtereslab[0].d20,
                            "D40" : filtereslab[0].d40,
                            "D45" : filtereslab[0].d45,
                          
                        }
                }
              
            }
        
      
     
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            });
            if(filtereslab!=undefined && filtereslab.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :filtereslab[0].M20,
                        "M40" :filtereslab[0].M40,
                        "M45" :filtereslab[0].M45,
                        "D20" :filtereslab[0].D20,
                        "D40" :filtereslab[0].D40,
                        "D45" :filtereslab[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }
           

        }
        if (Type == 'Loading'  && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge' && $scope.transQuot.tsJalAc==false) {
            list.push(newdate);
        }

        return list;
    }

    $scope.addHandsoncyfoficy = function(index,data, port, Type,previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        });

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
           // "nilvalues":''
        }
         
        
        var singaport=false;
        
        var sinportspol = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].pol
        },true);
        
        var sinportsfpod = $filter('filter')($scope.sinports, {
            id : $scope.transQuot.chargesDetails[index].fpod
        },true);
        
        if((sinportsfpod!=undefined && sinportsfpod!='' && sinportsfpod!=null && sinportsfpod.length>0) 
                || (sinportspol!=undefined && sinportspol!='' && sinportspol!=null && sinportspol.length>0)){
            singaport=true;
        }
        
        if(!singaport){
            angular.forEach($scope.transQuot.chargesDetails[index].potList, function(row, index) {
                
                var sinportspot = $filter('filter')($scope.sinports, {
                    id : row.pot
                },true);
                
                if(sinportspot!=undefined && sinportspot!='' && sinportspot!=null && sinportspot.length>0){
                    singaport=true;                       
                }

            });
        }
        
        if(singaport){
            
            var filtereslab = $filter('filter')($scope.tsthccost, {
                ACCOUNT_HEAD : value
            });
            if(filtereslab!=undefined && filtereslab.length>0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" : filtereslab[0].m20,
                        "M40" :filtereslab[0].m40,
                        "M45" : filtereslab[0].m45,
                        "D20" : filtereslab[0].d20,
                        "D40" : filtereslab[0].d40,
                        "D45" : filtereslab[0].d45,
                      
                    }
            }
          
        }
        
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            });
            if(filtereslab!=undefined && filtereslab.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :filtereslab[0].M20,
                        "M40" :filtereslab[0].M40,
                        "M45" :filtereslab[0].M45,
                        "D20" :filtereslab[0].D20,
                        "D40" :filtereslab[0].D40,
                        "D45" :filtereslab[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }
           

        }
        list.push(newdate);

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        return list;
    }
    $scope.potportCheck = function(port, object) {
        if (port != '' && port != null && port != "null") {
            var filtereslab = $filter('filter')($scope.portpotList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }
        }
        return true;
    }

    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            });
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.sumofhandson = function(potList, index) {
        var griddata = [];
        var resultdata = [];
        var first = [];
        var valueWhole = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata=[];
     /*   for ( var key in resultdata) {

            if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }

        }*/
        
        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined ) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });
        
        angular.forEach(potList, function(potList, indx) {
            var secdata = [];
            var temp = [];
            indx = indx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                   // resultdata[key].nilvalues =  (temp[resultdata[key].Type].nilvalues!='NIL' ? '' : temp[resultdata[key].Type].nilvalues) + (resultdata[key].nilvalues!='NIL' ? 0 : resultdata[key].nilvalues);
                    
                   // resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    var vlWhl = valueWhole[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);
                    valueWhole[secdata[key].Type] = secdata[key];

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    //var nilvalues =  (frtlist.nilvalues!='NIL' ? '' : frtlist.nilvalues) + (seclist.nilvalues!='NIL' ? 0 : seclist.nilvalues);
                    
                  //  var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                    
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45,
                       // nilvalues:nilvalues
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    });
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

          angular.forEach(resultdata, function(frtlist, sidx) {
              var type = [];
              type[0] = frtlist.Type;
              if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                  type = frtlist.Type.split("-");
              }
             
              var filtereslab = $filter('filter')(fullData, {
                  Type : type[0]
              });
            var  data = {
                      Type : type[0],
                      M20 : M20,
                      M40 : M40,
                      M45 : M45,
                      D20 : D20,
                      D40 : D40,
                      D45 : D45,
                  //    nilvalues:''
                  }
              if (filtereslab == undefined || filtereslab.length == 0) {
                  fullData.push(frtlist);
              }
                  
          });
            
       
              
        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
          //  nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                  //  Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                   // IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                   // OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
                  //  THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,
         //   "nilvalues":THCnilvalues

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
         //   "nilvalues":OFnilvalues
        })
         angular.forEach(fullData, function(data, sidx) {
           data.nilvalues='';
       })
        $("#handsonresult" + index).handsontable("loadData", fullData);
        
        $("#handsonresult" + index).handsontable("updateSettings",{
            cells: function (row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;
            
            
                return cellProperties;
              }
            });


    }

});



'use strict';
app.controller('TransCRRViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter,utilsService,$stateParams) {
        var quotation=$stateParams.quotation;
        $scope.isCustomer = false;
        $scope.lTransQuotobj=[];
        $http.post('app/transCustrateReq/view',
                quotation).success(function(data) {
                     console.log(data);
                        $scope.lTransQuotobj=data.lTransQuotBean;
                  }).error(function(data) { 
                      logger.logError("Error Please Try Again");
                  });
        

        $http.post('app/dashboard/getUserObj').success(function(comdatas){
            $scope.companyCode=comdatas.companyCode;
        }).error(function(datas){
            logger.logError("Error");
        });
           
        $scope.cancel = function() {
         $location.path("/tscustRateRequest/list" );      

        };
        
      
        $scope.saveAs = function(quotationNo) { 
            $location.path("/tscustRateRequest/copy/" + quotation);     
            }
        $scope.downloadNewFile = function(id) {
            $("#tbnewExport"+id).bind('click', function() {
                //  alert('clicked');

            });
            $("#tbnewExport"+id).simulateClick('click');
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

    });




app.controller('transCRRResposeViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    $scope.isCustomer = true;
    var quotation = $stateParams.quotation;

    $scope.lTransQuotobj = [];
    $http.post('app/transCustrateReq/view', quotation).success(function(data) {
        console.log(data);
        $scope.lTransQuotobj=data.lTransQuotBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value==''|| value==0|| value=='0' ){
            invalid=true;
        }
        return invalid;
        
    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.quotation={
            files:[]
    }
    $scope.files=[];
    $scope.quotation.files=[];
    $scope.adduploadfiles=function(){
        var obj =[]
        
        if($scope.checkundefined($scope.excelfile)){
            logger.logError("Please select the file");
        }else{
            obj = $filter('filter')($scope.quotation.files, {
                filename :  $scope.excelfile.name
            },true);
        }
        
        if(obj!=undefined && obj.length>0){
            logger.logError($scope.excelfile.name +" same file already added");
        }else{            
            $scope.files.push($scope.excelfile) ;           
            $scope.quotation.files.push({filename:$scope.excelfile.name,filepath:'',quotation:''});
          
        
           
        }
       
    }
    $scope.deleteuploadfiles=function(filename){
        $scope.tempfiles=[];
        $scope.tempfilename=[];
        angular.forEach($scope.files, function(row, index) {
            if(filename != row.name){
                $scope.tempfiles.push(row);
            }
            
        });
        
        angular.forEach($scope.quotation.files, function(row, index) {
            if(filename != row.filename){
                $scope.tempfilename.push(row);
            }
            
        });
        $scope.files=$scope.tempfiles;
        $scope.quotation.files=$scope.tempfilename;
        
    }
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.custPortPairResponse =function(objTransrowItem,status){


        var quotation = $scope.lTransQuotobj[0];
        
        
        quotation.reqStatus = status;
        quotation.qpp_id = objTransrowItem.qpp_id;
        if (status == 'A') {
            if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotation);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                    }
                });
                });
                
                    }
        }
        if($scope.companyCode=='C0001'){
            $http.post('app/transCustrateReq/updateRemarks', $scope.lTransQuotobj).success(function(data) {
                $http.post('app/transCustrateReq/updateCustomereachportpairResponse', quotation).success(function(data) {
                    if(data.success==true){
                    if (status == 'A') {
                        logger.logSuccess("Acceptance mail has been sent Successfully");
                    } else {
                        logger.logSuccess("Rejection mail has been sent Successfully");
                    }

                    $location.path("/tscustRateRequest/list");
                }else{
                    logger.logError(data.message);
                }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            $http.post('app/transCustrateReq/updateCustomereachportpairResponse', quotation).success(function(data) {
                if(data.success==true){
                if (status == 'A') {
                    logger.logSuccess("Acceptance mail has been sent Successfully");
                } else {
                    logger.logSuccess("Rejection mail has been sent Successfully");
                }

                $location.path("/tscustRateRequest/list");
            }else{
                logger.logError(data.message);
            }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
       
       

    
        
    }
    
    $scope.custResponse = function(status) {

        var quotation = $scope.lTransQuotobj[0];
        quotation.reqStatus = status;
        if (status == 'A') {
            if($scope.files.length>0){
                
                
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("quotation", $stateParams.quotation);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/saveuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                    }
                });
                });
                
                    }
        }
        if($scope.companyCode=='C0001'){
            $http.post('app/transCustrateReq/updateRemarks', $scope.lTransQuotobj).success(function(data) {
        $http.post('app/transCustrateReq/updateCustomerResponse', quotation).success(function(data) {
            if(data.success==true){
            if (status == 'A') {
                logger.logSuccess("Acceptance mail has been sent Successfully");
            } else {
                logger.logSuccess("Rejection mail has been sent Successfully");
            }

            $location.path("/tscustRateRequest/list");
            }else{
                logger.logError(data.message);
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{

            $http.post('app/transCustrateReq/updateCustomerResponse', quotation).success(function(data) {
                if(data.success==true){
                if (status == 'A') {
                    logger.logSuccess("Acceptance mail has been sent Successfully");
                } else {
                    logger.logSuccess("Rejection mail has been sent Successfully");
                }

                $location.path("/tscustRateRequest/list");
                }else{
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
                
        }
       
    };
    $scope.saveAs = function(quotationNo) { 
        $location.path("/tscustRateRequest/copy/" + quotation);     
        }
    $scope.cancel = function() {
        $location.path("/tscustRateRequest/list");

    };

});

app.controller('transcustomerRateReqBulkModifyCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {

    $scope.port = [];
    $scope.mloMasterList = [];
    $scope.payerList = [];
    $scope.sectorList = [];

    $scope.quotation = {
        mloshtname : '',
        sector : '',
        pol : '',
        pod : '',
        payerCode : '',
        validTo : '',
        poliso:'',
        podiso:''
    }
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#poliso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#podiso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.cancel = function() {
        $location.path("/tscustRateRequest/list");

    };
    $scope.dropdown = function() {
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
            $timeout(function() {
                $('#poliso').multiselect('deselectAll', false);
                $('#poliso').multiselect('updateButtonText');
                $("#poliso").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#podiso').multiselect('deselectAll', false);
                $('#podiso').multiselect('updateButtonText');
                $("#podiso").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloMasterList = datas.lQuotationBean;
       
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        
        $http.get('app/commonUtility/companyName').success(function(datas) {
            $scope.companydetails = datas;

        }).error(function(datas) {
        });
    }

    $scope.dropdown();
    
    $scope.hdrremarks='';
    $scope.changedtheremarks=function(hdrremarks){
        if(hdrremarks!=undefined && hdrremarks!=null && hdrremarks!=''){
            angular.forEach($scope.rowCollection, function(row, index) {             
                row.remarks=hdrremarks; 
                });            
        }      
    }
 
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate: "01/01/2015"
    });
    $scope.selectAll=function(selectall){
        
        angular.forEach($scope.rowCollection, function(row, index) {
         if(row.jv){
                row.select=selectall;
           }
            
            
        });
}
$scope.selectone=function(obj){
    var obj1 = $filter('filter')($scope.rowCollection, {
         select :  true
     },true);
 
     
    if(obj!=undefined && obj1.length==$scope.rowCollection.length ){
        $scope.selectall=true;
    }else{
        $scope.selectall=false;
    }
}
var today = new Date();
var dd = today.getDate();
var mm = today.getMonth() + 1;

var yyyy = today.getFullYear();
if (dd < 10) {
    dd = '0' + dd
}
if (mm < 10) {
    mm = '0' + mm
}
var today = dd + '/' + mm + '/' + yyyy;
$('#validtilldate').datetimepicker({
    format : 'DD/MM/YYYY',
    pickTime : false    
}) ;
$('#validtill').val(today);
$scope.validtill=today;
$("#validtilldate").on("dp.change", function(e) {       
    
    var to =e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
    if(e.date._i.d+1<10 && e.date._i.M+1<10){
        to ="0"+e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
    }else if(e.date._i.M+1<10){
        to =e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
    }else if(e.date._i.d+1<10){
        to ="0"+e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
    }
    $scope.validtill=to;
      angular.forEach($scope.rowCollection, function(bean, idx) {      
          $('#subValidTo' + idx).val(to)
        bean.endDate = $scope.validtill;        
       
    });
   

});


    $scope.type='';
$scope.rowCollection=[];
    $scope.createnewQuote = function(value) {
        $scope.quotation.pol = '';
        $scope.quotation.pod = '';
        $scope.quotation.poliso = '';
        $scope.quotation.podiso = '';
        if ($scope.pol != undefined && $scope.pol != '' && $scope.pol.length > 0) {
            $scope.quotation.pol = $scope.pol.join("','");
        }

        if ($scope.pod != undefined && $scope.pod != '' && $scope.pod.length > 0) {
            $scope.quotation.pod = $scope.pod.join("','");
        }

        if ($scope.poliso != undefined && $scope.poliso != '' && $scope.poliso.length > 0) {
            $scope.quotation.poliso = $scope.poliso.join("','");
        }

        if ($scope.podiso != undefined && $scope.podiso != '' && $scope.podiso.length > 0) {
            $scope.quotation.podiso = $scope.podiso.join("','");
        }

        $scope.quotation.validTo = $('#validTo').val();
        $scope.type=value;
        $scope.quotation.typeupdate=value;
        $http.post('app/transCustrateReq/selectQuoation',$scope.quotation).success(function(datas) {
            $scope.rowCollection = datas.lTransQuotBean;
            $timeout(function() {
               angular.forEach($scope.rowCollection, function(bean, idx) {
                   if(bean.invoiceDt!=undefined && bean.invoiceDt!='' && bean.invoiceDt!=null){
                       $('#subValidToDate'+idx).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: bean.invoiceDt
                       });
                       $('#subValidfromDate'+idx).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate:  bean.invoiceDt
                       });
                   
                   }else{
                       $('#subValidToDate'+idx).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       });
                       $('#subValidfromDate'+idx).datetimepicker({
                           format : 'DD/MM/YYYY',
                           pickTime : false,
                           minDate: "01/01/2015"
                       });
                   }
               
            });

            }, 1000);
           
            }).error(function(data) {

        });
    }
    $scope.saveNewQuot=function(){
        
        angular.forEach($scope.rowCollection, function(bean, idx) {
            
            bean.startDate = $('#subValidfrom' + idx).val();
            bean.endDate = $('#subValidTo' + idx).val();
            
           
        });
        var obj = $filter('filter')($scope.rowCollection, {
            select : true,
            jv : true
        },true);
       
        if(obj.length>0 && $scope.type =='createnewQuote'){
            $scope.obj = {
                    "lQuotationBean" : obj
                };
            $http.post('app/customerRateRequest/createnewQuote',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                    $scope.rowCollection=[];
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
            
        }else if (obj.length>0 && $scope.type =='extendquote'){

            $scope.obj = {
                "lQuotationBean" : obj
            };
            var invoicecheck = false;
            var validtildate=false;
            var quotation="";
            var invoiceDt = "";
            var polinvoice = "";
            var quotationNo = "";
            angular.forEach($scope.rowCollection, function(row, idx) {
                if (row.select == true) {                     
                    var fromDate = row.validFrom;
                    var toDate = row.endDate;
                    var from = fromDate.split("/");
                    var to = toDate.split("/");
                    toDate = new Date(to[2], to[1] - 1, to[0]);
                    fromDate = new Date(from[2], from[1] - 1, from[0]);
                    if (toDate < fromDate) {
                        validtildate = true; 
                        quotation=row.quotationNo;
                    }
                }
            });

            if (validtildate) {
                logger.logError(" Valid Till Date is less than the Valid From date");
            } else {
                if ($scope.quotation.comments == null) {
                    $scope.quotation.comments = '';
                }
                $scope.obj.comments=$scope.quotation.comments;
            $http.post('app/customerRateRequest/updateExtendCRR',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                    $scope.rowCollection=[];
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
        }
            
        
        }
        /*else if (obj.length>0 && $scope.type =='updateQuote'){

            $scope.obj={"lQuotationBean":obj}; 
            $http.post('app/Quotation/updatepayerQuote',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
            
        
        }*/
        else{
            logger.logError("Please select atleast one quotation");
        }
        
    }
  


})

