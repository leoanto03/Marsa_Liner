app.controller('TransQuotbulkmodifyCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {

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
        $location.path("/transhQuotList/list");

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
         
                row.select=selectall;
           
            
            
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
        $http.post('app/TransQuotSel/selectQuoation',$scope.quotation).success(function(datas) {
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
            select : true
        },true);
       
        if(obj.length>0 && $scope.type =='createnewQuote'){
            $scope.obj={"lQuotationBean":obj}; 
            $http.post('app/Quotation/createnewQuote',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                    $scope.rowCollection=[];
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
            
        }else if (obj.length>0 && $scope.type =='extendquote'){

            $scope.obj={"lQuotationBean":obj}; 
            $http.post('app/Quotation/extendQuote',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                    $scope.rowCollection=[];
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
            
        
        }else if (obj.length>0 && $scope.type =='updateQuote'){

            $scope.obj={"lQuotationBean":obj}; 
            $http.post('app/Quotation/updatepayerQuote',$scope.obj).success(function(datas) {               
                if(datas.success ==true){
                    logger.logSuccess(datas.message);
                }else{
                    logger.logError(datas.message);
                }               
                }).error(function(data) {

            });
            
        
        }else{
            logger.logError("Please select atleast one quotation");
        }
        
    }
  


})

app.controller('TransQuotCopyCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {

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
        } else if(obj=='ContainerType'){
            $scope.transQuot.containerType='';
            $('#containerType_id .selectivityId').click();
        } else if(obj=='ContainerTypeBilling'){
            $scope.transQuot.containerTypeBilling='';
            $('#containerType_id_Billing .selectivityId').click();
        }else if(obj=='CURRENCY'){
            $scope.transQuot.currencyCode='';
            $('#currency_id .selectivityId').click();
        }
        
       
    }
    $scope.userId ='';
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.subslotPayer = [];
    $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
        $scope.subslotPayer = datas;
        }).error(function(datas) {
    });
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
 $scope.checkValidation=function(){
        
        var alertmsg="<ui><h4>Please fill the required fields</h4>";
        var msg="";
        if($scope.checkundefined($scope.transQuot.mlo)){
            msg=msg+"<li>CUSTOMER :Field is required.</li>";
        }
//        if($scope.checkundefined($scope.transQuot.payerName)){
//            msg=msg+"<li>PAYER :Field is required.</li>";
//        }
        if($scope.checkundefined($scope.transQuot.currencyCode)){
            msg=msg+"<li>CURRENCY :Field is required.</li>";
        }else{
            
            var payercheck = $filter('filter')($scope.subslotPayer, {
                payer : $scope.transQuot.payerName,companycode:$scope.companydetails.text
            }, true);
            
            if(!$scope.checkundefined(payercheck) && payercheck.length>0 && $scope.checkundefined($scope.transQuot.subslot)){
                msg = msg + "<li>SUBSLOT : Please select subslot.</li>";
            }else if(!$scope.checkundefined(payercheck) && payercheck.length>0 && !$scope.checkundefined($scope.transQuot.subslot)
                      && $scope.transQuot.subslot!='BA1000'){
                var subslotcheck =   $filter('filter')(payercheck, {
                    subslot : $scope.transQuot.subslot,companycode:$scope.companydetails.text
                }, true);                   
                if($scope.checkundefined(subslotcheck)|| subslotcheck.length==0){
                msg = msg + "<li>SUBSLOT : Please select subslot as "+ payercheck[0].subslotname+" for payer "+payercheck[0].payername+"   </li>";
                }
            }
             
            
        } if($scope.checkundefined($scope.transQuot.quotationType)){
            msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
        }
        
        if(!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.vessel)){
            msg=msg+"<li>VESSEL :Field is required.</li>";
        }if(!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.voyage)){
            msg=msg+"<li>VOYAGE :Field is required.</li>";
        }if($scope.companydetails.text =='C0001' && !$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.transQuot.teus) || $scope.transQuot.teus==0)){
            msg=msg+"<li>TEUS :Field is required.</li>";
        }if($scope.companydetails.text =='C0001' && !$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.transQuot.projVolume) || $scope.transQuot.projVolume==0)){
            msg=msg+"<li>Projected Volume :Field is required.</li>";
        }
       
      
        angular.forEach($scope.transQuot.chargesDetails, function(chargesDetail, index) {            
            chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
            chargesDetail.subValidTos=$("#subValidTo" + index).val();
            if($scope.checkundefined(chargesDetail.termsofshipment)){
                msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
            }
            
            
            if($scope.checkundefined(chargesDetail.pol)){
                msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
            }
            if($scope.checkundefined(chargesDetail.fpod)){
                msg=msg+"<li>Row :"+(index+1)+"# FPOD :Field is required.</li>";
            }
            
            if($scope.checkundefined(chargesDetail.subValidfroms)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
            }else if($scope.transQuotForm["subValidfrom"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if($scope.companydetails.text !='C0001' && $scope.checkundefined(chargesDetail.subValidTos)){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
            }  else if($scope.transQuotForm["subValidTo"+index].$invalid){
                msg=msg+"<li>Row :"+(index+1)+"# VALID TILL Must be a valid date format (dd/mm/yyyy).</li>";
            }
          /*  if($scope.checkundefined( $('#service0'+index).selectivity('val'))){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }*/
           
                  
            angular.forEach(chargesDetail.potList, function(potList, findex) {
                if($scope.checkundefined(potList.pot)){
                    msg=msg+"<li>Row :"+(index+1)+"# POT "+ (findex+1)+" :Field is required.</li>";
                }
             /*   if($scope.checkundefined( $('#service'+(findex+1)+index).selectivity('val'))){
                    msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
                }*/
            });
            
        });
        alertmsg=alertmsg+msg+"</ui>";
        if($scope.checkundefined(msg)){
            return '';
        }else 
         {
            return  alertmsg;
        }
        
      
        
    }
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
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
            invalid=true;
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
    
    $scope.transQuot = {
        dataOfIssues : '',
        mlo : '',
        currencyCode:'',
        remarks : '',
        payerName : '',
        vessel : '',
        voyage : '',
        quotationType : '', 
        chargesDetails : [],
        allinrate:false,
        isprivate:false,
        pcsInvoice : false,
        phcPayer:'',
        thcuqrpayer:'',
        thcjeapayer:'',
        files:[],
        prmoc:false,
        tsJalAc:false,
        containerType:'',
        containerTypeBilling:'',
        subslot :'',
        teus:0,
        projVolume:0
    }

    $scope.edittransData = function() {

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        //  $scope.getMloList();
        $scope.voyagefunc($scope.voyageList);
        $scope.vesselfunc($scope.vesselList);
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.slotList = datas.lQuotationBean;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.phcpayerList = datas;
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
            $scope.vesselfunc($scope.vesselList);

            $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getPort').success(function(datas) {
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
                                
                                $http.post('app/TransQuotSel/saveAsQuotDetails', $scope.id).success(function(datas) {

                                    $scope.transQuots = datas.lTransQuotBean[0];

                                    $scope.transQuot.mloName = $scope.transQuots.mloName;
                                    $scope.transQuot.mlo = $scope.transQuots.mlo;
                                    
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

                                 //   $scope.transQuot.dataOfIssues = $scope.today(); //$scope.transQuots.dataOfIssue;
                                    $scope.transQuot.payerName = $scope.transQuots.payerName;
                                    $scope.transQuot.currencyCode = $scope.transQuots.currencyCode;
                                    $scope.transQuot.phcPayer = $scope.transQuots.phcPayer; 
                                    $scope.transQuot.thcuqrpayer = $scope.transQuots.thcuqrpayer; 
                                    $scope.transQuot.thcjeapayer = $scope.transQuots.thcjeapayer;
                                    $scope.transQuot.remarks = $scope.transQuots.remarks;
                                    $scope.transQuot.vessel = $scope.transQuots.vessel;
                                    $scope.transQuot.voyage = $scope.transQuots.voyage;
                                    $scope.transQuot.phcPayer = $scope.transQuots.phcPayer;  
                                    $scope.transQuot.allinrate = $scope.transQuots.allinrate;
                                    $scope.transQuot.isprivate = $scope.transQuots.isprivate;
                                    $scope.transQuot.pcsInvoice = $scope.transQuots.pcsInvoice;
                                    $scope.transQuot.prmoc= $scope.transQuots.prmoc;
                                    $scope.transQuot.tsJalAc=$scope.transQuots.tsJalAc;
                                    $scope.transQuot.containerType= $scope.transQuots.containerType; 
                                    $scope.transQuot.containerTypeBilling= $scope.transQuots.containerTypeBilling; 
                                    $scope.transQuot.subslot = $scope.transQuots.subslot;
                                    $scope.transQuot.teus = $scope.transQuots.teus;
                                    $scope.transQuot.projVolume=$scope.transQuots.projVolume;
                                    
                                    $('#vessel_id').selectivity('value', [])
                                    $('#voyage_id').selectivity('value', [])
                                    
                                    if ($scope.transQuot.vessel != '' && $scope.transQuot.vessel != 'undefined') {
                                    $('#vessel_id').selectivity('value', $scope.transQuot.vessel.split(','))
                                    $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                   
                                        $http.post('app/TransQuot/getVesselVoyage', $scope.transQuots.vessel.split(",").join("','")).success(function(datas) {
                                            $scope.voyageList = datas;
                                            $scope.voyagefunc($scope.voyageList);
                                            $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                        }).error(function(data) {

                                        });

                                    }

                                    $scope.transQuot.quotationType = $scope.transQuots.quotationType;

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
                                            pricingremarks:chargesDetail.pricingremarks,
                                            serviceList:chargesDetail.serviceList,
                                            tremarks:chargesDetail.tremarks 
                                        }
                                        $scope.transQuot.chargesDetails.push(table);
                                    });

                                    // $scope.transQuot.paymentTerms =
                                    // obj.item.paymentTerms;
                                    $scope.objpay={
                                            id:$scope.transQuots.mlo,
                                            quotationNo:$scope.id
                                    }
                                    $http.post('app/Quotation/getPayerForQuotation', $scope.objpay).success(function(datas) {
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
                                            }).on('selectivity-selected', function(obj) {
                                                if (obj != '' && obj != undefined) {
                                                    var obj = $filter('filter')($scope.sectorList, {
                                                        id :  obj.id
                                                    },true);
                                                    
                                                    if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', false);     
                                                        $('#servicecompany0' + index).prop('checked', true);
                                                    }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', true);  
                                                        $('#servicecompany0' + index).prop('checked', false);
                                                    }
                                                }
                                            });
                                            if (serviceList.length >= 1) {

                                                $('#service0' + index).selectivity('val', serviceList[0].service);
                                                 
                                                    if (serviceList[0] != '' && serviceList[0] != undefined) {
                                                        var obj = $filter('filter')($scope.sectorList, {
                                                            id :  serviceList[0].service
                                                        },true);
                                                        
                                                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                            $('#servicecompany0' + index).attr('disabled', false);      
                                                            $('#servicecompany0' + index).prop('checked', serviceList[0].approve);
                                                         }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                            $('#servicecompany0' + index).attr('disabled', true);
                                                            $('#servicecompany0' + index).prop('checked', serviceList[0].approve);
                                                            
                                                         }
                                                    }
                                              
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
                                                }).on('selectivity-selected', function(obj) {
                                                    if (obj != '' && obj != undefined) {
                                                        var obj = $filter('filter')($scope.sectorList, {
                                                            id :  obj.id
                                                        },true);
                                                        
                                                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', false);   
                                                            $('#servicecompany' + idx + "" + index).prop('checked', false);
                                                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', true);          
                                                            $('#servicecompany' + idx + "" + index).prop('checked', true);
                                                        }
                                                    }
                                                });

                                                if (serviceList.length >= idx) {

                                                    $('#service' + idx + index).selectivity('val', serviceList[idx].service); 
                                                        if (serviceList[idx] != '' && serviceList[idx] != undefined) {
                                                            var obj = $filter('filter')($scope.sectorList, {
                                                                id :  serviceList[idx].service
                                                            },true);
                                                            
                                                            if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                                $('#servicecompany' + idx + "" + index).attr('disabled', false);
                                                                $('#servicecompany' + idx + "" + index).prop('checked', serviceList[idx].approve);
                                                             }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                                $('#servicecompany' + idx + "" + index).attr('disabled', true); 
                                                                $('#servicecompany' + idx + "" + index).prop('checked', serviceList[idx].approve);
                                                             }
                                                        }
                                                     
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
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        },true);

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

            if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' || 
                    $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });
                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                }

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY' ||
                    $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/CY' 
                        || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/CY') && fpod != '') {

                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {
                    var idex = idx;
                    if (potList.pot != '') {

                        if (!$scope.portCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                    $scope.transQuot.chargesDetails[indx].fpod = '';
                    return false;
                }
                $("#handson" + length + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Loading"));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Discharge"));

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/FO' ||  $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/TK')) {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {

                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }
                    }

                });
            }
            $scope.sumofhandson($scope.transQuot.chargesDetails[indx].potList, indx);

        } else if($scope.companydetails.text!='C0001'){

            angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                if (potList.pot != '') {

                    if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                        $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                        return false;
                    }
                    if (idx == 0) {
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    } else {

                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    }

                    if (idx == length - 1) {

                        var incre = idx + 1;
                        $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                    }
                }

            });
        
        }
        else {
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
            if (($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' || 
                    $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {

                if (pol != '' && pol != null && pol != 'null') {

                    $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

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

                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), fpod, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), fpod, "Discharge"));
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
    $scope.addHandsonchange = function(data, port, Type) {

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

        if (Type == 'Loading' && $scope.transQuot.tsJalAc==false) {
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

    $scope.addHandsoncyfoficy = function(data, port, Type) {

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
            },true);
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
            },true);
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
        if (lenth == 4) {
            logger.logError("Please not allow to add more than 4 POT");
            return false;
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
                }).on('selectivity-selected', function(obj) {
                    if (obj != '' && obj != undefined) {
                        var obj = $filter('filter')($scope.sectorList, {
                            id :  obj.id
                        },true);
                        
                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', false);   
                            $('#servicecompany' + service + indx).prop('checked', true);
                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', true);   
                            $('#servicecompany' + service + indx).prop('checked', false);
                        }
                    }
                });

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
                }).on('selectivity-selected', function(obj) {
                    if (obj != '' && obj != undefined) {
                        var obj = $filter('filter')($scope.sectorList, {
                            id :  obj.id
                        },true);
                        
                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', false);          
                            $('#servicecompany' + service + indx).prop('checked', true);
                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', true);        
                            $('#servicecompany' + service + indx).prop('checked', false);
                        }
                    }
                });

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else {
            logger.logError("Please select last  POT");
        }

    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.transQuot.files=[];
	$scope.adduploadfiles = function() {
		var obj = [];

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
							$scope.transQuot.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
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
    $scope.submit = function(transQuotForm) {
var alertmsg=$scope.checkValidation();

        if($scope.checkundefined(alertmsg)){
            $scope.popupValidation(transQuotForm);
            }else{
            $('#quotationsave').attr('disabled', false);
            logger.logError(alertmsg);
        }
       
    };
    
    $scope.popupValidation = function(transQuotForm) {
        var keepGoing = true;
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            if (row.potList.length > 0) {
            	var resResult = row.potList[0].pot.search("JEA");
            	if(keepGoing){
                	if(resResult==0){
                    	row.mlo = $scope.transQuot.mlo; 
                    	row.payerName = $scope.transQuot.payerName;
                    	$http.post('app/TransQuotSel/popupQuotationCheck', row).success(function(data){
                      	$scope.result = data;
                      	if(data.success==true){
                        	$scope.popupView(data.quotationNo);  
                      	}else{
                          	$scope.save(transQuotForm); 
                      	}
                     });
                     keepGoing = false;
                	}else{
                    	$scope.save(transQuotForm);
                	}
            	}
			} else {
                	$scope.save(transQuotForm); 
			}
       });
    }
    
    
    $scope.popupView = function(quoNumber) {
        ngDialog.close();
        ngDialog.open({
            template : 'quotationConfirmation',
            scope : $scope,
            controller : $controller('popupCtrl', {
                $scope : $scope,
                quoNumber : quoNumber
            })
        });
    }

    $scope.closeDialog = function() {
        ngDialog.close();
     };

    $scope.updatesubmit = function(transQuotForm) {

        if (new validationService().checkFormValidity($scope.transQuotForm)) {
            $scope.update(transQuotForm);
        } else {
            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function(transQuotForm) {
	 ngDialog.close();
        $('#quotationsave').attr('disabled', true);
        $scope.addindex=-1;
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var msg = "";
        var isvalid = true,uqrvalid=false;
        var nilValueJs=[];
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];

            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            
            var nildata = $filter('filter')(gtJSON, {
                nilvalues : "NIL"
            },true); 
            
            if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
            nilValueJs = nilValueJs.concat(nildata);
            }
          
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
                    if (json.M20 == 0.0 && json.M40 == 0.0  && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 &&  json.D45 == 0.0 &&  json.nilvalues!="NIL") {


                        isvalid = false;
                        msg = "please add OF charges";
                    }

                }
            });
            

            handsonDatavalida.push(gtJSON);

            service.push({service:$('#service0' + index).selectivity('val'),approve:$('#servicecompany0' + index).is(':checked') ? true : false,userid:''});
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
                
                var nildata = $filter('filter')(gtJSON, {
                    nilvalues : "NIL"
                },true); 
                
                if($scope.checkundefined(nildata) && nildata.length==0){  
                nilValueJs = nilValueJs.concat(nildata);
                }

                service.push({service:$('#service' + iportindex + index).selectivity('val'),approve:$('#servicecompany' + iportindex + index).is(':checked') ? true : false,userid:''});
                handsonDatavalida.push(gtJSON);
                if((row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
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
            
            var OFm20=0;OFm40=0;OFm45=0;
            var mandtorymsg="";
            if (['QAHMD'].indexOf(row.pol) >= 0 || 
                    ['QAHMD'].indexOf(row.pot1) >= 0 || 
                    ['QAHMD'].indexOf(row.pot2) >= 0 || 
                    ['QAHMD'].indexOf(row.pot3) >= 0 || 
                    ['QAHMD'].indexOf(row.pot4) >= 0 || 
                    ['QAHMD'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT QAHMD"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){  
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT QAHMD charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT QAHMD"
                  },true); 
                  
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT QAHMD'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT QAHMD Surcharge";
                      }

                  });

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['QAMES'].indexOf(row.pol) >= 0 || 
                    ['QAMES'].indexOf(row.pot1) >= 0 || 
                    ['QAMES'].indexOf(row.pot2) >= 0 || 
                    ['QAMES'].indexOf(row.pot3) >= 0 || 
                    ['QAMES'].indexOf(row.pot4) >= 0 || 
                    ['QAMES'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT MESAIEED"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){  
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT MESAIEED charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT MESAIEED"
                  },true); 
                  
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT MESAIEED Surcharge";
                      }

                  });

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['SDPZU'].indexOf(row.pol) >= 0 || 
                    ['SDPZU'].indexOf(row.pot1) >= 0 || 
                    ['SDPZU'].indexOf(row.pot2) >= 0 || 
                    ['SDPZU'].indexOf(row.pot3) >= 0 || 
                    ['SDPZU'].indexOf(row.pot4) >= 0 || 
                    ['SDPZU'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT PORT SUDAN"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){  
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT PORT SUDAN charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT PORT SUDAN"
                  },true); 
                  
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                      }

                  });

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT UMMQASR"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                      if(json.Type != null && json.Type.trim() == 'OF'){
                          OFm20= json.M20;
                          OFm40= json.M40;
                          OFm45= json.M45;
                      }
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pol) >= 0 ||
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot1) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot2) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot3) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot4) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid){
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add PHC AT UMMQASR charges"
              }else{
                  
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "PHC AT UMMQASR"
                  },true);
                  
                  angular.forEach(gtJSON, function(json, jsindex) {               
                   
                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  PHC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){  
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "MT CONTAINER MONITORING FEE"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){                          
                         mandtorymsg="Please add MT CONTAINER MONITORING FEE charges";
                     }
                     else{
                         var nillcheck = $filter('filter')(nilValueJs, {
                             Type : "MT CONTAINER MONITORING FEE"
                         },true);
                         
                    angular.forEach(gtJSON, function(json, jsindex) { 
                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mandtorymsg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                        }

                    }); 
                    
                    if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                        if(nillcheck[0].nilvalues == 'NIL'){                             
                            mandtorymsg = "";
                        }
                    }
                    
                     }
                }
            }
            if(!$scope.checkundefined(mandtorymsg)){
                isvalid=false;
                msg=mandtorymsg;
            }
            
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')  &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type && (handsonDatav.Type=='OF' || handsonDatav.Type=='TUTICORIN PORT ADDITIONAL')) {
                                    if(handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL"){
                                    if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0) || (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) || (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) || 
                                            (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) || 
                                            (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) 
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
        });
 angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            
            if(!$scope.checkundefined(row.pot1)){
               var handsondat= row['handson0' + index]
               angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                   var polva = $filter('filter')(handsondat, {
                       Type : surPortRel.id
                   },true);
                   if(!$scope.checkundefined(polva) && polva.length>0){
                       var toport =    $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pot1,id:surPortRel.id
                       },true);
                       var fromport =  $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pol,id:surPortRel.id
                       },true);
                       if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                           isvalid=false;
                           msg = " Please remove "+surPortRel.id +" Surcharge under  port pair "+row.pol +"-"+ row.pot1;
                       }
                      
                      
                   }
                       
               });  
              
               angular.forEach(row.potList, function(potList, potIndex) {
                   var potIndexloca=potIndex+1;
                   var handsondat= row['handson'+potIndexloca + index]
                   angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                       var polva = $filter('filter')(handsondat, {
                           Type : surPortRel.id
                       },true);
                   
                       if(!$scope.checkundefined(polva) && polva.length>0){
                           
                           var toport = [];                       
                           
                           var toportv = '';
                          
                          if($scope.checkundefined(row["pot"+(potIndexloca+1)])){
                              toportv=row.fpod;
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row.fpod,id:surPortRel.id
                              },true);
                               
                          }else{
                              toportv=row["pot"+(potIndexloca+1)];
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row["pot"+(potIndexloca+1)],id:surPortRel.id
                              },true);
                                
                          }
                         
                           
                           var fromportv =  row["pot"+potIndexloca]
                           var fromport =  $filter('filter')($scope.surchargePortRelation, {
                               text : row["pot"+potIndexloca],id:surPortRel.id
                           },true);
                           if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                               isvalid=false;
                               msg = "  Please remove "+surPortRel.id +" Surcharge in port pair "+fromportv +"-"+ toportv;
                           }
                          
                       }
                           
                   });  
               })
               
             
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
            
        });
        console.log($scope.transQuot);
   
        if (!isvalid) {
            $('#quotationsave').attr('disabled', false);
            logger.logError(msg);
        } else {
            $scope.transQuot.oldQuotation=$stateParams.quotationId;
            if ($scope.companydetails.text != 'C0001') {

                $http.post('app/TransQuotSel/checkDuplicatQuot', $scope.transQuot).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                            $('#quotationsave').attr('disabled', false);
                            if (data.success == true) {
                                $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                                    $('#quotationsave').attr('disabled', false);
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
                                            
                                                }
                                        logger.logSuccess("Data Saved Successfully");
                                        $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                    }else{
                                        logger.logError(data.message);
                                    }
                                   
                                    console.log(data)

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                        
                        }else{

                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                plain : true,
                                scope : $scope
                            }).then(function(value) {
                                $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                                    $('#quotationsave').attr('disabled', false);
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
                                            
                                                }
                                        logger.logSuccess("Data Saved Successfully");
                                        $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                    }else{
                                        logger.logError(data.message);
                                    }
                                   
                                    console.log(data)

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                        
                        });
                        
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                       
                    } else {
                        logger.logError(data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
            }else{

                $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) { $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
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
                                
                                    }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                        }else{
                            logger.logError(data.message);
                        }
                       
                        console.log(data)

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    }else{

                    ngDialog.openConfirm({
                        template :

                        ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                        '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                        plain : true,
                        scope : $scope
                    }).then(function(value) { $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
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
                                
                                    }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                        }else{
                            logger.logError(data.message);
                        }
                       
                        console.log(data)

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    });
                
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
               
            
          
           
            }
        }

    }

    $scope.update = function(transQuotForm) {
        $scope.addindex=-1;
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var isvalid = true,uqrvalid=false;
        var msg = "";
        var nilValueJs=[];
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];
            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            handsonDatavalida.push(gtJSON);
            
            var nildata = $filter('filter')(gtJSON, {
                nilvalues : "NIL"
            },true); 
            
            if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
            nilValueJs = nilValueJs.concat(nildata);
            }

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
           // service.push($('#service0' + index).selectivity('val'));
            
            //service.push({service:$('#service0' + index).selectivity('val'),approve:$('#servicecompany0' + index).val(),userid:''});
            if(row.serviceList==undefined || row.serviceList =='' || row.serviceList==null){
                row.serviceList=[{service:$('#service0' + index).selectivity('val'),approve:$('#servicecompany0' + index).is(':checked') ? true : false,userid:''}];
            }
            row.serviceList[0].service=$('#service0' + index).selectivity('val');
            row.serviceList[0].service=$('#servicecompany0' + index).is(':checked') ? true : false;
            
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
                var nildata = $filter('filter')(gtJSON, {
                    nilvalues : "NIL"
                },true); 
                
                if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
                nilValueJs = nilValueJs.concat(nildata);
                }
              //  service.push($('#service' + iportindex + index).selectivity('val'));
                
                if(row.serviceList[iportindex]==undefined || row.serviceList[iportindex] =='' || row.serviceList[iportindex]==null){
                    row.serviceList=[{service:$('#service' + iportindex + index).selectivity('val'),approve:$('#servicecompany' + iportindex + index).is(':checked') ? true : false,userid:''}];
                }
                row.serviceList[iportindex].service=$('#service' + iportindex + index).selectivity('val');
                row.serviceList[iportindex].service=$('#servicecompany' + iportindex + index).is(':checked') ? true : false;
                
                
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
            row['service'] = row.serviceList;
            
            var OFm20=0;OFm40=0;OFm45=0;
            var mandtorymsg="";
            if (['QAHMD'].indexOf(row.pol) >= 0 || 
                    ['QAHMD'].indexOf(row.pot1) >= 0 || 
                    ['QAHMD'].indexOf(row.pot2) >= 0 || 
                    ['QAHMD'].indexOf(row.pot3) >= 0 || 
                    ['QAHMD'].indexOf(row.pot4) >= 0 || 
                    ['QAHMD'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT QAHMD"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT QAHMD charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT QAHMD"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT QAHMD'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT QAHMD Surcharge";
                      }

                  });
                  

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                                       if(nillcheck[0].nilvalues == 'NIL'){
                                           uqrvalid = false;
                                           mandtorymsg = "";
                                       }
                                   }
              }
            
            }
            if (['QAMES'].indexOf(row.pol) >= 0 || 
                    ['QAMES'].indexOf(row.pot1) >= 0 || 
                    ['QAMES'].indexOf(row.pot2) >= 0 || 
                    ['QAMES'].indexOf(row.pot3) >= 0 || 
                    ['QAMES'].indexOf(row.pot4) >= 0 || 
                    ['QAMES'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT MESAIEED"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT MESAIEED charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT MESAIEED"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT MESAIEED Surcharge";
                      }

                  });
                  

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                                       if(nillcheck[0].nilvalues == 'NIL'){
                                           uqrvalid = false;
                                           mandtorymsg = "";
                                       }
                                   }
              }
            
            }
            if (['SDPZU'].indexOf(row.pol) >= 0 || 
                    ['SDPZU'].indexOf(row.pot1) >= 0 || 
                    ['SDPZU'].indexOf(row.pot2) >= 0 || 
                    ['SDPZU'].indexOf(row.pot3) >= 0 || 
                    ['SDPZU'].indexOf(row.pot4) >= 0 || 
                    ['SDPZU'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT PORT SUDAN"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT PORT SUDAN charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT PORT SUDAN"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                      }

                  });
                  

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                                       if(nillcheck[0].nilvalues == 'NIL'){
                                           uqrvalid = false;
                                           mandtorymsg = "";
                                       }
                                   }
              }
            
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0)  && !uqrvalid) {
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){  
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT UMMQASR"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                      if(json.Type != null && json.Type.trim() == 'OF'){
                          OFm20= json.M20;
                          OFm40= json.M40;
                          OFm45= json.M45;
                      }
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT UMMQASR Surcharge";
                      }

                  });

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                                       if(nillcheck[0].nilvalues == 'NIL'){
                                           uqrvalid = false;
                                           mandtorymsg = "";
                                       }
                                   }
              }
            }
            if ((['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pol) >= 0 ||
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot1) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot2) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot3) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot4) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid){
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add PHC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "PHC AT UMMQASR"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {               
                   
                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  PHC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){  
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "MT CONTAINER MONITORING FEE"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){                          
                         mandtorymsg="Please add MT CONTAINER MONITORING FEE charges";
                     }
                     else{
                         var nillcheck = $filter('filter')(nilValueJs, {
                             Type : "MT CONTAINER MONITORING FEE"
                         },true); 
                    angular.forEach(gtJSON, function(json, jsindex) { 
                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mandtorymsg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                        }

                    });

                    if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                                         if(nillcheck[0].nilvalues == 'NIL'){
                                              mandtorymsg = "";
                                         }
                                     }
                     }
                }
            }
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type  && (handsonDatav.Type=='OF' || handsonDatav.Type=='TUTICORIN PORT ADDITIONAL')) {
                                    if(handsonnext.nilvalues != "NIL" && handsonDatav.nilvalues != "NIL"){
                                    if ((handsonnext.M20 != 0.0 && handsonDatav.M20 == 0.0) || (handsonnext.M20 == 0.0 && handsonDatav.M20 != 0.0) || 
                                            (handsonnext.M40 != 0.0 && handsonDatav.M40 == 0.0) || (handsonnext.M40 == 0.0 && handsonDatav.M40 != 0.0)
                                            || (handsonnext.M45 != 0.0 && handsonDatav.M45 == 0.0) || 
                                            (handsonnext.M45 == 0.0 && handsonDatav.M45 != 0.0) ||
                                            (handsonnext.D20 != 0.0 && handsonDatav.D20 == 0.0) || 
                                            (handsonnext.D20 == 0.0 && handsonDatav.D20 != 0.0) || 
                                            (handsonnext.D40 != 0.0 && handsonDatav.D40 == 0.0) || 
                                            (handsonnext.D40 == 0.0 && handsonDatav.D40 != 0.0) || 
                                            (handsonnext.D45 != 0.0 && handsonDatav.D45 == 0.0) ||
                                            (handsonnext.D45 == 0.0 && handsonDatav.D45 != 0.0) ) {

                                        isvalid = false;
                                        msg = "Please add charges for " + handsonnext.Type;
                                    }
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
            
            if(!$scope.checkundefined(row.pot1)){
               var handsondat= row['handson0' + index]
               angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                   var polva = $filter('filter')(handsondat, {
                       Type : surPortRel.id
                   },true);
                   if(!$scope.checkundefined(polva) && polva.length>0){
                       var toport =    $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pot1,id:surPortRel.id
                       },true);
                       var fromport =  $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pol,id:surPortRel.id
                       },true);
                       if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                           isvalid=false;
                           msg = " Please remove "+surPortRel.id +" Surcharge under  port pair "+row.pol +"-"+ row.pot1;
                       }
                      
                      
                   }
                       
               });  
              
               angular.forEach(row.potList, function(potList, potIndex) {
                   var potIndexloca=potIndex+1;
                   var handsondat= row['handson'+potIndexloca + index]
                   angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                       var polva = $filter('filter')(handsondat, {
                           Type : surPortRel.id
                       },true);
                   
                       if(!$scope.checkundefined(polva) && polva.length>0){
                           
                           var toport = [];                       
                           
                           var toportv = '';
                          
                          if($scope.checkundefined(row["pot"+(potIndexloca+1)])){
                              toportv=row.fpod;
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row.fpod,id:surPortRel.id
                              },true);
                               
                          }else{
                              toportv=row["pot"+(potIndexloca+1)];
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row["pot"+(potIndexloca+1)],id:surPortRel.id
                              },true);
                                
                          }
                         
                           
                           var fromportv =  row["pot"+potIndexloca]
                           var fromport =  $filter('filter')($scope.surchargePortRelation, {
                               text : row["pot"+potIndexloca],id:surPortRel.id
                           },true);
                           if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                               isvalid=false;
                               msg = "  Please remove "+surPortRel.id +" Surcharge in port pair "+fromportv +"-"+ toportv;
                           }
                          
                       }
                           
                   });  
               })
               
             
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
        });
        $scope.id = $stateParams.quotationId;
        $scope.transQuot.quotationNo = $stateParams.quotationId;
        if($scope.checkundefined(mandtorymsg)){
            isvalid=false;
            msg=mandtorymsg;
        }

        if (!isvalid) {
            logger.logError(msg);
        } else {
            if ($scope.companydetails.text != 'C0001') {

                $http.post('app/TransQuotSel/checkDuplicatQuot', $scope.transQuot).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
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
                                    
                                        }
                                logger.logSuccess("Data Updated Successfully");
                                $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                            }else{
                                logger.logError(data.message);
                            }

                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                    } else {
                        logger.logError(data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
            }else{
            $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
                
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
                        
                            }
                    logger.logSuccess("Data updated Successfully");
                    $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                }else{
                    logger.logError(data.message);
                }
               

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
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
    $scope.surchargePortRelation =[];
    $http.post('app/commonUtility/getSurchargePort').success(function(datas) {
         
        $scope.surchargePortRelation =datas.commonUtilityBean;
    }).error(function(data) {

    });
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
            },true);
            

            $scope.transQuot.paymentTerms = mloList[0].paymentTerms;
            if ($scope.id != '' && $scope.id != undefined) {
            $scope.objpay={
                    id:newValue,
                    quotationNo:$scope.id
            }
            $http.post('app/Quotation/getPayerForQuotation', $scope.objpay).success(function(datas) {
                $scope.payerList = datas;

            }).error(function(data) {

            });
            }else{
                $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                    $scope.payerList = datas;

                }).error(function(data) {

                });
            }
                    
           
        } else {

        }
    });
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        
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
        data["id"] = "Diff Ex.Vsls";
        data["text"] = "Diff Ex.Vsls";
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

		data = {};
        data["id"] = "Diff Ex.Vsls";
        data["text"] = "Diff Ex.Vsls";
        $scope.containerTypeBillingList.push(data);
    }

$scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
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
            pricingremarks:'',
            tremarks:'' 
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
                    }).on('selectivity-selected', function(obj) {
                        if (obj != '' && obj != undefined) {
                            var obj = $filter('filter')($scope.sectorList, {
                                id :  obj.id
                            },true);
                            
                            if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                $('#servicecompany0' + ser).attr('disabled', false);
                                $('#servicecompany0' + ser).prop('checked', false);        
                            }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                $('#servicecompany0' + ser).attr('disabled', true);
                                $('#servicecompany0' + ser).prop('checked', true);
                            }
                        }
                    });
                    $('#service1' + ser).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        if (obj != '' && obj != undefined) {
                            var obj = $filter('filter')($scope.sectorList, {
                                id :  obj.id
                            },true);
                            
                            if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                $('#servicecompany1' + ser).attr('disabled', false);   
                                $('#servicecompany1' + ser).prop('checked', false);
                            }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                $('#servicecompany1' + ser).attr('disabled', true);   
                                $('#servicecompany1' + ser).prop('checked', true);
                            }
                        }
                    });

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
            console.log($('#vessel_id').selectivity('val') || []);

            var data = $('#vessel_id').selectivity('val') || [];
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
        });

    }

    $scope.data = function() {
        $scope.id = $stateParams.quotationId;

        $scope.edittransData();
        $scope.edit = true;

    }
    $scope.data();
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45","NIL" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : false,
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
                                if(handsondata!=null){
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
                                    if(handsondata.Type!=null){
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
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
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
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                    }
                    var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                    if(nilvaludata  ==  "NIL"){

                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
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
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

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
              
                    
                  //  resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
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
                      //nilvalues:''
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
            //nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                   // Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                  //  OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
                   // THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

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
           // "nilvalues":THCnilvalues

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
            //"nilvalues":OFnilvalues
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
        $location.path("/transhQuotList/list" );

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

app.controller('popupCtrl', function($scope,quoNumber, $http, ngDialog, logger, $location) {
    $scope.quoNumber = quoNumber;
    
    $scope.closeDialog = function() {
        ngDialog.close();
     };
});
app.controller('TransQuotAddCtrl', function($scope, $rootScope, $stateParams, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, validationService, toaster, $controller) {

    $scope.edit = false;
    $scope.quotationTypeList = [];
    $scope.termsofshipmentList = [];
    $scope.payerList = [];
    $scope.vesselList = [];
    $scope.portpotList = [];
    $scope.porttList = [];
    $scope.voyageList = [];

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
        }else if(obj=='CURRENCY'){
            $scope.transQuot.currencyCode='';
            $('#currency_id .selectivityId').click();
        }
        
       
    }
$scope.checkundefined=function(value){
    var invalid=false;
    if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
        invalid=true;
    }
    return invalid;
    
}
$scope.userId ='';
$http.post('app/dashboard/getUserObj').success(function(datas){
    $scope.userId = datas.userId;
}).error(function(datas) {
});
$scope.companydetails={};
$http.get('app/commonUtility/companyName').success(function(datas) {
    $scope.companydetails = datas;
    
}).error(function(datas) {
});
$scope.subslotPayer = [];
$http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
    $scope.subslotPayer = datas;
    }).error(function(datas) {
});
$scope.checkValidation=function(){
    
    var alertmsg="<ui><h4>Please fill the required fields</h4>";
    var msg="";
    if($scope.checkundefined($scope.transQuot.mlo)){
        msg=msg+"<li>CUSTOMER :Field is required.</li>";
    } 
//    if($scope.checkundefined($scope.transQuot.payerName)){
//        msg=msg+"<li>PAYER :Field is required.</li>";
//    }
    if($scope.checkundefined($scope.transQuot.currencyCode)){
        msg=msg+"<li>CURRENCY :Field is required.</li>";
    }else{
        
        var payercheck = $filter('filter')($scope.subslotPayer, {
            payer : $scope.transQuot.payerName,companycode:$scope.companydetails.text
        }, true);
        
        if(!$scope.checkundefined(payercheck) && payercheck.length>0 && $scope.checkundefined($scope.transQuot.subslot)){
            msg = msg + "<li>SUBSLOT : Please select subslot.</li>";
        }else if(!$scope.checkundefined(payercheck) && payercheck.length>0 && !$scope.checkundefined($scope.transQuot.subslot)
                && $scope.transQuot.subslot!='BA1000'){
            var subslotcheck =   $filter('filter')(payercheck, {
                subslot : $scope.transQuot.subslot,companycode:$scope.companydetails.text
            }, true);                   
            if($scope.checkundefined(subslotcheck)|| subslotcheck.length==0){
            msg = msg + "<li>SUBSLOT : Please select subslot as "+ payercheck[0].subslotname+" for payer "+payercheck[0].payername+"   </li>";
            }
        }
        
    } if($scope.checkundefined($scope.transQuot.quotationType)){
        msg=msg+"<li>QUOTATION TYPE :Field is required.</li>";
    }
    
    if(!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.vessel)){
        msg=msg+"<li>VESSEL :Field is required.</li>";
    }if(!$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && $scope.checkundefined($scope.transQuot.voyage)){
        msg=msg+"<li>VOYAGE :Field is required.</li>";
    }if($scope.companydetails.text =='C0001' && !$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.transQuot.teus) || $scope.transQuot.teus==0)){
        msg=msg+"<li>TEUS :Field is required.</li>";
    }if($scope.companydetails.text =='C0001' && !$scope.checkundefined($scope.transQuot.quotationType) && $scope.transQuot.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.transQuot.projVolume) || $scope.transQuot.projVolume==0)){
        msg=msg+"<li>Projected Volume :Field is required.</li>";
    }
   
  
    angular.forEach($scope.transQuot.chargesDetails, function(chargesDetail, index) {            
        chargesDetail.subValidfroms=$("#subValidfrom" + index).val();
        chargesDetail.subValidTos=$("#subValidTo" + index).val();
        if($scope.checkundefined(chargesDetail.termsofshipment)){
            msg=msg+"<li>Row :"+(index+1)+"# TERMS OF SHIPMENT :Field is required.</li>";
        }
        
        
        if($scope.checkundefined(chargesDetail.pol)){
            msg=msg+"<li>Row :"+(index+1)+"# POL :Field is required.</li>";
        }
        if($scope.checkundefined(chargesDetail.fpod)){
            msg=msg+"<li>Row :"+(index+1)+"# FPOD :Field is required.</li>";
        }
        
        if($scope.checkundefined(chargesDetail.subValidfroms)){
            msg=msg+"<li>Row :"+(index+1)+"# VALID FROM :Field is required.</li>";
        }else if($scope.transQuotForm["subValidfrom"+index].$invalid){
            msg=msg+"<li>Row :"+(index+1)+"# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
        }
        if($scope.companydetails.text !='C0001' && $scope.checkundefined(chargesDetail.subValidTos)){
            msg=msg+"<li>Row :"+(index+1)+"# VALID TILL :Field is required.</li>";
        }else if($scope.transQuotForm["subValidTo"+index].$invalid){
            msg=msg+"<li>Row :"+(index+1)+"# VALID TILL Must be a valid date format (dd/mm/yyyy).</li>";
        }   
      /*  if($scope.checkundefined( $('#service0'+index).selectivity('val'))){
            msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
        }*/
        angular.forEach(chargesDetail.potList, function(potList, findex) {
            if($scope.checkundefined(potList.pot)){
                msg=msg+"<li>Row :"+(index+1)+"# POT "+ (findex+1)+" :Field is required.</li>";
            }
         /*   if($scope.checkundefined( $('#service'+(findex+1)+index).selectivity('val'))){
                msg=msg+"<li>Row :"+(index+1)+"# SERVICE :Field is required.</li>";
            }*/
        });
        
    });
    alertmsg=alertmsg+msg+"</ui>";
    if($scope.checkundefined(msg)){
        return '';
    }else 
     {
        return  alertmsg;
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
            invalid=true;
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
        currencyCode:'',
        remarks : '',
        payerName : '',
        vessel : '',
        voyage : '',
        quotationType : '',
         subslot : '',
        chargesDetails : [],
        allinrate:false,
        isprivate:false,
        pcsInvoice : false,
        phcPayer:'',
        thcuqrpayer:'',
        thcjeapayer:'',
        files:[],
        prmoc:false,
        tsJalAc:false,
        containerType:'',
        containerTypeBilling:'',
        teus:0,
        projVolume:0,
    }
  
    $scope.surchargePortRelation =[];
    $http.post('app/commonUtility/getSurchargePort').success(function(datas) {
         
        $scope.surchargePortRelation =datas.commonUtilityBean;
    }).error(function(data) {

    });
    $scope.disabled=false;
    $scope.edittransData = function() {

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        //  $scope.getMloList();
        $scope.voyagefunc($scope.voyageList);
        $scope.vesselfunc($scope.vesselList);
        
        
        $http.get('app/Quotation/getSlot').success(function(datas) {
            console.log(datas);
            $scope.slotList = datas.lQuotationBean;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.phcpayerList = datas;
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);
            $scope.vesselfunc($scope.vesselList);

            $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getPort').success(function(datas) {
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
                                $http.post('app/TransQuotSel/editQuotationDetails', $scope.id).success(function(datas) {

                                    $scope.transQuots = datas.lTransQuotBean[0];

                                    $scope.transQuot.mloName = $scope.transQuots.mloName;
                                    $scope.transQuot.mlo = $scope.transQuots.mlo;
                                    $scope.transQuot.currencyCode = $scope.transQuots.currencyCode;

                                    $scope.transQuot.dataOfIssues = $scope.transQuots.dataOfIssue;
                                    $scope.transQuot.payerName = $scope.transQuots.payerName;

                                    $scope.transQuot.remarks = $scope.transQuots.remarks;
                                    $scope.transQuot.vessel = $scope.transQuots.vessel;
                                    $scope.transQuot.voyage = $scope.transQuots.voyage;
                                    $scope.transQuot.approveby=$scope.transQuots.approveby;
                                    $scope.transQuot.updateHistory=$scope.transQuots.updateHistory;
                                    $scope.transQuot.allinrate=$scope.transQuots.allinrate;
                                    $scope.transQuot.isprivate=$scope.transQuots.isprivate;
                                    $scope.transQuot.pcsInvoice=$scope.transQuots.pcsInvoice;
                                    $scope.transQuot.phcPayer = $scope.transQuots.phcPayer;  
                                    $scope.transQuot.thcuqrpayer = $scope.transQuots.thcuqrpayer;  
                                    $scope.transQuot.thcjeapayer = $scope.transQuots.thcjeapayer;  
                                    $scope.transQuot.prmoc=$scope.transQuots.prmoc;
                                    $scope.transQuot.tsJalAc=$scope.transQuots.tsJalAc;
                                    $scope.transQuot.files=$scope.transQuots.files;
                                    $scope.transQuot.containerType=$scope.transQuots.containerType;
                                    $scope.transQuot.containerTypeBilling=$scope.transQuots.containerTypeBilling;
                                    $scope.transQuot.customerapprovedate=$scope.transQuots.customerapprovedate;
                                    $scope.transQuot.subslot=$scope.transQuots.subslot;
                                    $scope.transQuot.teus=$scope.transQuots.teus;
                                    $scope.transQuot.projVolume=$scope.transQuots.projVolume;
                                    if($scope.transQuot.approveby!='' && $scope.transQuot.approveby !=null && $scope.transQuot.approveby!=undefined && $scope.transQuot.approveby!='null'){
                                       $scope.disabled=true;
                                    }
                                    
                                    $('#vessel_id').selectivity('value',[]);
                                    $('#voyage_id').selectivity('value',[]);
                                    if ($scope.transQuot.vessel != '' && $scope.transQuot.vessel != 'undefined') {
                                    $('#vessel_id').selectivity('value', $scope.transQuot.vessel.split(','))
                                    $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                
                                        $http.post('app/TransQuot/getVesselVoyage', $scope.transQuots.vessel.split(",").join("','")).success(function(datas) {
                                            $scope.voyageList = datas;
                                            $scope.voyagefunc($scope.voyageList);
                                            $('#voyage_id').selectivity('value', $scope.transQuot.voyage.split(','))
                                        }).error(function(data) {

                                        });
                                    }

                                    $scope.transQuot.quotationType = $scope.transQuots.quotationType;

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
                                            invoiceDt:chargesDetail.invoiceDt,
                                            pricingremarks:chargesDetail.pricingremarks,
                                            serviceList:chargesDetail.serviceList,
                                            tremarks:chargesDetail.tremarks 
                                        }
                                        $scope.transQuot.chargesDetails.push(table);
                                    });

                                   
                                        $scope.objpay={
                                                id:$scope.transQuots.mlo,
                                                quotationNo:$scope.id
                                        }
                                        $http.post('app/Quotation/getPayerForQuotation', $scope.objpay).success(function(datas) {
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
                                            }).on('selectivity-selected', function(obj) {
                                                if (obj != '' && obj != undefined) {
                                                    var obj = $filter('filter')($scope.sectorList, {
                                                        id :  obj.id
                                                    },true);
                                                    
                                                    if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', false);
                                                        $('#servicecompany0' + index).prop('checked', false);
                                                    }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', true);
                                                        $('#servicecompany0' + index).prop('checked', true);
                                                    }
                                                }
                                            });
                                            if (serviceList.length >= 1) {

                                                $('#service0' + index).selectivity('val', serviceList[0].service);
                                                if (serviceList[0] != '' && serviceList[0] != undefined) {
                                                    var obj = $filter('filter')($scope.sectorList, {
                                                        id :  serviceList[0].service
                                                    },true);
                                                    
                                                    if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', false);
                                                        $('#servicecompany0' + index).prop('checked', serviceList[0].approve);
                                                    }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                        $('#servicecompany0' + index).attr('disabled', true);     
                                                        $('#servicecompany0' + index).prop('checked', serviceList[0].approve);
                                                    }
                                                }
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
                                                }).on('selectivity-selected', function(obj) {
                                                    if (obj != '' && obj != undefined) {
                                                        var obj = $filter('filter')($scope.sectorList, {
                                                            id :  obj.id
                                                        },true);
                                                        
                                                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', false); 
                                                            $('#servicecompany' + idx + "" + index).prop('checked', false);
                                                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', true);  
                                                            $('#servicecompany' + idx + "" + index).prop('checked', true);
                                                        }
                                                    }
                                                });

                                                if (serviceList.length >= idx) {

                                                    $('#service' + idx + index).selectivity('val', serviceList[idx].service);
                                                    if (serviceList[idx] != '' && serviceList[idx] != undefined) {
                                                        var obj = $filter('filter')($scope.sectorList, {
                                                            id : serviceList[idx].service
                                                        },true);
                                                        
                                                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', false);   
                                                            $('#servicecompany' + idx + "" + index).prop('checked', serviceList[idx].approve);
                                                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                                            $('#servicecompany' + idx + "" + index).attr('disabled', true);     
                                                            $('#servicecompany' + idx + "" + index).prop('checked', serviceList[idx].approve);
                                                        }
                                                    }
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
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        },true);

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

            if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });
                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

                }

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/CY'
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
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[indx].fpod)) {
                    $scope.transQuot.chargesDetails[indx].fpod = '';
                    return false;
                }
                $("#handson" + length + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Loading"));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + indx).handsontable("getData"), fpod, "Discharge"));

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'FIFO' ||  $scope.transQuot.chargesDetails[indx].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'FI/TK')) {
                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {

                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                        }
                    }

                });
            }else if($scope.companydetails.text!='C0001'){

                angular.forEach($scope.transQuot.chargesDetails[indx].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[indx].potList[idx].pot, $scope.transQuot.chargesDetails[indx].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[indx].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        } else {

                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.transQuot.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                            $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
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
            if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/FO' || 
                    $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[indx].termsofshipment == 'CY/HK') && pol != '') {

                if (pol != '' && pol != null && pol != 'null') {

                    $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[indx].pol)) {
                        $scope.transQuot.chargesDetails[indx].pol = '';
                        return false;
                    }
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), pol, "Discharge"));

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

                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), fpod, "Loading"));
                    $("#handson0" + indx).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + indx).handsontable("getData"), fpod, "Discharge"));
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
    $scope.addHandsonchange = function(data, port, Type) {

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

        if (Type == 'Loading' && $scope.transQuot.tsJalAc==false) {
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

    $scope.addHandsoncyfoficy = function(data, port, Type) {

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
            },true);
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
            },true);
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
        if (lenth == 4) {
            logger.logError("Please not allow to add more than 4 POT");
            return false;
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
                }).on('selectivity-selected', function(obj) {
                    if (obj != '' && obj != undefined) {
                        var obj = $filter('filter')($scope.sectorList, {
                            id :  obj.id
                        },true);
                        
                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', false);   
                            $('#servicecompany' + service + indx).prop('checked', true);
                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', true);  
                            $('#servicecompany' + service + indx).prop('checked', false);
                        }
                    }
                });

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
                }).on('selectivity-selected', function(obj) {
                    if (obj != '' && obj != undefined) {
                        var obj = $filter('filter')($scope.sectorList, {
                            id :  obj.id
                        },true);
                        
                        if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', false);   
                            $('#servicecompany' + service + indx).prop('checked', true);
                        }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                            $('#servicecompany' + service + indx).attr('disabled', true);      
                            $('#servicecompany' + service + indx).prop('checked', false);
                        }
                    }
                });

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.transQuot.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else {
            logger.logError("Please select last  POT");
        }

    }
    $scope.submit = function(transQuotForm) {/*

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
        if (new validationService().checkFormValidity($scope.transQuotForm)) {
            $scope.save(transQuotForm);
        } else {

            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
        }
    */
        
var alertmsg=$scope.checkValidation();

        if($scope.checkundefined(alertmsg)){
            $scope.popupValidation(transQuotForm);       
         }else{
            $('#quotationsave').attr('disabled', false);
            logger.logError(alertmsg);
        }
    };
    
    
    $scope.popupValidation = function(transQuotForm) {
        var keepGoing = true;
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
              
            
            var resResult = row.potList[0].pot.search("JEA");
            if(keepGoing){
                if(resResult==0){
                    row.mlo = $scope.transQuot.mlo; 
                    row.payerName = $scope.transQuot.payerName;
                    $http.post('app/TransQuotSel/popupQuotationCheck', row).success(function(data){
                      $scope.result = data;
                      if(data.success==true){
                          $scope.popupView(data.quotationNo);  
                      }else{
                          $scope.save(transQuotForm); 
                      }
                     });
                    keepGoing = false;
                }else{
                    $scope.save(transQuotForm);
                }
            }
       });
    }
    
    
    $scope.popupView = function(quoNumber) {
        ngDialog.close();
        ngDialog.open({
            template : 'quotationConfirmation',
            scope : $scope,
            controller : $controller('popupCtrl', {
                $scope : $scope,
                quoNumber : quoNumber
            })
        });
    }

    $scope.closeDialog = function() {
        ngDialog.close();
     };
     
    $scope.updatesubmit = function(transQuotForm) {
        
var alertmsg=$scope.checkValidation();
        
        if($scope.checkundefined(alertmsg)){
            $scope.update(transQuotForm);            
        }else{
            logger.logError(alertmsg);
        }

       /* if (new validationService().checkFormValidity($scope.transQuotForm)) {
            $scope.update(transQuotForm);
        } else {
            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.voyage == '' || $scope.transQuot.voyage == null || $scope.transQuot.voyage == 'null' || $scope.transQuot.voyage == undefined)) {
                var voya = {
                    field : "voyage_id",
                    formName : "transQuotForm",
                    friendlyName : "VOYAGE",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(voya);
            }

            if ($scope.transQuot.quotationType == 'oneOff' && ($scope.transQuot.vessel == '' || $scope.transQuot.vessel == null || $scope.transQuot.vessel == 'null' || $scope.transQuot.vessel == undefined)) {
                var vess = {
                    field : "vessel_id",
                    formName : "transQuotForm",
                    friendlyName : "VESSEL",
                    message : "Field is required.",

                }
                $scope.transQuotForm.$validationSummary.push(vess);
            }
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transQuotForm.$validationSummary), 5500, 'trustedHtml');
        }*/
    };

    $scope.save = function(transQuotForm) {
	 ngDialog.close();
        $('#quotationsave').attr('disabled', true);
        $scope.addindex=-1;
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var msg = "";
        var isvalid = true,uqrvalid=false;
        var nilValueJs=[];
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];

            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            var nildata = $filter('filter')(gtJSON, {
                nilvalues : "NIL"
            },true);
            if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
                nilValueJs = nilValueJs.concat(nildata);
                }
            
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

            //service.push($('#service0' + index).selectivity('val'))
            service.push({service:$('#service0' + index).selectivity('val'),approve:$('#servicecompany0' + index).is(':checked') ? true : false,userid:''});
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
                var nildata = $filter('filter')(gtJSON, {
                    nilvalues : "NIL"
                },true);
                if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
                    nilValueJs = nilValueJs.concat(nildata);
                    }
               // service.push($('#service' + iportindex + index).selectivity('val'));
                service.push({service:$('#service' + iportindex + index).selectivity('val'),approve:$('#servicecompany' + iportindex + index).is(':checked') ? true : false,userid:''});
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
            var OFm20=0;OFm40=0;OFm45=0;
            var mandtorymsg="";
            if (['QAHMD'].indexOf(row.pol) >= 0 || 
                    ['QAHMD'].indexOf(row.pot1) >= 0 || 
                    ['QAHMD'].indexOf(row.pot2) >= 0 || 
                    ['QAHMD'].indexOf(row.pot3) >= 0 || 
                    ['QAHMD'].indexOf(row.pot4) >= 0 || 
                    ['QAHMD'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT QAHMD"
                },true); 
               
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT QAHMD charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT QAHMD"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT QAHMD'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT QAHMD Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['QAMES'].indexOf(row.pol) >= 0 || 
                    ['QAMES'].indexOf(row.pot1) >= 0 || 
                    ['QAMES'].indexOf(row.pot2) >= 0 || 
                    ['QAMES'].indexOf(row.pot3) >= 0 || 
                    ['QAMES'].indexOf(row.pot4) >= 0 || 
                    ['QAMES'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT MESAIEED"
                },true); 
               
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT MESAIEED charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT MESAIEED"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT MESAIEED Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['SDPZU'].indexOf(row.pol) >= 0 || 
                    ['SDPZU'].indexOf(row.pot1) >= 0 || 
                    ['SDPZU'].indexOf(row.pot2) >= 0 || 
                    ['SDPZU'].indexOf(row.pot3) >= 0 || 
                    ['SDPZU'].indexOf(row.pot4) >= 0 || 
                    ['SDPZU'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT PORT SUDAN"
                },true); 
               
                 if($scope.checkundefined(mtfee) && mtfee.length==0){    
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT PORT SUDAN charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT PORT SUDAN"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){     
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT UMMQASR"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                      if(json.Type != null && json.Type.trim() == 'OF'){
                          OFm20= json.M20;
                          OFm40= json.M40;
                          OFm45= json.M45;
                      }
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pol) >= 0 ||
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot1) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot2) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot3) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot4) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid){
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){   
                     uqrvalid = true;
                     mandtorymsg = "Please add PHC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "PHC AT UMMQASR"
                  },true); 
                  angular.forEach(gtJSON, function(json, jsindex) {               
                   
                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  PHC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){  
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "MT CONTAINER MONITORING FEE"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){                          
                         mandtorymsg="Please add MT CONTAINER MONITORING FEE charges";
                     }
                     else{
                         var nillcheck = $filter('filter')(nilValueJs, {
                             Type : "MT CONTAINER MONITORING FEE"
                         },true); 
                    angular.forEach(gtJSON, function(json, jsindex) { 
                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mandtorymsg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                        }

                    }); 
                    if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                        if(nillcheck[0].nilvalues == 'NIL'){
                             mandtorymsg = "";
                        }
                    }
                     }
                }
            }
            if(!$scope.checkundefined(mandtorymsg)){
                isvalid=false;
                msg=mandtorymsg;
            }
            
            if(!(row.pol=='AEJE1' || row.pol == 'AEJE2' || row.pol == 'AEJE3')   &&  (row.pot1 != 'SOBBO' && row.pot2 != 'SOBBO' && row.pot3 != 'SOBBO' && row.pot4 != 'SOBBO')){
            angular.forEach(handsonDatavalida, function(maindata, maidx) {
                angular.forEach(maindata, function(handsonDatav, hadindex) {
                    angular.forEach(handsonDatavalida, function(nextdata, nexidx) {
                        if (maidx != nexidx) {
                            angular.forEach(nextdata, function(handsonnext, hadnxtin) {

                                if (handsonnext.Type == handsonDatav.Type  && (handsonDatav.Type=='OF' || handsonDatav.Type=='TUTICORIN PORT ADDITIONAL')) {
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
        });
        
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            
            if(!$scope.checkundefined(row.pot1)){
               var handsondat= row['handson0' + index]
               angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                   var polva = $filter('filter')(handsondat, {
                       Type : surPortRel.id
                   },true);
                   if(!$scope.checkundefined(polva) && polva.length>0){
                       var toport =    $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pot1,id:surPortRel.id
                       },true);
                       var fromport =  $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pol,id:surPortRel.id
                       },true);
                       if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                           isvalid=false;
                           msg = " Please remove "+surPortRel.id +" Surcharge under  port pair "+row.pol +"-"+ row.pot1;
                       }
                      
                      
                   }
                       
               });  
              
               angular.forEach(row.potList, function(potList, potIndex) {
                   var potIndexloca=potIndex+1;
                   var handsondat= row['handson'+potIndexloca + index]
                   angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                       var polva = $filter('filter')(handsondat, {
                           Type : surPortRel.id
                       },true);
                   
                       if(!$scope.checkundefined(polva) && polva.length>0){
                           
                           var toport = [];                       
                           
                           var toportv = '';
                          
                          if($scope.checkundefined(row["pot"+(potIndexloca+1)])){
                              toportv=row.fpod;
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row.fpod,id:surPortRel.id
                              },true);
                               
                          }else{
                              toportv=row["pot"+(potIndexloca+1)];
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row["pot"+(potIndexloca+1)],id:surPortRel.id
                              },true);
                                
                          }
                         
                           
                           var fromportv =  row["pot"+potIndexloca]
                           var fromport =  $filter('filter')($scope.surchargePortRelation, {
                               text : row["pot"+potIndexloca],id:surPortRel.id
                           },true);
                           if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                               isvalid=false;
                               msg = "  Please remove "+surPortRel.id +" Surcharge in port pair "+fromportv +"-"+ toportv;
                           }
                          
                       }
                           
                   });  
               })
               
             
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
        });
        console.log($scope.transQuot);
        
        if (!isvalid) {
            $('#quotationsave').attr('disabled', false);
            logger.logError(msg);
        } else {
            if ($scope.companydetails.text != 'C0001') {


                $http.post('app/TransQuotSel/checkDuplicatQuot', $scope.transQuot).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                            $('#quotationsave').attr('disabled', false);
                            if (data.success == true) {

                                $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                                    $('#quotationsave').attr('disabled', false);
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
                                            
                                                }
                                        logger.logSuccess("Data Saved Successfully");
                                        $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                    }else{
                                        logger.logError(data.message);
                                    }
                                   
                                    console.log(data)

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            }else{

                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                plain : true,
                                scope : $scope
                            }).then(function(value) {

                                $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                                    $('#quotationsave').attr('disabled', false);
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
                                            
                                                }
                                        logger.logSuccess("Data Saved Successfully");
                                        $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                    }else{
                                        logger.logError(data.message);
                                    }
                                   
                                    console.log(data)

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            });
                        
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                       
                    } else {
                        logger.logError(data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
            
               
            
            }else{

                $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {    $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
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
                                
                                    }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                        }else{
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });}else{

                    ngDialog.openConfirm({
                        template :

                        ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                        '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                        plain : true,
                        scope : $scope
                    }).then(function(value) {    $http.post('app/TransQuotSel/saveQuotation', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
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
                                
                                    }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                        }else{
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });});
                
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
               
            
        
            }
        }
        ngDialog.close();
    }

    $scope.update = function(transQuotForm) {
        $scope.addindex=-1;
        $scope.transQuot.dataOfIssues = $('#dataOfIssues').val();
        var validRemarks="";
        var isvalid = true,uqrvalid=false;
        var msg = "";
        var invoicecheck=false;
        var invoiceDt="";
        var polinvoice="";
        var nilValueJs=[];
        angular.forEach($scope.transQuot.chargesDetails, function(row, index) {
            var service = [];
            var handsonDatavalida = [];

            var data = $("#handson0" + index).handsontable("getData");
            var gtdata = JSON.stringify(data);
            var gtJSON = JSON.parse(gtdata);
            row['handson0' + index] = gtJSON;
            handsonDatavalida.push(gtJSON);
            var nildata = $filter('filter')(gtJSON, {
                nilvalues : "NIL"
            },true); 
            if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
                nilValueJs = nilValueJs.concat(nildata);
                }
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
          //  service.push($('#service0' + index).selectivity('val'));
            
            if(row.serviceList==undefined || row.serviceList =='' || row.serviceList==null || row.serviceList[0]==undefined || row.serviceList[0] =='' || row.serviceList[0]==null){
                row.serviceList=[{service:$('#service0' + index).selectivity('val'),approve:$('#servicecompany0' + index).val(),userid:''}];
            }
            if(row.serviceList[0].service!=$('#service0' + index).selectivity('val')){
                row.serviceList[0].userid='';
            }
            row.serviceList[0].service=$('#service0' + index).selectivity('val');
            row.serviceList[0].approve=$('#servicecompany0' + index).is(':checked') ? true : false;
            
            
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
                var nildata = $filter('filter')(gtJSON, {
                    nilvalues : "NIL"
                },true); 
                if(!$scope.checkundefined(nildata) &&  nildata.length!=0){  
                    nilValueJs = nilValueJs.concat(nildata);
                    }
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
                if(row.serviceList[iportindex]==undefined || row.serviceList[iportindex] =='' || row.serviceList[iportindex]==null){
                    row.serviceList[iportindex]={service:$('#service' + iportindex + index).selectivity('val'),approve:$('#servicecompany' + iportindex + index).is(':checked') ? true : false,userid:''};
                }
                if(row.serviceList[iportindex].service!=$('#service' + iportindex + index).selectivity('val')){
                    row.serviceList[iportindex].userid='';
                }
                row.serviceList[iportindex].service=$('#service' + iportindex + index).selectivity('val');
                row.serviceList[iportindex].approve=$('#servicecompany' + iportindex + index).is(':checked') ? true : false;
                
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
            row['service'] =  row.serviceList;
            var OFm20=0;OFm40=0;OFm45=0;
            var mandtorymsg="";
            if (['QAHMD'].indexOf(row.pol) >= 0 || 
                    ['QAHMD'].indexOf(row.pot1) >= 0 || 
                    ['QAHMD'].indexOf(row.pot2) >= 0 || 
                    ['QAHMD'].indexOf(row.pot3) >= 0 || 
                    ['QAHMD'].indexOf(row.pot4) >= 0 || 
                    ['QAHMD'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT QAHMD"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT QAHMD charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT QAHMD"
                  },true);
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT QAHMD'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT QAHMD Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['QAMES'].indexOf(row.pol) >= 0 || 
                    ['QAMES'].indexOf(row.pot1) >= 0 || 
                    ['QAMES'].indexOf(row.pot2) >= 0 || 
                    ['QAMES'].indexOf(row.pot3) >= 0 || 
                    ['QAMES'].indexOf(row.pot4) >= 0 || 
                    ['QAMES'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT MESAIEED"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT MESAIEED charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT MESAIEED"
                  },true);
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT MESAIEED Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if (['SDPZU'].indexOf(row.pol) >= 0 || 
                    ['SDPZU'].indexOf(row.pot1) >= 0 || 
                    ['SDPZU'].indexOf(row.pot2) >= 0 || 
                    ['SDPZU'].indexOf(row.pot3) >= 0 || 
                    ['SDPZU'].indexOf(row.pot4) >= 0 || 
                    ['SDPZU'].indexOf(row.pod) >= 0) {

                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT PORT SUDAN"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){  
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT PORT SUDAN charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT PORT SUDAN"
                  },true); 
                  
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                    
                      if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                      }

                  });

                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "THC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){           
                     uqrvalid = true;
                     mandtorymsg = "Please add THC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "THC AT UMMQASR"
                  },true);
                  angular.forEach(gtJSON, function(json, jsindex) {                     
                      if(json.Type != null && json.Type.trim() == 'OF'){
                          OFm20= json.M20;
                          OFm40= json.M40;
                          OFm45= json.M45;
                      }
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  THC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pol) >= 0 ||
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot1) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot2) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot3) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pot4) >= 0 || 
                ['IQSS', 'IQSJ', 'IQSG','IQSP','IQIST'].indexOf(row.pod) >= 0 ) && !uqrvalid){
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){      
                     uqrvalid = true;
                     mandtorymsg = "Please add PHC AT UMMQASR charges"
              }else{
                  var nillcheck = $filter('filter')(nilValueJs, {
                      Type : "PHC AT UMMQASR"
                  },true);
                  angular.forEach(gtJSON, function(json, jsindex) {               
                   
                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR'
                          && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 
                          && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          mandtorymsg = "Please add charges for  PHC AT UMMQASR Surcharge";
                      }

                  });
                  if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                      if(nillcheck[0].nilvalues == 'NIL'){
                          uqrvalid = false;
                          mandtorymsg = "";
                      }
                  }
              }
            }
            if ((['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pol) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot1) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot2) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot3) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pot4) >= 0 || 
                    ['UQR', 'IQSS', 'IQSJ', 'IQSK','IQSG','IQSP','ICT','IQBGT','IQIST'].indexOf(row.pod) >= 0) && !uqrvalid) {
                if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){  
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "MT CONTAINER MONITORING FEE"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){                          
                         mandtorymsg="Please add MT CONTAINER MONITORING FEE charges";
                     }
                     else{
                         var nillcheck = $filter('filter')(nilValueJs, {
                             Type : "MT CONTAINER MONITORING FEE"
                         },true);
                    angular.forEach(gtJSON, function(json, jsindex) { 
                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mandtorymsg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                        }

                    }); 
                    if(!$scope.checkundefined(nillcheck) && nillcheck.length!=0){     
                        if(nillcheck[0].nilvalues == 'NIL'){
                             mandtorymsg = "";
                        }
                    }
                     }
                }
            }
            if(!$scope.checkundefined(mandtorymsg)){
                isvalid=false;
                msg=mandtorymsg;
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
        
        
       
        if(row.invoiceDt!=null && row.invoiceDt!=undefined && row.invoiceDt!=''){
            var fromDate=row.invoiceDt;
            var toDate=row.subValidTos;
            var from =fromDate.split("/");
            var to =toDate.split("/");
            toDate = new Date(to[2], to[1] - 1, to[0]);
            fromDate = new Date(from[2], from[1] - 1, from[0]);
            if (toDate < fromDate) {
                invoicecheck=true;
                invoiceDt=row.invoiceDt;
                polinvoice=row.pol+"-"+row.fpod;
            }
        }
            if(!$scope.checkundefined(row.pot1)){
               var handsondat= row['handson0' + index]
               angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                   var polva = $filter('filter')(handsondat, {
                       Type : surPortRel.id
                   },true);
                   if(!$scope.checkundefined(polva) && polva.length>0){
                       var toport =    $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pot1,id:surPortRel.id
                       },true);
                       var fromport =  $filter('filter')($scope.surchargePortRelation, {
                           text :  row.pol,id:surPortRel.id
                       },true);
                       if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                           isvalid=false;
                           msg = " Please remove "+surPortRel.id +" Surcharge in  port pair "+row.pol +"-"+ row.pot1;
                       }
                      
                      
                   }
                       
               });  
              
               angular.forEach(row.potList, function(potList, potIndex) {
                   var potIndexloca=potIndex+1;
                   var handsondat= row['handson'+potIndexloca + index]
                   angular.forEach($scope.surchargePortRelation, function(surPortRel, index) {
                       var polva = $filter('filter')(handsondat, {
                           Type : surPortRel.id
                       },true);
                   
                       if(!$scope.checkundefined(polva) && polva.length>0){
                           
                           var toport = [];                       
                           
                           var toportv = '';
                          
                          if($scope.checkundefined(row["pot"+(potIndexloca+1)])){
                              toportv=row.fpod;
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row.fpod,id:surPortRel.id
                              },true);
                               
                          }else{
                              toportv=row["pot"+(potIndexloca+1)];
                              toport= $filter('filter')($scope.surchargePortRelation, {
                                  text :  row["pot"+(potIndexloca+1)],id:surPortRel.id
                              },true);
                                
                          }
                         
                           
                           var fromportv =  row["pot"+potIndexloca]
                           var fromport =  $filter('filter')($scope.surchargePortRelation, {
                               text :  row["pot"+potIndexloca],id:surPortRel.id
                           },true);
                           if($scope.checkundefined(toport) && $scope.checkundefined(fromport) && toport.length==0 && fromport.length==0){
                               isvalid=false;
                               msg = "  Please remove "+surPortRel.id +" Surcharge in port pair "+fromportv +"-"+ toportv;
                           }
                          
                       }
                           
                   });  
               })
               
             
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
        });
        
$scope.transQuot.validRemarks=validRemarks;
        $scope.id = $stateParams.quotationId;
        $scope.transQuot.quotationNo = $stateParams.quotationId;
        
        
        if (!isvalid) {
            logger.logError(msg);
        } else {
            if(invoicecheck){
                ngDialog.openConfirm({            
                    template:
                        
           ' <div class="modal-header">CONFIRMATION</div> '+
                        '  <div class="row"> '+
                        '  <div class="col-lg-12"> '+
                        '   <div class="col-lg-12"> '+
                        '  Invoice already generated with valid date ('+invoiceDt+') for port pair '+polinvoice+'.Do you like to make this quotation as invalid? '+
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
                    $scope.quotation.mlo = '';

                    $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                    console.log(quotation);
                    $scope.quotation.quotationNo = $scope.id
                    $http.post('app/TransQuotSel/deleteQuotation', $scope.quotation.quotationNo).success(function(data) {

                        if (data == true) {
                            logger.logSuccess("Invalid Quotation Successfully");
                            $location.path("/quotation/list")
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });  
                },function(reject){
                    console.log(reject);
                    
                    
                });
            }else{
                if ($scope.companydetails.text != 'C0001') {



                    $http.post('app/TransQuotSel/checkDuplicatQuot', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
                        if (data.success == true) {
                            $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                                $('#quotationsave').attr('disabled', false);
                                if (data.success == true) {
                                    $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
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
                                                
                                                    }
                                            logger.logSuccess("Data Updated Successfully");
                                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                        }else{
                                            logger.logError(data.message);
                                        }

                                    }).error(function(data) {
                                        logger.logError("Error Please Try Again");
                                    });
                                }else{

                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                    plain : true,
                                    scope : $scope
                                }).then(function(value) {
                                    $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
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
                                                
                                                    }
                                            logger.logSuccess("Data Updated Successfully");
                                            $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                        }else{
                                            logger.logError(data.message);
                                        }

                                    }).error(function(data) {
                                        logger.logError("Error Please Try Again");
                                    });
                                });
                            
                                }
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                           
                        } else {
                            logger.logError(data.message);
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                
                
                
                
                }else{

                    $http.post('app/TransQuotSel/checkDiffPayer', $scope.transQuot).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
                        if (data.success == true) {    $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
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
                                                       
                                                           }
                                                   logger.logSuccess("Data Updated Successfully");
                                                   $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                               }else{
                                                   logger.logError(data.message);
                                               }

                                           }).error(function(data) {
                                               logger.logError("Error Please Try Again");
                                           });}else{

                        ngDialog.openConfirm({
                            template :

                            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                            plain : true,
                            scope : $scope
                        }).then(function(value) {    $http.post('app/TransQuotSel/updateQuotation', $scope.transQuot).success(function(data) {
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
                                                       
                                                           }
                                                   logger.logSuccess("Data Updated Successfully");
                                                   $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                                               }else{
                                                   logger.logError(data.message);
                                               }

                                           }).error(function(data) {
                                               logger.logError("Error Please Try Again");
                                           });});
                    
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                   
                
        
                }
            }
        }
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
							$scope.transQuot.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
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
            },true);

            $scope.transQuot.paymentTerms = mloList[0].paymentTerms;
            if ($scope.id != '' && $scope.id != undefined) {
                $scope.objpay={
                        id:newValue,
                        quotationNo:$scope.id
                }
                $http.post('app/Quotation/getPayerForQuotation', $scope.objpay).success(function(datas) {
                    $scope.payerList = datas;

                }).error(function(data) {

                });
                }else{
            $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                $scope.payerList = datas;

            }).error(function(data) {

            });
                }
        } else {

        }
    });
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
        
        data = {};
        data["id"] = "SPECIAL RATE";
        data["text"] = "SPECIAL RATE";
        $scope.containerTypeBillingList.push(data);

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
        data["id"] = "Diff Ex.Vsls";
        data["text"] = "Diff Ex.Vsls";
        $scope.containerTypeList.push(data);
//        data = {};
//        data["id"] = "REEFER BAF";
//        data["text"] = "REEFER BAF";
//        $scope.containerTypeList.push(data);
        
        data = {};
        data["id"] = "JV TBL";
        data["text"] = "JV TBL";
        $scope.containerTypeBillingList.push(data);

		data = {};
        data["id"] = "Diff Ex.Vsls";
        data["text"] = "Diff Ex.Vsls";
        $scope.containerTypeBillingList.push(data);
    }
    
    $scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);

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
            pricingremarks:'',
            tremarks:''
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
                    }).on('selectivity-selected', function(obj) {
                        if (obj != '' && obj != undefined) {
                            var obj = $filter('filter')($scope.sectorList, {
                                id :  obj.id
                            },true);
                            
                            if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                $('#servicecompany0' + ser).attr('disabled', false);      
                                $('#servicecompany0' + ser).prop('checked', true);
                            }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                $('#servicecompany0' + ser).attr('disabled', true); 
                                $('#servicecompany0' + ser).prop('checked', false);
                            }
                        }
                    });
                    $('#service1' + ser).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        if (obj != '' && obj != undefined) {
                            var obj = $filter('filter')($scope.sectorList, {
                                id :  obj.id
                            },true);
                            
                            if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                                $('#servicecompany1' + ser).attr('disabled', false);      
                                $('#servicecompany1' + ser).prop('checked', true);
                            }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                                $('#servicecompany1' + ser).attr('disabled', true);     
                                $('#servicecompany1' + ser).prop('checked', false);
                            }
                        }
                    });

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
            }).on('selectivity-selected', function(obj) {
                debugger;
                if (obj != '' && obj != undefined) {
                    var obj = $filter('filter')($scope.sectorList, {
                        id :  obj.id
                    },true);
                    
                    if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                        $('#servicecompany00').attr('disabled', false);             
                        $('#servicecompany00').prop('checked', true);
                    }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                        $('#servicecompany00').attr('disabled', true);  
                        $('#servicecompany00').prop('checked', false);
                    }
                }
            });
            $('#service10').selectivity({
                allowClear : true,
                items : $scope.sectorList,
                placeholder : '',
                showSearchInputInDropdown : false
            }).on('selectivity-selected', function(obj) {
                debugger;
                if (obj != '' && obj != undefined) {
                    var obj = $filter('filter')($scope.sectorList, {
                        id :  obj.id
                    },true);
                    
                    if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text==obj[0].baseCompany){                
                        $('#servicecompany10').attr('disabled', false);    
                        $('#servicecompany10').prop('checked', true);
                    }else if(obj!=undefined && obj.length>0 &&  $scope.companydetails.text!=obj[0].baseCompany){                
                        $('#servicecompany10').attr('disabled', true);     
                        $('#servicecompany10').prop('checked', false);
                    }
                }
            });
        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.slotList = datas.lQuotationBean;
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
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getPotPort').success(function(datas) {
            $scope.portpotList = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $scope.transQuot = {
            allinrate:false,
            isprivate:false,
            pcsInvoice : false,
            prmoc:false,
            tsJalAc:false,
            dataOfIssues : '',
            mlo : '',
            remarks : '',
            currencyCode:'',
            payerName : '',
            vessel : '',
            voyage : '',             
            quotationType : '',
            phcPayer:'',            
            thcuqrpayer:'',
            thcjeapayer:'',
            teus:0,
            projVolume:0,
            files:[],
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
                pricingremarks:'',
                    tremarks:''     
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
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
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
            contextMenu : false,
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
                    console.log($("#" + handsontable + "" + index).handsontable('getData'));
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
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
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
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                    }
                    if(columnHeader !=  "nilvalues"){
                        console.log($("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7));
                        var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                        if(nilvaludata  ==  "NIL"){

                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                            $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                        
                        }
                    }
                    
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if ($scope.disabled != '' && $scope.disabled != null && $scope.disabled != undefined && $scope.disabled != 'null' && $scope.disabled==true) {
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }
            /*cells : function(r, c, prop) {
                var cellProperties = {};
                // var row= 2;

                
                 * var len = $scope.defaultdata.length;
                 * 
                 * for (var i = 0; i < len; i++) { if (r === i && c === 0)
                 * cellProperties.readOnly = true; }
                 
                return cellProperties;
            }*/

        });

    }
    
    $scope.checkTHCCharges=function(){
        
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
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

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
                 
                    
                 //   resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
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
                      nilvalues:''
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
            "nilvalues":''

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
            "nilvalues":''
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
        $location.path("/transhQuotList/list");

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
app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('transquottableCtrl', function($scope, $http, $filter, logger) {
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
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : ["NIL"],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : false,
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
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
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
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                    }
                    var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                    if(nilvaludata  ==  "NIL"){

                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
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
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

            secdata =angular.copy( $('#handson' + indx + '' + index).handsontable('getData'));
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

//                if (secdata[key] != undefined && secdata[key].Type != null) {
//                    temp[secdata[key].Type] = secdata[key];
//                    var value = first[secdata[key].Type];
//                    if (value == undefined)
//                        resultdata.push(secdata[key]);
//
//                }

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
            },true);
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
            },true);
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
            if ($scope.companydetails.text=='C0001' &&  ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||
                    $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                
                console.log(handsonjson);
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge"),handsonjson['handson' + idx + $scope.$index]);
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                        }

                    }

                });
                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0'  + $scope.$index]));

                }

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY' 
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
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), pol, "Loading"));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), pol, "Discharge"));

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/HK' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/TK')) {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });
            } else if($scope.companydetails.text!='C0001'){

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }
                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });
            
            }else {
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
            if(pol!='AEJE1' && pol!='AEJE2' && pol!='AEJE3'){
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                    if (potList.pot == newValue) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }

            });
            }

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
            if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||
                    $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                
           
                
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$index]));

                }

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY' 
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
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'+ incre + $scope.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson' + length + $scope.$index]));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson' + length + $scope.$index]));

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment ==  'FI/HK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment ==  'FI/TK')) {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +  idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' +idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + + incre + $scope.$index]));
                        }
                    }

                });
            }else if($scope.companydetails.text!='C0001'){

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +  idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' +idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + + incre + $scope.$index]));
                        }
                    }

                });
            
            }
            else {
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
            if(fpod!='AEJE1' && fpod!='AEJE2' && fpod!='AEJE3'){
          
            angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {
                if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                    if (potList.pot == newValue) {
                        $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }

            });
            
            }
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
            if ($scope.companydetails.text=='C0001' &&  ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/FO' ||
                    $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/TK' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'TK/FO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'CY/HK') && pol != '') {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$index].pol = '';
                        return false;
                    }

                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$index]));
                    $("#handson0" + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$index]));

                }

            } else if ($scope.companydetails.text=='C0001' &&  ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/CY'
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
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$index]));
                        } else {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$index]));
                        }
                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$index].fpod = '';
                    return false;
                }

                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson'  + length + $scope.$index]));
                $("#handson" + length + $scope.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson'  + length + $scope.$index]));

            } else if ($scope.companydetails.text=='C0001' &&  ($scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'HK/FO' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/HK' ||  $scope.transQuot.chargesDetails[$scope.$index].termsofshipment == 'FI/TK')) {
                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson'  + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$index]));
                        }
                    }

                });
            }else if($scope.companydetails.text!='C0001'){

                angular.forEach($scope.transQuot.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading",handsonjson['handson'  + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$index]));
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

    $scope.addHandsoncyfoficy = function(data, port, Type,previousdata) {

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
        var newdate = {};
        if(value.includes('T/S THC JEBEL ALI',0)){
            var jeacheck = [];
            angular.forEach(previousdata, function(row, index) {
                if (row.Type != null) {
                    if (row.Type.includes('T/S THC JEBEL ALI',0) && row.Type.includes(typeval,0)) {
                        jeacheck.push(row);
                    }
                } 
            });

            if(jeacheck!=undefined && jeacheck.length!=undefined && jeacheck.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :jeacheck[0].M20,
                        "M40" :jeacheck[0].M40,
                        "M45" :jeacheck[0].M45,
                        "D20" :jeacheck[0].D20,
                        "D40" :jeacheck[0].D40,
                        "D45" :jeacheck[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }else{
                newdate = {
                        "Type" : value + typeval,
                        "M20" : 0.00,
                        "M40" : 0.00,
                        "M45" : 0.00,
                        "D20" : 0.00,
                        "D40" : 0.00,
                        "D45" : 0.00,
                     //   "nilvalues":'',

                    } 
            }
        }else{
            newdate = {
                    "Type" : value + typeval,
                    "M20" : 0.00,
                    "M40" : 0.00,
                    "M45" : 0.00,
                    "D20" : 0.00,
                    "D40" : 0.00,
                    "D45" : 0.00,
                    //"nilvalues":''
                }            
        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            },true);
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
    $scope.addHandsonchange = function(data, port, Type,previousdata) {

      
        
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
                //"nilvalues":''
            }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            },true);
            if(filtereslab!=undefined && filtereslab.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :filtereslab[0].M20,
                        "M40" :filtereslab[0].M40,
                        "M45" :filtereslab[0].M45,
                        "D20" :filtereslab[0].D20,
                        "D40" :filtereslab[0].D40,
                        "D45" :filtereslab[0].D45,
                      //  "nilvalues":filtereslab[0].nilvalues
                    }
            }
           

        }
       

        if (Type == 'Loading' && $scope.transQuot.tsJalAc==false) {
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
    
    
    

    $scope.checkdataexist = function(port, value) {
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        },true);

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
});








app.controller('transQuottablepotCtrl', function($scope, $http, $filter, logger) {

    $scope.$watch('transQuot.chargesDetails[trIndex].potList[portIndex].pot', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pol = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol;
            var fpod = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod;
            if(newValue !='AEJE1' && newValue !='AEJE2' && newValue !='AEJE3'){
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
            }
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
            if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/FO'  ||
                    $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/TK'  || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'TK/FO'  || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'CY/HK') && pol != '') {
                var polength = $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList.length - 1;
                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    var idex = idx + 1;
                    if (potList.pot != '') {
                        if (!$scope.potportCheck(potList.pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'  + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson'  + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'  +  idx + $scope.$parent.$parent.$index]));
                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson'  + incre + $scope.$parent.$parent.$index]));
                        }

                    }

                });

                if (pol != '' && pol != null && pol != 'null') {

                    if (!$scope.portCheck(pol, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol)) {
                        $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].pol = '';
                        return false;
                    }
                    $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Loading",handsonjson['handson0' + $scope.$parent.$parent.$index]));
                    $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol, "Discharge",handsonjson['handson0' + $scope.$parent.$parent.$index]));

                }

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/CY' 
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
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' +idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' +idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson'+ idx + $scope.$parent.$parent.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
                        }

                    }

                });

                if (!$scope.portCheck(fpod, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod)) {
                    $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].fpod = '';
                    return false;
                }

                $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Loading",handsonjson['handson' + length + $scope.$parent.$parent.$index]));
                $("#handson" + length + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsoncyfoficy($("#handson" + length + $scope.$parent.$parent.$index).handsontable("getData"), fpod, "Discharge",handsonjson['handson' + length + $scope.$parent.$parent.$index]));

            } else if ($scope.companydetails.text=='C0001' && ($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FIFO' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'HK/FO' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/HK' || $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].termsofshipment == 'FI/TK')) {

                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));

                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
                        }
                    }

                });
            }else if($scope.companydetails.text!='C0001'){


                angular.forEach($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot, $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.transQuot.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge",handsonjson['handson' + idx + $scope.$parent.$parent.$index]));

                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading",handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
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
        },true);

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
    $scope.addHandsonchange = function(data, port, Type,previousdata) {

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
        
        var newdate = {};
        if(value.includes('T/S THC JEBEL ALI',0)){
            var jeacheck = [];
            angular.forEach(previousdata, function(row, index) {
                if (row.Type != null) {
                    if (row.Type.includes('T/S THC JEBEL ALI',0) && row.Type.includes(typeval,0)) {
                        jeacheck.push(row);
                    }
                } 
            });
//            var jeacheck = $filter('filter')(previousdata, {
//                Type .includes('T/S THC JEBEL ALI TERMINAL',0) 
//            },true);
            if(jeacheck!=undefined && jeacheck.length!=undefined && jeacheck.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :jeacheck[0].M20,
                        "M40" :jeacheck[0].M40,
                        "M45" :jeacheck[0].M45,
                        "D20" :jeacheck[0].D20,
                        "D40" :jeacheck[0].D40,
                        "D45" :jeacheck[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }else{
                newdate = {
                        "Type" : value + typeval,
                        "M20" : 0.00,
                        "M40" : 0.00,
                        "M45" : 0.00,
                        "D20" : 0.00,
                        "D40" : 0.00,
                        "D45" : 0.00,
                     //   "nilvalues":'',

                    } 
            }
        }else{
            newdate = {
                    "Type" : value + typeval,
                    "M20" : 0.00,
                    "M40" : 0.00,
                    "M45" : 0.00,
                    "D20" : 0.00,
                    "D40" : 0.00,
                    "D45" : 0.00,
                 //   "nilvalues":'',

                }    
        }
        
        
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            },true);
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
        if (Type == 'Loading' && $scope.transQuot.tsJalAc==false) {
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

    $scope.addHandsoncyfoficy = function(data, port, Type,previousdata) {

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

        var newdate = {};
        if(value.includes('T/S THC JEBEL ALI',0)){
            var jeacheck = [];
            angular.forEach(previousdata, function(row, index) {
                if (row.Type != null) {
                    if (row.Type.includes('T/S THC JEBEL ALI',0) && row.Type.includes(typeval,0)) {
                        jeacheck.push(row);
                    }
                } 
            });

            if(jeacheck!=undefined && jeacheck.length!=undefined && jeacheck.length!=0){
                newdate = {
                        "Type" : value + typeval,
                        "M20" :jeacheck[0].M20,
                        "M40" :jeacheck[0].M40,
                        "M45" :jeacheck[0].M45,
                        "D20" :jeacheck[0].D20,
                        "D40" :jeacheck[0].D40,
                        "D45" :jeacheck[0].D45,
                       // "nilvalues":filtereslab[0].nilvalues
                    }
            }else{
                newdate = {
                        "Type" : value + typeval,
                        "M20" : 0.00,
                        "M40" : 0.00,
                        "M45" : 0.00,
                        "D20" : 0.00,
                        "D40" : 0.00,
                        "D45" : 0.00,
                     //   "nilvalues":'',

                    } 
            }
        }else{
            newdate = {
                    "Type" : value + typeval,
                    "M20" : 0.00,
                    "M40" : 0.00,
                    "M45" : 0.00,
                    "D20" : 0.00,
                    "D40" : 0.00,
                    "D45" : 0.00,
                   // "nilvalues":''
                }            
        }
        
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            },true);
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
            },true);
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
            },true);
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
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
           var indx = sindx + 1;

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
                    if (value == undefined && vlWhl == undefined )
                        resultdata.push(secdata[key]);
                        valueWhole[secdata[key].Type] = secdata[key];

                }

//                if (secdata[key] != undefined && secdata[key].Type != null) {
//                    temp[secdata[key].Type] = secdata[key];
//                    var value = first[secdata[key].Type];
//                    if (value == undefined)
//                        resultdata.push(secdata[key]);
//
//                }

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