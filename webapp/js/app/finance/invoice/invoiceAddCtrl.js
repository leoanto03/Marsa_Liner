'use strict';
app.controller('invoiceAddController', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService,
        $state,sharedProperties,$window,DateService, $controller) {
    
    
    $scope.vesselData = {
            company : '',
            companyCode : '', 
            invoicedate : '',
            validinvoicedate:'',
            year : '',
            port: '',
            portid: '',
            slot: '',
            mlo: '',
            blno: '',
            vesselid: '',
            voyageNo: '',
            service: '',
            activity: '',
            quotationid:'',
            quotation: '',
            polgen: '',
            podgen: '',
            potgen: '',
            mlotxt: '',
            payer: '',
            currency: '',
            remarks: '',
            reason: '',
            validtill: '',
            exchangerate: ''
            
    };
$scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    
    if(window.localStorage.getItem('invoice')==$scope.currentURL){
        alert('window ' + $scope.currentURL + ' is already opened');
        //window.focus();
        //window.open($rootScope.currentURL,'_self').close();
        setTimeout(window.close(),5000);
    }else{
        window.localStorage.setItem('invoice', $scope.currentURL);
       
    }
    $(window).unload(function(){
        localStorage.removeItem('invoice');
        });
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth()+1;

    var yyyy = today.getFullYear();
    if(dd<10){
        dd='0'+dd
    } 
    if(mm<10){
        mm='0'+mm
    } 
    var today = dd+'/'+mm+'/'+yyyy;
    $scope.vesselData.invoicedate = today;
    
    
    $('.datetimepick').datetimepicker({
        format: 'DD/MM/YYYY', 
    });
    
    $scope.IsVisible = false;
    $scope.show = function() {
            if($scope.vesselData.company == "" || $scope.vesselData.company == null){
                logger.logError("Please select the Company");
            }
            else if($scope.vesselData.voyageNo == "" || $scope.vesselData.voyageNo == null){
                logger.logError("Please select the Vessel");
            }
            else if($scope.vesselData.voyageNo == "" || $scope.vesselData.voyageNo == null){
                logger.logError("Please select the Voyage");
            }
            else{
            if($scope.vesselData.blno==""){
                logger.logError("Please select the BL NO.");
            }else{
                $scope.onChangeBlNo($scope.vesselData.blno);
                if($scope.vesselData.quotation== "" || $scope.vesselData.quotation==null){
                    $scope.IsVisible = false;
                }else{
                   $scope.onChangequoNo($scope.vesselData.quotation,$scope.vesselData.blno,$scope.vesselData.slot);
                   $scope.getTabValue($scope.vesselData.quotation,$scope.vesselData.blno,$scope.vesselData.polgen,$scope.vesselData.podgen);
                   $scope.vesselData.invoicedate = document.getElementById('invoiceDate').value;
                   $scope.IsVisible = $scope.IsVisible ? false : true;
                }
            }
        }
    };
    
    $scope.save = function(){
        if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
            var validDate = document.getElementById('invoiceDate').value;
            $scope.vesselData.validinvoicedate =DateService.getDateInDDMMYYYY(validDate);
            $scope.vesselData.year = DateService.getyear(validDate);
            $scope.vesselData.reason = document.getElementById('reason').value;
    
            var saveInvcData = {
                    'companyName' : $scope.vesselData.company,
                    'companyCode' : $scope.vesselData.companyCode,
                    'validInvcDate' : $scope.vesselData.validinvoicedate,
                    'year' : $scope.vesselData.year,
                    'vesselid' : $scope.vesselData.vesselid,
                    'voyageCode' : $scope.vesselData.voyageNo,
                    'service' : $scope.vesselData.service,
                    'activity' : $scope.vesselData.activity,
                    'polPort' : $scope.vesselData.port,
                    'slotId' : $scope.vesselData.slot,
                    'customerMlo' : $scope.vesselData.mlo,
                    'blno' : $scope.vesselData.blno,
                    'pol' : $scope.vesselData.polgen,
                    'pod' : $scope.vesselData.podgen,
                    'pot' : $scope.vesselData.potgen,
                    'quotationNo' : $scope.vesselData.quotation,
                    'validTill' : $scope.vesselData.validtill,
                    'mloCode' : $scope.vesselData.mlotxt,
                    'payerCode' : $scope.vesselData.payer,
                    'currency' : $scope.vesselData.currency,
                    'exchangeRate' : $scope.vesselData.exchangerate,
                    'remarks' : $scope.vesselData.remarks,
                    'reason' : $scope.vesselData.reason
                    
            };
            console.log(saveInvcData);
            $http.post('app/invoice/saveInvoice',saveInvcData).success(function(savResult) {
                console.log(savResult);
                
                if(savResult.success == true || savResult.success == "true") {
                    logger.logSuccess(savResult.message);
                    $location.path('/invoice/invoiceview');
                } else {
                    logger.logError(savResult.message);
                }
                
            }).error(function(data) {
                logger.logError("Error Not Saved!");
            });
        }
    }
    
    $scope.cancel = function() {
        $location.path("/invoice/invoiceview");
    };
    
    $scope.reset = function(){

        if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
            $scope.IsVisible = $scope.IsVisible ? false : true;
            document.getElementById('invoiceDate').disabled = false;
            $scope.vesselData.exchangerate = '';
            $scope.vesselData.mlotxt = '';
            $scope.vesselData.payer = '';
            $scope.vesselData.currency = '';
            $scope.vesselData.validtill = '';
            $scope.vesselData.remarks = '';
            document.getElementById('reason').value = '';
            window.scrollTo(0,0);
            }
    }
    
    $scope.companyObj = {};
    $scope.portObj = {};
    $scope.quotationObj = {};
    $scope.vesselList = [];
    $scope.voyageList= [];
    $scope.sectorList = [];
    $scope.activityList = [];
    $scope.slotList =[];
    $scope.polList = [];
    $scope.podList = [];
    $scope.mloList = [];
    $scope.blnoList = [];
    $scope.chgBlList = [];
    $scope.quotationList = [];
    $scope.chgQuoNoList = [];
    $scope.companyList = [];
    $scope.tableCollection = [];
    $scope.tableRowColl = [];
    
    $scope.getDropdownvalue = function() {

        $http.get('app/invoice/getCompany').success(function(comNam){
           $scope.companyList = comNam.company;
         });
        $scope.$watch('vesselData.companyCode', function(newValue, oldValue) {
            
            if(newValue != ''){
                $scope.vesselData.company = $scope.companyObj.text;
                if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
                $scope.IsVisible = $scope.IsVisible ? false : true;
                document.getElementById('invoiceDate').disabled = false;
                $scope.vesselData.exchangerate = '';
                $scope.vesselData.mlotxt = '';
                $scope.vesselData.payer = '';
                $scope.vesselData.currency = '';
                $scope.vesselData.validtill = '';
                $scope.vesselData.remarks = '';
                document.getElementById('reason').value = '';
                window.scrollTo(0,0);
                }
            }
            
        });
        
        
        $http.get('app/invoice/getVessel').success(function(vslList) {
            $scope.vesselList = vslList.vesselname;
           });
       $scope.$watch('vesselData.vesselid', function(newValue, oldValue) {
           $scope.vesselData.voyageNo = '';
           $scope.vesselData.service = '';
           $scope.vesselData.activity = '';
           $scope.vesselData.portid = '';
           $scope.vesselData.slot = '';
           $scope.vesselData.mlo = '';
           $scope.vesselData.blno = '';
           $scope.voyageList= [];
           $scope.sectorList = [];
           $scope.polList = [];
           $scope.slotList = [];
           $scope.mloList = [];
           $scope.blnoList = [];
         if(newValue != ''){
             $scope.onChangeVessel($scope.vesselData.vesselid);

             if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
                 $scope.IsVisible = $scope.IsVisible ? false : true;
                 document.getElementById('invoiceDate').disabled = false;

                 $scope.vesselData.exchangerate = '';
                 $scope.vesselData.mlotxt = '';
                 $scope.vesselData.payer = '';
                 $scope.vesselData.currency = '';
                 $scope.vesselData.validtill = '';
                 $scope.vesselData.remarks = '';
                 document.getElementById('reason').value = '';
                 window.scrollTo(0,0);
             }

             
         }
       });
       
        
        $http.get('app/invoice/getTableHeading').success(function(headCon){
            $scope.tableRowColl = headCon;
          }).error(function(comNam) {
          });
        };
        
    $scope.onChangeVessel = function(vesselid) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselid).success(function(voyLt) {
             $scope.voyageList = voyLt;
         });
    }  
    $scope.$watch('vesselData.voyageNo', function(newValue, oldValue) {
        $scope.vesselData.service = '';
        $scope.vesselData.activity = '';
        $scope.vesselData.portid = '';
        $scope.vesselData.slot = '';
        $scope.vesselData.mlo = '';
        $scope.vesselData.blno = '';
        $scope.polList = [];
        $scope.slotList = [];
        $scope.mloList = [];
        $scope.blnoList = [];
      if(newValue != ''){
          $scope.onChangeVoyage($scope.vesselData.voyageNo);
          if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
              $scope.IsVisible = $scope.IsVisible ? false : true;
              document.getElementById('invoiceDate').disabled = false;
              $scope.vesselData.exchangerate = '';
              $scope.vesselData.mlotxt = '';
              $scope.vesselData.payer = '';
              $scope.vesselData.currency = '';
              $scope.vesselData.validtill = '';
              $scope.vesselData.remarks = '';
              document.getElementById('reason').value = '';
              window.scrollTo(0,0);
          }
      }
    });
        
        $scope.onChangeVoyage = function(voyageNo) {
            $http.post('app/invoice/getVoyageService', voyageNo).success(function(data) {
                 $scope.vesselData.service = data.sectorName[0].text;
                 $scope.vesselData.activity = data.activityName[0].text;
                 $scope.fetchPortList(voyageNo);
                 $scope.fetchSlotList(voyageNo);
                 $scope.fetchMloList(voyageNo);
                 $scope.fetchBlnoList(voyageNo);
               });
        };
        
        
   $scope.fetchPortList = function(voyageNo){
      $http.post('app/invoice/getPort',voyageNo).success(function(ptList) {
          $scope.polList = ptList.port;
      });
   }
   
   $scope.$watch('vesselData.portid', function(newValue, oldValue) {
       $scope.vesselData.slot = '';
       $scope.vesselData.mlo = '';
       $scope.vesselData.blno = '';
       $scope.slotList = [];
       $scope.mloList = [];
       $scope.blnoList = [];
     if(newValue != ''){
         var port = $scope.portObj.text;
         var portSplit = port.split(' -');
         $scope.vesselData.port = portSplit[0];
         $scope.fetchSlotList($scope.vesselData.voyageNo, $scope.vesselData.port);
         $scope.fetchMloList($scope.vesselData.voyageNo, $scope.vesselData.port, $scope.vesselData.slot);
         $scope.fetchBlnoList($scope.vesselData.voyageNo, $scope.vesselData.port, $scope.vesselData.slot, $scope.vesselData.mlo);
         if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
             $scope.IsVisible = $scope.IsVisible ? false : true;
             document.getElementById('invoiceDate').disabled = false;
             $scope.vesselData.exchangerate = '';
             $scope.vesselData.mlotxt = '';
             $scope.vesselData.payer = '';
             $scope.vesselData.currency = '';
             $scope.vesselData.validtill = '';
             $scope.vesselData.remarks = '';
             document.getElementById('reason').value = '';
             window.scrollTo(0,0);
         }
     }
   });
   
   
      $scope.fetchSlotList = function(voyageNo, port){
        var slotUrl='app/invoice/getSlot?voyageNo='+ voyageNo +'&port='+$scope.vesselData.port;
      $http.post(slotUrl).success(function(slList) {
          $scope.slotList = slList.slotAc;
       });
      }
      $scope.$watch('vesselData.slot', function(newValue, oldValue) {
          $scope.vesselData.mlo = '';
          $scope.vesselData.blno = '';
          $scope.mloList = [];
          $scope.blnoList = [];
        if(newValue != ''){
            $scope.fetchMloList($scope.vesselData.voyageNo, $scope.vesselData.port, $scope.vesselData.slot);
            $scope.fetchBlnoList($scope.vesselData.voyageNo, $scope.vesselData.port, $scope.vesselData.slot, $scope.vesselData.mlo);
            if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
                $scope.IsVisible = $scope.IsVisible ? false : true;
                document.getElementById('invoiceDate').disabled = false;
                $scope.vesselData.exchangerate = '';
                $scope.vesselData.mlotxt = '';
                $scope.vesselData.payer = '';
                $scope.vesselData.currency = '';
                $scope.vesselData.validtill = '';
                $scope.vesselData.remarks = '';
                document.getElementById('reason').value = '';
                window.scrollTo(0,0);
            }
        }
      });
      
      
      $scope.fetchMloList = function(voyageNo, port, slot){
          var MloUrl='app/invoice/getMlo?voyageNo='+ voyageNo +'&port='+$scope.vesselData.port+'&slot='+$scope.vesselData.slot;
      $http.post(MloUrl).success(function(mList) {
            $scope.mloList = mList.mloName;
         });   
      }
      $scope.$watch('vesselData.mlo', function(newValue, oldValue) {
          $scope.vesselData.blno = '';
          $scope.blnoList = [];
        if(newValue != ''){
            $scope.fetchBlnoList($scope.vesselData.voyageNo, $scope.vesselData.port, $scope.vesselData.slot, $scope.vesselData.mlo);
            if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
                $scope.IsVisible = $scope.IsVisible ? false : true;
                document.getElementById('invoiceDate').disabled = false;
                $scope.vesselData.exchangerate = '';
                $scope.vesselData.mlotxt = '';
                $scope.vesselData.payer = '';
                $scope.vesselData.currency = '';
                $scope.vesselData.validtill = '';
                $scope.vesselData.remarks = '';
                document.getElementById('reason').value = '';
                window.scrollTo(0,0);
             }
        }
      });
      
      
      $scope.fetchBlnoList = function(voyageNo, port, slot, mlo){
          var blnoUrl='app/invoice/getBlno?voyageNo='+ voyageNo +'&port='+$scope.vesselData.port+'&slot='+$scope.vesselData.slot+'&mlo='+$scope.vesselData.mlo;
      $http.post(blnoUrl).success(function(bList) {
            $scope.blnoList = bList.blNo;
            $scope.vesselData.exchangerate='';
         });
    }
      $scope.$watch('vesselData.blno', function(newValue, oldValue) {
          $scope.vesselData.quotation = '';
        if(newValue != ''){
            $scope.onChangeBl($scope.vesselData.blno);
            if(document.getElementById('exchangerate').value!=null && document.getElementById('exchangerate').value!=""){
                $scope.IsVisible = $scope.IsVisible ? false : true;
                document.getElementById('invoiceDate').disabled = false;
                $scope.vesselData.exchangerate = '';
                $scope.vesselData.mlotxt = '';
                $scope.vesselData.payer = '';
                $scope.vesselData.currency = '';
                $scope.vesselData.validtill = '';
                $scope.vesselData.remarks = '';
                document.getElementById('reason').value = '';
                window.scrollTo(0,0);
            }
        }
      });
      
      
           
           $scope.onChangeBl = function(blno) {
               $http.post('app/invoice/changeBlgetPort', blno).success(function(chgBl) {
                   $scope.chgBlList = chgBl;
                   $scope.vesselData.polgen = chgBl[0].pol;
                   $scope.vesselData.podgen = chgBl[0].pod;
                   $scope.vesselData.potgen = chgBl[0].pot;
               }).error(function(chgBl) {
               });
           };
           
           $scope.onChangeBlNo = function(blno) {
               $http.post('app/invoice/changeBlNogetPort', blno).success(function(chgBlNo) {
                   $scope.quotationList = chgBlNo.quotation;
                   if(chgBlNo.quotation.length==0){
                       document.getElementById('invoiceDate').disabled = false;
                       logger.logError("No quotation number for the selected BL NO, try again with another BL NO.");
                   }
                    if(chgBlNo.quotation.length==1){
                       $scope.vesselData.quotation = chgBlNo.quotation[0].id;
                       document.getElementById('invoiceDate').disabled=true;
                       $scope.IsVisible = true;
                   }else{
                       $scope.quotationList = chgBlNo.quotation;
                       $scope.vesselData.quotation =$scope.quotationList[0].id;
                       document.getElementById('invoiceDate').disabled=true;
                       $scope.IsVisible = true;
                   }
               }).error(function(chgBlNo) {
               });
           };
           $scope.$watch('vesselData.quotation', function(newValue, oldValue) {
               if(newValue != ''){
                       $scope.onChangequoNo($scope.vesselData.quotation,$scope.vesselData.blno,$scope.vesselData.slot);
                       $scope.getTabValue($scope.vesselData.quotation,$scope.vesselData.blno,$scope.vesselData.polgen,$scope.vesselData.podgen);
                   }
           });
   
           
           $scope.onChangequoNo = function(quotation, blno, slot) {
               var url='app/invoice/changeQuoNo?quotation=' +quotation + '&blno=' +blno + '&slot='+slot;
               $http.post(url).success(function(chgQuoNo) {
                   $scope.vesselData.validtill = chgQuoNo[0].validTill;
                   $scope.vesselData.mlotxt = chgQuoNo[2].mloNameQuo;
                   $scope.vesselData.payer = chgQuoNo[2].payerName;
                   $scope.vesselData.currency = chgQuoNo[2].currency;
                   $scope.vesselData.exchangerate=chgQuoNo[2].exchangeRate;
                   $scope.vesselData.remarks = chgQuoNo[2].remarks;
               }).error(function(chgQuoNo) {
               });
           
           };

       $scope.getTabValue = function(quotation, blno, pol, pod){
           var tabUrl='app/invoice/getTableValue?quotation=' +quotation + '&blno=' +blno + '&pol='+pol+ '&pod='+pod;
           $http.post(tabUrl).success(function(tabVal){
               $scope.tableCollection=tabVal;

         
           }).error(function(chgQuoNo) {
           });
       } 
       
    $scope.getDropdownvalue();
    $scope.algorithmView = function(){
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

app.service("DateService",function($http,$q){
    
    this.getDateInDDMMYYYY=function convert(str) {
        var date = str.split('/');
        var datForChg = date[1]+"-"+date[0]+"-"+date[2];
        return datForChg;
    }
    this.getyear=function convert(str) {
        var date = str.split('/');
        var year = date[2];
        return year;
    }
});


    
