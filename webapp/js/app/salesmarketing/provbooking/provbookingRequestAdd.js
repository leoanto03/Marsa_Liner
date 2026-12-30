'use strict';
app.controller('provbookingAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $filter, 
        $modal, utilsService, sharedProperties, $state, provService, $controller,provbookingService,
        validationService, toaster, $timeout) {
  var bookingHandson;

    var bookingsplitteus = [];
    //Added for Chart
    $scope.data4 = [];
    var customerarray = [];
    
    $scope.slotArrayOnLoadList = [];

    var copycustomerarray = {
        customer : '',
        tues : '',
        weight : ''
    };

    var slotarray = [];
    var copyslotarray = {
        slot : '',
        tues : '',
        weight : ''
    };
    //Added for SSF 
    var ssfteus = 0;
    $scope.totals = 0;
    $scope.priorityList = [];
    $scope.allocationList = [];
    $scope.polList = [];
    $scope.hansonpayer = [];
    $scope.stackList = [];
    $scope.handsonpolvalue = [];
    $scope.hansonstackList = [];
    $scope.podListhands = [];
    $scope.polListhands = [];
    $scope.vesselcapacity = 0;
    $scope.initailweight = 0;
    $scope.slotallocteus = 0;
    $scope.slotallocweight = 0;
    $scope.slotallocpercentage = 0;
    $scope.slotutilteus = 0;
    $scope.slotutilweight = 0;
    $scope.slotutilpercentage = 0;
    $scope.onloadList = [];
    //Added for SSF    
    $scope.ssfallocteus = 0;
    $scope.ssfallocweight = 0;
    $scope.ssfallocpercentage = 0;
    $scope.ssfutilteus = 0;
    $scope.ssfutilweight = 0;
    $scope.ssfutilpercentage = 0;
    $scope.slotweightpercentage = 0;
    $scope.payerlist = [];
    $scope.totalallocation = 0;
    $scope.totalutilized = 0;
    $scope.mloList = [];
    $scope.validated = false;
    $scope.handson;
    $scope.robList=[];
    $scope.isRobView=false;
    $scope.podList = [];
    $scope.polList = [];
    $scope.polListVal = [];
    $scope.bookingRequest = {
        bookReqDt : '',
        mode : '',
        transhipmentType : '',
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        vesselCapacity : '',
        slotallocteus : 0,
        slotallocweight : 0,
        slotallocpercentage : 0,
        slotutilteus : 0,
        slotutilweight : 0,
        slotutilpercentage : 0,
        slotweightpercentage : 0,
        totalallocation : 0,
        totalutilized : 0,
        moves : 0,
        tm20 : 0,
        tm40 : 0,
        tm45 : 0,
        td20 : 0,
        td40 : 0,
        td45 : 0,
        tr20 : 0,
        tr40 : 0,
        toog20 : 0,
        toog40 : 0,
        toogsl :0,
        tri20: 0,
        tri40 : 0,
        tmh40 :0,
        tdh40 : 0,
        trh40 : 0,
        tdi20 : 0,
        tdi40 : 0,
        tmi20 : 0,
        tmi40 : 0,
        tflexi20 :0,
        tflexi40 :0,
        tim51_20 : 0,
        tim51_40 : 0,
        provBookingReqId:null,
        isEdit : false
    };
    $scope.polBasedLoad =true;
    $("#pol").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        onDropdownHide: function (event) {
            $timeout(function(){
                $scope.polBasedLoad=false;
              },2);
            
        }
      });
    
    $("#pod").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
      });
    $(".multiselect").addClass("width_100 input-sm line-height-5");
    
    
    $scope.loadSubmitData=function(){
        $('.LoadingIndicator').show();
        if(bookingHandson !=undefined ){
            bookingHandson.loadData([]);
        }
        polList();
    };
    
    // for validation
    $rootScope.isEdit = false;
    $scope.validate = function(bookingRequestForm, bookingRequest,isConform) {
        $scope.pol = '';
        $scope.pod = '';
        var errorObj = {};
        var errorMsg = "Same Values repeated for the columns Customer, POL, POD, FPOD, Stack, Slot, SubSlot, Invoice To, Shipment, Special.";
      //  provbookingService.loadUnFilteredList(bookingHandson,$filter);
        $timeout(function() {
        var errorKey = provbookingService.getHandsonTotalValidation(bookingHandson,$filter);
        errorObj[errorKey.join()] = errorMsg;
        if(!isConform){
           if(errorKey.length != 0){
             logger.logError('Please correct the errors'+ logger.getErrorHtml(errorObj));
           }
            if (!$rootScope.isEdit) {
                $scope.saveBooking(bookingRequestForm, bookingRequest,isConform);
            } else {
                $scope.updateBooking(bookingRequestForm, bookingRequest,isConform);
            }
       }
        else if(isConform){
            if(errorKey.length != 0){
                logger.logError('Please correct the errors'+ logger.getErrorHtml(errorObj));
              }
            else{
                if (!$rootScope.isEdit) {
                    $scope.saveBooking(bookingRequestForm, bookingRequest,isConform);
                } else {
                    $scope.updateBooking(bookingRequestForm, bookingRequest,isConform);
                } 
            }
        } 
        },1000);
    };

    $scope.bookingRequest.mode = "A";
    $scope.bookingRequest.transhipmentType = 'BOOKING';

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; //January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }

    var today = dd + '/' + mm + '/' + yyyy;

    $scope.bookingRequest.bookReqDt = today;

    $scope.cancel = function() {
        $state.go('app.salesmarketing.provbookingrequest.list');
    };

    $scope.getDropdownvalue = function() {
        $http.get('prov/booking/request/dropdownLists?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.slotList = data.slotList;
            $scope.subSlotList = data.subSlotList;
            $scope.mloList = data.mloList;
            $scope.fpodList = data.fpodList;
            $scope.vesselList = data.vesselList;
            $scope.stackList = data.stackList;
            $scope.hansonstack = [];
            $scope.hansonslot = [];
            $scope.hansonfpod = [];
            $scope.hansonSubslot=[];
            angular.forEach(data.slotList, function(value, key) {
                $scope.hansonslot.push(value.slotShortName);
            });
            angular.forEach(data.subSlotList, function(value, key) {
                $scope.hansonSubslot.push(value.slotShortName);
            });
            $scope.hansonslotList = $scope.hansonslot;
            $scope.hansonsubslotList = $scope.hansonSubslot;

            angular.forEach(data.fpod, function(value, key) {
                $scope.hansonfpod.push(value.id);

            });
            angular.forEach(data.stackList, function(value, key) {
                $scope.hansonstack.push(value.stackCode);
            });
            $scope.hansonfpodList = angular.copy($scope.hansonfpod);
            $scope.defaultvesselList = angular.copy($scope.vesselList);
            $scope.defaultvoyageList = angular.copy($scope.voyageList);
            $scope.hansonstackList = $scope.hansonstack;
            handson();
            $timeout(function() {
                $scope.editValues();
            },1000);
        });

     };
    $scope.getDropdownvalue();


    //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        //boookingHandson.destroy();
        $http.get('app/commonUtility/voyageSectorList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.robList=[];
            $scope.isRobView=false;
        });
    };
    
    $scope.$watch('bookingRequest.vesselId', function(newValue, oldValue) {
        if(bookingHandson!=undefined)
        {
            $scope.disableEventsPol();
        }
        if (newValue != '' && newValue != undefined) {
            if(bookingHandson!=undefined){
                bookingHandson.loadData([]);
            }
            $scope.onChangeVessel($scope.bookingRequest.vesselId);
        } else {
            $scope.voyageNo = '';
            $scope.bookingRequest.voyageNo = '';
        }
    });
    //on change of voyage
    $scope.$watch('bookingRequest.voyageNo', function(newValue, oldValue) {
        if(bookingHandson!=undefined)
        {
            bookingHandson.loadData([]);
            $scope.disableEventsPol();
        }
        if (newValue != '' && newValue != undefined) {
            $scope.isRobView = false;
            $scope.robList = [];
            $scope.getVoyageDropDownList();
            var selectedItem = $filter('filter')($scope.voyageList, { id: $scope.bookingRequest.voyageNo }, true)[0];
            $scope.bookingRequest.sectorId = selectedItem.sectorId;
            $scope.sectorDropDownList();
        } else {
            $scope.bookingRequest.sectorId = ''
            $scope.sectorList = [];

        }
    });
    
    $scope.disableEventsPol=function(){
        $('#pol').multiselect('deselectAll', false);
        $('#pol').multiselect('updateButtonText');
        $('#pod').multiselect('deselectAll', false);
        $('#pod').multiselect('updateButtonText');
        $scope.polBasedLoad =true;
    }
    
    $scope.$watch('slot', function(newValue, oldValue) {
        if (newValue != '' && bookingHandson !=undefined) {
            provbookingService.loadUnFilteredList(bookingHandson,$filter);
            provbookingService.filterSlotBased (bookingHandson,newValue,$filter);
        }else{
            $scope.pod = '';
            if(bookingHandson !=undefined && $scope.pol !=''){
                provbookingService.loadUnFilteredList(bookingHandson,$filter);
                provbookingService.filterSlotBased (bookingHandson,newValue,$filter);
            }else if(bookingHandson !=undefined){
                provbookingService.loadUnFilteredList(bookingHandson,$filter);    
            }
        }
    });
    
    function BookingFilter(vesselId, voyageId, pol,pod) {
        this.vesselId = vesselId;
        this.voyageId = voyageId;
        this.pol = pol;
        this.pod = pod;
    } 
    
    
    function polList() {
        if($scope.pol!=undefined && $scope.pol.length > 0){
            var polList = angular.copy($scope.pol);
            var podList=$scope.pod.length ;
            $scope.pod=podList == 0 ? [] : $scope.pod;
            var bookingFilter = new BookingFilter($scope.bookingRequest.vesselId,$scope.bookingRequest.voyageNo,$scope.pol,$scope.pod);
            $scope.bookResult = provbookingService.getPolBasedBookings(bookingFilter);
                $scope.bookResult.then(function(data) {
                    $('.LoadingIndicator').hide();
                    handson();
                    $scope.loadHandson();
                    $scope.getMoves($scope.bookingRequest.voyageNo, $scope.polListhands);
                    $scope.FetchPort();
                    $scope.onChangeVoyage(data);
                    provbookingService.initBookingTotalData(bookingHandson);
                  });
            }
        };
        
    $scope.getVoyageDropDownList = function(){
        $http.get('prov/booking/request/voyageBasedList?vesselId=' + $scope.bookingRequest.vesselId + '&voyageId=' + $scope.bookingRequest.voyageNo).success(function(data){
            if(data.robListView.bookingRequest !=undefined){
                if(data.robListView.bookingRequest.length == 0){
                    $scope.isRobView=false;
                }
            }
            $scope.robList = data.robListView.bookingRequest;
            $scope.podList = data.podList;
            $scope.hansonpod = [];
            angular.forEach(data.podList, function(value, key) {
                $scope.hansonpod.push(value.portCode);

            });
            $scope.podListhands = angular.copy($scope.hansonpod);
            $scope.podList = angular.copy($scope.hansonpod);

            $scope.polList = data.portList;
            $scope.polListVal = data.portList;
            $scope.hansonpol = [];
            angular.forEach(data.portList, function(value, key) {
                if(!value.isBooked)
                    $scope.hansonpol.push(value.portCode);
            });

            $scope.polListhands = angular.copy($scope.hansonpol);
            $scope.polList = angular.copy($scope.hansonpol);
     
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
            
        });
    };

   $scope.sectorDropDownList  = function(){

       var bookingDate = $scope.bookingRequest.bookReqDt;
       var dataObject = {
           bookingDate : bookingDate,
           vesselId : $scope.bookingRequest.vesselId,
           sectorId : $scope.bookingRequest.sectorId,
           voyage:$scope.bookingRequest.voyageNo
       };
        //Load priority ,vesselcapacity,weight values
       $http.post('prov/booking/request/sectorBasedList', dataObject).success(function(data) {
           $scope.priorityList = data.listBookingRequestBean;
           $scope.allocationList = data.allocationList;
           $scope.fetchAllocationEdit($scope.slotarray,$scope.allocationList);
           $scope.initailweight = data.weight;
           $scope.vesselcapacity = data.vesselCapacity;
           $scope.totalallocation = $scope.vesselcapacity;
           /*$scope.provSummaryList=data.provSummarylist;
           $scope.provSlotSummaryList=data.provSlotSummarylist;
           $scope.voyTotMT=data.voyTotMt;
           $scope.voyTotRf=data.voyTotRefer;
           $scope.voyTotIm=data.voyTotImco; */
       }).error(function(data) {
       });

   }
    $scope.getRobList =function(voyageNo){
        var obj={voyageNo :voyageNo};
        $http.post('prov/booking/request/robList', obj).success(function(data) {
            console.log(data)
            if(data.bookingRequest !=undefined){
            if(data.bookingRequest.length == 0){
                $scope.isRobView=false;
                }
            } 
            $scope.robList = data.bookingRequest;
        }).error(function(data) {
        });
    }
      $scope.viewRob =function(){
          if($scope.robList.length >0){
              $scope.isRobView=true;
          }else{
              $scope.isRobView=false;
          }
      }
    
    //getService  
    $scope.onChangeVoyage = function(data) {
       bookingHandson.loadData([]);
       
        for (var i = 0; i < 15; i++) {
            var json = provbookingService.getBookingJson();
                if(data.bookingRequest!=null &&  data.bookingRequest!=undefined){
                    data.bookingRequest.push(json);
                }else{
                    data.bookingRequest=[];
                    data.bookingRequest.push(json);
                }
                
            }
            $scope.onloadList =  data.bookingRequest; 
             bookingHandson.loadData($scope.onloadList);

      //calculation for the bottom table
      var rlen = bookingHandson.countRows();
      var a = 0, total = 0, weight = 0, w = 0 , toogsl=0;
      var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
      for (var i = 0;  i < rlen;  i++) {
          a = 0;
          w = 0;
          var oogsl = (bookingHandson.getDataAtRowProp( i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp( i, 'oogsl');

          

          var fulltotal = provbookingService.getFullTotal(bookingHandson,i);
        //  console.log(i+"totTues"+fulltotal);
          w = provbookingService.getRowWeight(bookingHandson,i);
          tw = provbookingService.getRowTotal20Weight(bookingHandson,i);
          fw = provbookingService.getRowTotal40Weight(bookingHandson,i);
          ld = provbookingService.getLoadingWeight(bookingHandson,i);
          md = provbookingService.getEmptyContainers(bookingHandson,i);
          cont = provbookingService.getContainer(bookingHandson,i); 
          
          
          total += fulltotal;
          weight += w;
          toogsl += oogsl;
          twenty += tw;
          fourty += fw;
          laden += ld;
          mdcont += md;
          totcont += cont;
          $scope.toogsl= toogsl;
        
          $scope.totals = total;
          $scope.weight = weight;
          $scope.twenty = twenty;
          $scope.fourty = fourty;
          $scope.laden = laden;
          $scope.mdcont = mdcont;
          $scope.totcont = totcont;
          $scope.bookingRequest.tm20 = getonavailbookTm20('m20');
//          console.log(" $scope.bookingRequest.tm20"+ $scope.bookingRequest.tm20);
          $scope.bookingRequest.tm40 = getonavailbookTm20('m40');
          $scope.bookingRequest.tm45 = getonavailbookTm20('m45');
          $scope.bookingRequest.td20 = getonavailbookTm20('d20');
          $scope.bookingRequest.td40 = getonavailbookTm20('d40');
          $scope.bookingRequest.td45 = getonavailbookTm20('d45');
          $scope.bookingRequest.tr20 = getonavailbookTm20('r20');
          $scope.bookingRequest.tr40 = getonavailbookTm20('r40');
          $scope.bookingRequest.toog20 = getonavailbookTm20('oog20');
          $scope.bookingRequest.toog40 = getonavailbookTm20('oog40');
          $scope.bookingRequest.tri20 = getonavailbookTm20('ri20');
          $scope.bookingRequest.tri40 = getonavailbookTm20('ri40');
          $scope.bookingRequest.tmh40 = getonavailbookTm20('mh40');
          $scope.bookingRequest.tdh40 = getonavailbookTm20('dh40');
          $scope.bookingRequest.trh40 = getonavailbookTm20('rh40');
          $scope.bookingRequest.tdi20 = getonavailbookTm20('di20');
          $scope.bookingRequest.tdi40 = getonavailbookTm20('di40');
          $scope.bookingRequest.tmi20 = getonavailbookTm20('mi20');
          $scope.bookingRequest.tmi40 = getonavailbookTm20('mi40');
          $scope.bookingRequest.tflexi20 = getonavailbookTm20('flexi20');
          $scope.bookingRequest.tflexi40 = getonavailbookTm20('flexi40');
          $scope.bookingRequest.tim51_20 = getonavailbookTm20('im51_20');
          $scope.bookingRequest.tim51_40 = getonavailbookTm20('im51_40');
          $scope.bookingRequest.toogsl = getonavailbookTm20('oogsl');
          
          bookingHandson.updateSettings({
              cells : function(row, col, prop) {
                  var cellProperties = {};
                  var rowObj = bookingHandson.getData()[row];
                  if(typeof rowObj !="undefined"){
                  var rowObj = bookingHandson.getData()[row];
                  if(typeof rowObj !="undefined"){
                      if (bookingHandson.getData()[row]['approvedBy'] === 'Y') {
                      cellProperties.readOnly = true;
                      }
                      }
                  } 
                  
                  return cellProperties;
              }
          })

          if ($scope.totals > 0) {
              $scope.totalutilized = $scope.totals;
              $scope.graphonLoad(bookingHandson, $scope.totals);
          } else {
              $scope.totalutilized = 0;
          }
          
          //calculation for addtion of total tues as we add values to the slot       
          if (bookingsplitteus.length == 0) {

              var jsonbookspl = {
                  slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                  total : fulltotal,
                  weight : w
              }
              bookingsplitteus.push(jsonbookspl);

          } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(i, 'slotShortName') != undefined) {

              var obj = [];
              obj = $filter('filter')(bookingsplitteus, {
                  slot : bookingHandson.getDataAtRowProp(i, 'slotShortName')
              });
              if (obj != undefined && obj.length > 0) {
                //have to analyse
                  var totalspli = fulltotal;
                  var weightspli = w;
                  var removearr = [];
                  removearr = bookingsplitteus.filter(function(el) {
                      return el.slot == bookingHandson.getDataAtRowProp(i, 'slotShortName');
                  });
                  
                  totalspli= removearr[0].total+totalspli             
                  weightspli= removearr[0].weight+weightspli
                  var jsonbookspl = {
                          slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                          total : totalspli,
                          weight : weightspli
                      }
                  removearr = bookingsplitteus.filter(function(el) {
                      return el.slot !== bookingHandson.getDataAtRowProp(i, 'slotShortName');
                  });
                  removearr.push(jsonbookspl);
                  bookingsplitteus = removearr;
              } 
              else 
              {
                  var jsonbookspl = {
                      slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                      total : fulltotal,
                      weight : w
                  }
                  bookingsplitteus.push(jsonbookspl);

              }
      }
   
      }
    // to get pol-pod split table at the bottom
      if(data.bookingRequest!=null &&  data.portsSplitInitialList!=undefined){
      $scope.slotheader = data.portsSplitInitialList.slotSet;
      $scope.slotReportList = data.portsSplitInitialList.resultList; 
     }
      $scope.slotarray = data.bookingRequest;
   
     function getonavailbookTm20(m20) {
          var sum = 0;
          angular.forEach(data.bookingRequest, function(dat, key) {
                  sum = sum + dat[m20];
          });
          return sum;
      }

    };

    //util calculation on load ....ie when we select voyage
    $scope.fetchAllocationEdit = function(slotarray, allocationList) {
        if(slotarray != undefined){

            for (var i = 0; i < slotarray.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    console.log("slotArray on load")
                    console.log($scope.allocationList);
                    if (value.slotCode == slotarray[i].slot) {
                        value.slotutilteus = slotarray[i].tues;
                        value.slotutilweight = slotarray[i].weight;

                        $scope.allocationList[key].slotutilteus = slotarray[i].totTues;
                        $scope.allocationList[key].slotutilweight = slotarray[i].weight;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotutilpercentage = 0;
                        }

                        //weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }
                        var graphTeus = slotarray[i].tues;
                    }

                });

            }
        }
    }

    $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
        var totalUtil = 0;
        for (var i = 0; i < bookingsplitteus.length; i++) {
            angular.forEach($scope.allocationList, function(value, key) {
                console.log(value.slotName);
                if (value.slotName == bookingsplitteus[i].slot) {
                    $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                    value.slotutilteus = bookingsplitteus[i].total;
                    $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;
                    totalUtil += value.slotutilteus;
                    var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        value.slotutilpercentage = newnumber + '%';
                    } else {
                        value.slotutilpercentage = 0;
                    }
                    //weight percentage
                    var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }
                    //
                }
                if (value.slotName == 'MARSALINER') {
                }
            });
            if ($scope.totals > 0) {
                $scope.totalutilized = $scope.totals;
            } else {
                $scope.totalutilized = 0;
            }
        }
    }
    $scope.graphonLoad = function(bookingHandson, graphTeus) {
        if(bookingHandson !=undefined && $scope.hansonpol !=undefined){
            var handsonData = bookingHandson.getData();
            var totalSum = [];
            for(var i=0;i<$scope.hansonpol.length;i++){
               /*Sum for pol Starts*/
                var polSum =0;  
                var polgroupSum =0;    
                var podSum = 0;
                var podgroupSum = 0;
                var selectedPolList = $filter('filter')(handsonData, { pol: $scope.hansonpol[i]}, true); 
                polSum = $scope.portTotalSum(selectedPolList);
               
                if(i!=0){
                    var subTotalList = [];
                     for(var k=0;k<i;k++){
                         var selectedList = $filter('filter')(handsonData, { pol: $scope.hansonpol[k]}, true);
                         for(var l=0;l<selectedList.length;l++){
                             polgroupSum += selectedList[l].totTues;
                          }
                } 
               }
             /*  sum for pol ends*/
                
                /* sum for pod starts*/ 
                var selectedPodList = $filter('filter')(handsonData, { pod: $scope.hansonpol[i]}, true);
                podSum =  $scope.portTotalSum(selectedPodList);
              if(i!=0){
                var subTotalList = [];
                 for(var n=0;n<i;n++){
                     var selectedList = $filter('filter')(handsonData, { pod: $scope.hansonpol[n]}, true);
                     for(var o=0;o<selectedList.length;o++){
                         podgroupSum += selectedList[o].totTues;
                      }
            } 
           }
            var polTotal = polSum +polgroupSum;
            var podTotal = podSum+podgroupSum;
            var total = 0;
            if(polTotal>0){
             total = polTotal-podTotal;
            }
                /*sum for pod ends*/
            totalSum.push(total);
            }
//            console.log(totalSum);
             if ($scope.vesselcapacity > 0) {
                 var unUtilizedCapacity = $scope.vesselcapacity - 567;
                 $('#container').highcharts({
                     chart : {
                         type : 'bar',
                         width : 500,
                     },
                     title : {
                         text : 'Vessel Allocation'
                     },
                     xAxis : {
                         categories : $scope.polListhands,
                         title: {
                             text: null
                         }
                     },
                     yAxis : {
                         min : 0,
                         title : {
                             text : 'Total vessel capacity consumption'
                         },
                         labels: {
                             overflow: 'justify'
                         },
                         max:unUtilizedCapacity
                     },
                     tooltip : {
                         shared : true
                     },
                     plotOptions : {
                         column : {
                             stacking : 'normal',
                             dataLabels : {
                                 enabled : true,
                                 color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                                 style : {
                                     textShadow : '0 0 3px black'
                                 }

                             }
                         },
                         series : {
                             color : 'green',
                             title: {
                                 text: null
                             }
                         }
                     },
                     series : [  {
                         data : totalSum
                     }]
                 });
             }
             } 

         }
         $scope.portTotalSum = function(portList){
             var polSum = 0;
             for(var i=0;i<portList.length;i++){
                 polSum += portList[i].totTues;
             }
             return polSum;
         }


    $scope.speedExp = /^[0-9]{1,10}$/;
    $scope.decimalRegExp = /^[1-9]\d*(\.\d+)?$/;
    function handson() {
        $scope.FetchPort = function() {
            var columnsval = provbookingService.getColumnProperties($scope.mloList,$scope.hansonstackList,$scope.polListhands,
                $scope.podListhands,$scope.hansonfpodList,$scope.hansonslotList,$scope.hansonsubslotList, $scope.speedExp,$scope.hansonpayer,
                stackValidator,$scope.decimalRegExp );

            bookingHandson.updateSettings({
                columns : columnsval
            });

            
        };

        $scope.getMoves = function(voyageNo, polListhands) {

            var portWithoutSeq = new Array();
            for ( var index in $scope.polListhands) {
                var value = $scope.polListhands[index].split('-');

                portWithoutSeq.push(value[1]);
            }
            $scope.MovesBean = {
                voyageNo : voyageNo,
                polListhands : portWithoutSeq,
                totalmoves : 0
            };

            $http.post('prov/booking/request/getMoves', $scope.MovesBean).success(function(datas) {

                if (datas.movescal[0] == undefined) {

                    $scope.MovesBean.totalMoves = 0;

                } else {
                    $scope.MovesBean.totalMoves = datas.movescal[0].TOTALMOVES;
                }
                $scope.bookingRequest.moves = 2 * ($scope.MovesBean.totalMoves);

            });
        };
        
        var handsonStackList = angular.copy($scope.hansonstackList);
       var stackValidator = function (value, callback) {
            setTimeout(function(){
                var stack = [];
                if (value.indexOf(',') > -1) {
                    stack = value.split(',')
                }
                else{
                    stack.push(value);
                }
                var result=  provbookingService.checkValidStack(stack,handsonStackList)
                callback(result);
            }, 10);
          };
          
        $scope.loadHandson = function(){
        var myData = [];
        //values what we select gets set in thi
        for (var i = 0; i < 15; i++) {
            var json = provbookingService.getBookingJson();
            myData.push(json);
        }
       
        var container = document.getElementById('bookingRequestHandson'), save = $('save');
       console.log(myData)
        bookingHandson = new Handsontable(container, {
            data : myData,
            fixedColumnsLeft : 4,
            manualColumnFreeze : true,
            rowHeights: 30,
            stretchH : 'all',
            contextMenu : true,
            nativeScrollbars : true,
            formulas : true,
            rowHeaders: true,
            autoWrapRow : true,
            beforeRemoveRow: function(index, amount){
                var isTrue = false;
              return $scope.alertMessage(index, amount);
                },
            //  autoWrapRow : true,    
            //colWidths : provbookingService.getColWidths(),
            colHeaders : provbookingService.getColHeaders(),
            columns : provbookingService.getColumnProperties($scope.mloList,$scope.hansonstackList,$scope.polListhands,
                    $scope.podListhands,$scope.hansonfpodList,$scope.hansonslotList,$scope.hansonsubslotList, $scope.speedExp,$scope.hansonpayer,stackValidator,$scope.decimalRegExp),


            cells : function(row, col, prop) {
                var cellProperties = {};
                if (prop == 'TOTAL TEUS') {
                    cellProperties.readOnly = true;
                } else {
                    cellProperties.readOnly = false;
                }
                return cellProperties;
            },

            afterChange : function(change, source) {
                 if (source  === 'paste') {
                    bookingsplitteus=[];
                    var rownum = change[0][0];
                    
                    if (change[0][1] == 'm20') {
                        $scope.bookingRequest.tm20 = getpasteTm20('m20');
                    }
                    if (change[0][1] == 'm40') {
                        $scope.bookingRequest.tm40 = getpasteTm20('m40');
                    }

                    if (change[0][1] == 'm45') {
                        $scope.bookingRequest.tm45 = getpasteTm20('m45');
                    }

                    if (change[0][1] == 'd20') {
                        $scope.bookingRequest.td20 = getpasteTm20('d20');
                    }

                    if (change[0][1] == 'd40') {
                        $scope.bookingRequest.td40 = getpasteTm20('d40');
                    }

                    if (change[0][1] == 'd45') {
                        $scope.bookingRequest.td45 = getpasteTm20('d45');
                    }

                    if (change[0][1] == 'r20') {
                        $scope.bookingRequest.tr20 = getpasteTm20('r20');
                    }

                    if (change[0][1] == 'r40') {
                        $scope.bookingRequest.tr40 = getpasteTm20('r40');
                    }
                    if (change[0][1] == 'oog20') {
                        $scope.bookingRequest.toog20 = getpasteTm20('oog20');
                    }
                    if (change[0][1] == 'oog40') {
                        $scope.bookingRequest.toog40 = getpasteTm20('oog40');
                    }
                    if (change[0][1] == 'ri20') {
                        $scope.bookingRequest.tri20 = getpasteTm20('ri20');
                    }
                    if (change[0][1] == 'ri40') {
                        $scope.bookingRequest.tri40 = getpasteTm20('ri40');
                    }
                    if (change[0][1] == 'mh40') {
                        $scope.bookingRequest.tmh40 = getpasteTm20('mh40');
                    }
                    if (change[0][1] == 'dh40') {
                        $scope.bookingRequest.tdh40 = getpasteTm20('dh40');
                    }
                    if (change[0][1] == 'rh40') {
                        $scope.bookingRequest.trh40 = getpasteTm20('rh40');
                    }
                    if (change[0][1] == 'di20') {
                        $scope.bookingRequest.tdi20 = getpasteTm20('di20');
                    }
                    if (change[0][1] == 'di40') {
                        $scope.bookingRequest.tdi40 = getpasteTm20('di40');
                    }
                    if (change[0][1] == 'mi20') {
                        $scope.bookingRequest.tmi20 = getpasteTm20('mi20');
                    }
                    if (change[0][1] == 'mi40') {
                        $scope.bookingRequest.tmi40 = getpasteTm20('mi40');
                    }
                    if (change[0][1] == 'flexi20') {
                        $scope.bookingRequest.tflexi20 = getpasteTm20('flexi20');
                    }
                    if (change[0][1] == 'flexi40') {
                        $scope.bookingRequest.tflexi40 = getpasteTm20('flexi40');
                    }
                    if (change[0][1] == 'im51_20') {
                        $scope.bookingRequest.tim51_20 = getpasteTm20('im51_20');
                    }
                    if (change[0][1] == 'im51_40') {
                        $scope.bookingRequest.tim51_40 = getpasteTm20('im51_40');
                    }
                   
                    var rlen = bookingHandson.countRows();
                    var m20 = isNaN(this.getDataAtCell(rlen-1, 7)) ? 0 : this.getDataAtCell(rlen-1, 7);  
                    if(m20 == null)
                        {
                        this.setDataAtCell(rlen-1, 7, 0,'edit');
                        }
                    else
                        {
                        this.setDataAtCell(rlen-1, 7, m20,'edit');
                        }
                    
               
                    var pasteTotal = 0, pasteCont = 0, pastetotal20 = 0, pastetotal40 = 0 , 
                    pastetotempty = 0,pastetotladen = 0 , pastetoogsl = 0;
                    for (var row = 0; row <= rlen; row++) {                         
                        var m20 = isNaN(this.getDataAtCell(row, 7)) ? 0 : this.getDataAtCell(row, 7);
                        console.log("m20" + m20);
                        
                        var m40 = isNaN(this.getDataAtCell(row, 8)) ? 0 : this.getDataAtCell(row, 8);
                        var tm40 = 2*(isNaN(this.getDataAtCell(row, 8)) ? 0 : this.getDataAtCell(row, 8));
                        var m45 = isNaN(this.getDataAtCell(row, 9)) ? 0 : this.getDataAtCell(row, 9);
                        var tm45 = 2*(isNaN(this.getDataAtCell(row, 9)) ? 0 : this.getDataAtCell(row, 9));
                        var d20 = isNaN(this.getDataAtCell(row, 10)) ? 0 : this.getDataAtCell(row, 10);
                        var d40 = isNaN(this.getDataAtCell(row, 11)) ? 0 : this.getDataAtCell(row, 11);
                        var td40 = 2*(isNaN(this.getDataAtCell(row, 11)) ? 0 : this.getDataAtCell(row, 11));
                        var  d45 = isNaN(this.getDataAtCell(row, 12)) ? 0 : this.getDataAtCell(row, 12);
                        var td45 = 2*(isNaN(this.getDataAtCell(row, 12)) ? 0 : this.getDataAtCell(row, 12))
                        var r20 = isNaN(this.getDataAtCell(row, 13)) ? 0 : this.getDataAtCell(row, 13);
                        var r40 = isNaN(this.getDataAtCell(row, 14)) ? 0 : this.getDataAtCell(row, 14);
                        var tr40 = 2*(isNaN(this.getDataAtCell(row, 14)) ? 0 : this.getDataAtCell(row, 14));
                        var oog20 = isNaN(this.getDataAtCell(row, 15)) ? 0 : this.getDataAtCell(row, 15);
                        var oog40 = isNaN(this.getDataAtCell(row, 16)) ? 0 : this.getDataAtCell(row, 16);
                        var toog40 = 2*(isNaN(this.getDataAtCell(row, 16)) ? 0 : this.getDataAtCell(row, 16));
                        var ri20 = isNaN(this.getDataAtCell(row, 17)) ? 0 : this.getDataAtCell(row, 17);
                        var ri40 = isNaN(this.getDataAtCell(row, 18)) ? 0 : this.getDataAtCell(row, 18);
                        var tri40 = 2*(isNaN(this.getDataAtCell(row, 18)) ? 0 : this.getDataAtCell(row, 18));
                        
                        var im5_20 = isNaN(this.getDataAtCell(row, 26)) ? 0 : this.getDataAtCell(row, 26);
                        var im5_40 = isNaN(this.getDataAtCell(row, 27)) ? 0 : this.getDataAtCell(row, 27);
                        var tim5_40 = 2*(isNaN(this.getDataAtCell(row, 27)) ? 0 : this.getDataAtCell(row, 27));
                        var flexi_20 = isNaN(this.getDataAtCell(row, 28)) ? 0 : this.getDataAtCell(row, 28);
                        var flexi_40 = isNaN(this.getDataAtCell(row, 29)) ? 0 : this.getDataAtCell(row, 29);
                        var tflexi_40 =2*( isNaN(this.getDataAtCell(row, 29)) ? 0 : this.getDataAtCell(row, 29));
                        var oogsl = 1*(isNaN(this.getDataAtCell(row, 32)) ? 0 : this.getDataAtCell(row, 32));
                        var Total = m20 + tm40 + tm45 + d20 + td40 + td45 + r20 + tr40 + oog20 + toog40 + ri20 + tri40 +oogsl + tim5_40+ tflexi_40 +im5_20 + flexi_20;
                        var totCont = m20 + m40 + m45 + d20 + r20 + oog20 + ri20 + ri40+oogsl;
                        var total20 = m20 + d20 + r20 + oog20 + ri20;
                        var total40 = m40 + m45 + d40 + d45 + r40 + oog40 + ri40 ;
                        var totempty = m20 + m40 + m45;
                        var totladen = m20 + m40 + m45 + d20 + d40 + d45 + r20 + r40 + oog20 + oog40 +oogsl;
                        var totoogsl  = oogsl;
                        this.setDataAtCell(row, 30, Total);
                      

                         pasteTotal += Total;
                         pasteCont += totCont;
                         pastetotal20 += total20;
                         pastetotal40 += total40;
                         pastetotempty += totempty;
                         pastetotladen += totladen;
                         pastetoogsl += totoogsl;
      
                        $scope.totals = pasteTotal;
                        $scope.twenty = pastetotal20;
                        $scope.fourty = pastetotal40;
                        $scope.laden = pastetotladen;
                        $scope.mdcont = pastetotempty;
                        $scope.totcont = pasteCont;
                        
                        $scope.toogsl = pastetoogsl;
                        
  
                        $scope.bookingRequest.tm20 = getpasteTm20('m20');
                        $scope.bookingRequest.tm40 = getpasteTm20('m40');
                        $scope.bookingRequest.tm45 = getpasteTm20('m45');
                        $scope.bookingRequest.td20 = getpasteTm20('d20');
                        $scope.bookingRequest.td40 = getpasteTm20('d40');
                        $scope.bookingRequest.td45 = getpasteTm20('d45');
                        $scope.bookingRequest.tr20 = getpasteTm20('r20');
                        $scope.bookingRequest.tr40 = getpasteTm20('r40');
                        $scope.bookingRequest.toogsl = getpasteTm20('oogsl');

                        
                      
                    }
                    //setTimeout(function(){ $('.btn-valid').prop('disabled', false); }, 100);
                   // $('.btn-valid').prop('disabled', false);
                 
                }
                function getpasteTm20(m20) {
                         var sum = 0;
                    angular.forEach(myData, function(dat, key) {
                       /* if (key != 15) {*/
                            sum = sum + dat[m20];
              
                        /*}*/

                    });
                    return sum;
                }
                if (source === 'loadData') {
                    //setTimeout(function(){ $('.btn-valid').prop('disabled', false); }, 100);
                    //$('.btn-valid').prop('disabled', false);
                    return;
        
                } else {
                    var rownum = change[0][0];
          
                    var oogsl = bookingHandson.getDataAtRowProp(rownum, 'oogsl');
                    var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                    var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                    if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                        if (change[0][1] == 'oogsl') {

                           if (oogsl != 0) {

                               bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                                logger.logError("Please enter values for OOG20 nad OOG40");
                                return false;
                            }else{
                                $scope.bookingRequest.toogsl = getTm20('oogsl');
                            }
                        }

                    }else{
                        if (change[0][1] == 'oogsl') {
                            $scope.bookingRequest.toogsl = getTm20('oogsl');
                        }
                    }
                    if (change[0][1] == 'm20') {
                        $scope.bookingRequest.tm20 = getTm20('m20');
                    }

                    if (change[0][1] == 'm40') {
                        $scope.bookingRequest.tm40 = getTm20('m40');
                    }

                    if (change[0][1] == 'm45') {
                        $scope.bookingRequest.tm45 = getTm20('m45');
                    }

                    if (change[0][1] == 'd20') {
                        $scope.bookingRequest.td20 = getTm20('d20');
                    }

                    if (change[0][1] == 'd40') {
                        $scope.bookingRequest.td40 = getTm20('d40');
                    }

                    if (change[0][1] == 'd45') {
                        $scope.bookingRequest.td45 = getTm20('d45');
                    }

                    if (change[0][1] == 'r20') {
                        $scope.bookingRequest.tr20 = getTm20('r20');
                    }

                    if (change[0][1] == 'r40') {
                        $scope.bookingRequest.tr40 = getTm20('r40');
                    }
                    if (change[0][1] == 'oog20') {
                        $scope.bookingRequest.toog20 = getTm20('oog20');
                    }
                    if (change[0][1] == 'oog40') {
                        $scope.bookingRequest.toog40 = getTm20('oog40');
                    }
                    if (change[0][1] == 'ri20') {
                        $scope.bookingRequest.tri20 = getTm20('ri20');
                    }
                    if (change[0][1] == 'ri40') {
                        $scope.bookingRequest.tri40 = getTm20('ri40');
                    }
                    if (change[0][1] == 'flexi20') {
                        $scope.bookingRequest.tflexi20 = getTm20('flexi20');
                    }
                    if (change[0][1] == 'flexi40') {
                        $scope.bookingRequest.tflexi40 = getTm20('flexi40');
                    }
                    if (change[0][1] == 'im51_20') {
                        $scope.bookingRequest.tim51_20 = getTm20('im51_20');
                    }
                    if (change[0][1] == 'im51_40') {
                        $scope.bookingRequest.tim51_40 = getTm20('im51_40');
                    }

                  /*  if (OOG20 == 0 && OOG40 == 0) {

                        bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                    }*/

                    if (change[0][1] == 'mh40') {

                        var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                        var M45 = bookingHandson.getDataAtRowProp(rownum, 'm45');
                        var MH40 = bookingHandson.getDataAtRowProp(rownum, 'mh40');
                        ;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            bookingHandson.setDataAtRowProp(rownum, 'mh40', 0, 'loadData');
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }else{
                            $scope.bookingRequest.tmh40 = getTm20('mh40');
                        }
                    }
                    
                    
                    if (change[0][1] == 'slotShortName') {
                        var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                        bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                 
                    }

                    if (change[0][1] == 'pod') {

                        var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
                        var podValue = pod.split('-');

                        bookingHandson.setDataAtRowProp(rownum, 'fpod', podValue[1], 'loadData');
                    }

                    if (change[0][1] == 'dh40') {

                        var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                        var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                        var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                        ;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            bookingHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }else{
                            $scope.bookingRequest.tdh40 = getTm20('dh40');
                        }
                    }
                    if (change[0][1] == 'rh40') {

                        var RH40 = bookingHandson.getDataAtRowProp(rownum, 'rh40');
                        var R4O = bookingHandson.getDataAtRowProp(rownum, 'r40');
                        
                        if (RH40 > R4O) {

                            bookingHandson.setDataAtRowProp(rownum, 'rh40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }else{
                            $scope.bookingRequest.trh40 = getTm20('rh40');
                        }
                    }
                    if (change[0][1] == 'di20') {

                        var DI20 = bookingHandson.getDataAtRowProp(rownum, 'di20');
                        var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                        if (DI20 > D20) {
                            bookingHandson.setDataAtRowProp(rownum, 'di20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }else{
                            $scope.bookingRequest.tdi20 = getTm20('di20');
                        }
                    }

                    if (change[0][1] == 'di40') {

                        var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                        var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                        if (DI40 > D40) {
                            bookingHandson.setDataAtRowProp(rownum, 'di40', 0);
                            logger.logError("DI40 value should be less than or equal to D40!");
                        }else{
                            $scope.bookingRequest.tdi40 = getTm20('di40');
                        }
                    }

                    if (change[0][1] == 'mi20') {

                        var MI20 = bookingHandson.getDataAtRowProp(rownum, 'mi20');
                        var M20 = bookingHandson.getDataAtRowProp(rownum, 'm20');
                        if (MI20 > M20) {
                            bookingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }else{
                            $scope.bookingRequest.tmi20 = getTm20('mi20');
                        }
                    }
                    
                    if (change[0][1] == 'slotShortName') {
                        var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                        bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                 
                    }

                    if (change[0][1] == 'mi40') {

                        var MI40 = bookingHandson.getDataAtRowProp(rownum, 'mi40');
                        var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                        if (MI40 > M40) {
                            bookingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }else{
                            $scope.bookingRequest.tmi40 = getTm20('mi40');
                        }
                    }
                    if (change[0][1] == 'mlo') {

                        var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                        bookingHandson.setDataAtRowProp(rownum, 'invoiceToShort', '', 'loadData');
                        bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'MARSALINER', 'loadData');
                        bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'MARSALINER', 'loadData');
                        var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                        var url = 'booking/request/fetchpayerCode?ml=' + ml;
                        $http.post(url).success(function(data) {
                            $scope.hansonpayer.splice(0, $scope.hansonpayer.length)
                            angular.forEach(data, function(value, key) {
                                if (!utilsService.isUndefinedOrNull(value.invoiceToShort)) {
                                    $scope.hansonpayer.push(value.invoiceToShort);
                                }
                            })
                            if ((ml == 'HAP' || ml == 'HAPAGDXB') &&  slot == 'MARSALINER') {
                                logger.logError("Please enter value in WO column!");
                            }
                        })
                    }

                    if (change[0][1] == 'pol' || change[0][1] == 'pod') {
                        var voyageId = sharedProperties.getObject();
                        var seqofpod, seqofpol;
                        var pol = bookingHandson.getDataAtRowProp(rownum, 'pol');
                        var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
                        seqofpol = pol.split('-');
                        if (!utilsService.isUndefinedOrNull(pod)) {
                            seqofpod = pod.split('-');
                        }
                        if (!utilsService.isUndefinedOrNull(pod)) {
                            seqofpol = pol.split('-');
                        }
                        if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                           if (Number(seqofpol[0]) > Number(seqofpod[0])) {
                                logger.logError("POD SEQ should be greater than POL SEQ!");
                            }
                            if ((pol == pod)) {
                                logger.logError("POL and POD values should be different!");
                            }
                            if(seqofpod[1] == undefined){
                                logger.logError("Please select a valid pod.");
                            }
                            if(seqofpol[1] == undefined){
                                logger.logError("Please select a valid pol.");
                            }
                        }

                        if (pol != "" && pod != "" && pol != undefined && pod != undefined) {
                            var url = 'booking/request/fetchvesselcapacity?pol=' + pol + '&pod=' + pod + '&voyageId=' + voyageId;

                        }

                    }

                    var rlen = bookingHandson.countRows();
                    /*             $("#bookingRequestHandson").handsontable("setCellReadOnly", rlen, 9);*/
                    var a = 0, total = 0, weight = 0, w = 0   , toogsl = 0;
                    var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
                    //  var colIndex=rownum;
                    bookingsplitteus=[];
                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' 
                        || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' 
                            || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' ||  change[0][1] == 'weight' 
                                || change[0][1] == 'oogsl'    || change[0][1] == 'flexi20'   || change[0][1] == 'flexi40'   || change[0][1] == 'im51_20'   || change[0][1] == 'im51_40') {
                        for (var colIndex = 0; colIndex < rlen; colIndex++) {
                            a = 0;
                            w = 0;

                              if (rownum == colIndex) {

                                a = provbookingService.getBookingTotalTues(bookingHandson,colIndex);
                                bookingHandson.setDataAtRowProp(rownum, 'totTues', a, 'loadData')
                                console.log("the vale of i " +a)
                            }
                              
                              var fulltotal = provbookingService.getFullTotal(bookingHandson,colIndex);
                              w = provbookingService.getRowWeight(bookingHandson,colIndex);
                              tw = provbookingService.getRowTotal20Weight(bookingHandson,colIndex);
                              fw = provbookingService.getRowTotal40Weight(bookingHandson,colIndex);
                              ld = provbookingService.getLoadingWeight(bookingHandson,colIndex);
                              md = provbookingService.getEmptyContainers(bookingHandson,colIndex);
                              cont = provbookingService.getContainer(bookingHandson,colIndex); 

                            total += fulltotal;
                            weight += w;
                            twenty += tw;
                            fourty += fw;
                            laden += ld;
                            mdcont += md;
                            totcont += cont;
                            $scope.toogsl = toogsl;
                      
                            $scope.totals = total;
                            $scope.weight = weight;
                            $scope.twenty = twenty;
                            $scope.fourty = fourty;
                            $scope.laden = laden;
                            $scope.mdcont = mdcont;
                            $scope.totcont = totcont;
                            $scope.$digest();
                         
                            $scope.bookingRequest.tm20 = getTm20('m20');
                            $scope.bookingRequest.tm40 = getTm20('m40');
                            $scope.bookingRequest.tm45 = getTm20('m45');
                            $scope.bookingRequest.td20 = getTm20('d20');
                            $scope.bookingRequest.td40 = getTm20('d40');
                            $scope.bookingRequest.td45 = getTm20('d45');
                            $scope.bookingRequest.tr20 = getTm20('r20');
                            $scope.bookingRequest.tr40 = getTm20('r40');
                            $scope.bookingRequest.toog20 = getTm20('oog20');
                            $scope.bookingRequest.toog40 = getTm20('oog40');
                            $scope.bookingRequest.toogsl = getTm20('oogsl');
                            $scope.bookingRequest.tri20 = getTm20('ri20');
                            $scope.bookingRequest.tri40 = getTm20('ri40');
                            $scope.bookingRequest.tmh40 = getTm20('mh40');
                            $scope.bookingRequest.tdh40 = getTm20('dh40');
                            $scope.bookingRequest.trh40 = getTm20('rh40');
                            $scope.bookingRequest.tdi20 = getTm20('di20');
                            $scope.bookingRequest.tdi40 = getTm20('di40');
                            $scope.bookingRequest.tmi20 = getTm20('mi20');
                            $scope.bookingRequest.tmi40 = getTm20('mi40');
                            $scope.bookingRequest.tflexi20 = getTm20('flexi20');
                            $scope.bookingRequest.tflexi40 = getTm20('flexi40');
                            $scope.bookingRequest.tim51_20 = getTm20('im51_20');
                            $scope.bookingRequest.tim51_40 = getTm20('im51_40');

                            if (bookingsplitteus.length == 0) {

                                var jsonbookspl = {
                                    slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                    total : fulltotal,
                                    weight : w
                                }
                                bookingsplitteus.push(jsonbookspl);

                            } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(colIndex, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(colIndex, 'slotShortName') != undefined) {
                                 var obj = [];
                                obj = $filter('filter')(bookingsplitteus, {
                                    slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName')
                                });

                                if (obj != undefined && obj.length > 0) {
                                    var weightspli = w;
                                    var removearr = [];
                                    removearr = bookingsplitteus.filter(function(el) {
                                        return el.slot == bookingHandson.getDataAtRowProp(colIndex, 'slotShortName');
                                    });
                                    var totalspli;
                                   if(removearr.length >0){
                                       totalspli= removearr[0].total+fulltotal;
                                       weightspli= removearr[0].weight+weightspli;
                                   }
                                   removearr = bookingsplitteus.filter(function(el) {
                                       return el.slot != bookingHandson.getDataAtRowProp(colIndex, 'slotShortName');
                                   });
                                    var jsonbookspl = {
                                            slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                            total : totalspli,
                                            weight : weightspli
                                        }
                                    removearr.push(jsonbookspl);
                                    bookingsplitteus = removearr;
                                } else {
                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                        total : fulltotal,
                                        weight : w
                                    }
                                    bookingsplitteus.push(jsonbookspl);
                                }
                            }
                        }
                    }

                    if ($scope.totals != 0) {

                        var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                        var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                        var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                        var teus = $scope.totals;

                        copycustomerarray.customer = ml;
                        copycustomerarray.weight = wt;
                        copycustomerarray.tues = teus;

                        customerarray.push(copycustomerarray);
                        $scope.fetchOnChangePriority(customerarray);

                        copyslotarray.slot = slot;
                        copyslotarray.weight = wt;
                        copyslotarray.tues = teus;

                        slotarray.push(copyslotarray);
                        $scope.fetchOnChangeSlot(slotarray, bookingsplitteus);

                        var data = $scope.allocationList;

                        $scope.allocationList = [];
                        $scope.allocationList = data;

                    }
                }

            },
            afterRender : function() {
//                $scope.graph(bookingHandson);
            }
        });
        } 

        $scope.alertMessage = function(index, amount){
            var dataVal= angular.copy(bookingHandson.getData());
            var isDefault =  false;
            //For Single Delete
            if(amount ===1){
             ngDialog.openConfirm().then(function() {
                 if(dataVal !=undefined){
                      if(dataVal[index].bookingDetailId !="" && dataVal[index].bookingDetailId !=undefined){
                   var bookingDetailId =  dataVal[index].bookingDetailId ; 
                   var BookingRequestResultBean = {
                           "bookingDetailId" :bookingDetailId,
                           "bookingReqId" :    null
                   }
                           var deleteurl = 'prov/booking/request/deleteBookingRequest';
                           $http.post(deleteurl,BookingRequestResultBean).success(function(result) {
                               console.log(result);
                               if(result){
                                   provbookingService.clearDeleteRecords(bookingHandson,index,amount);
                                   dataVal.splice(index,amount)
                                   bookingHandson.loadData(dataVal);
                                   logger.logSuccess("Provision Booking Request Deleted Sucessfully");
                                   //For Hit the onchange while deleted row
                                   $scope.reloadGrid();
                               }else{
                                   logger.logError(" Provision Booking Request Not Deleted");
                               }
                           });
                      }
                      else{ 
                          dataVal.splice(index,amount)
                          bookingHandson.loadData(dataVal);
                      }
                      
                 }
           
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
                bookingHandson.loadData(dataVal);
            });
           }
            //For Multi Delete
            else{
                var deleteList = provbookingService.deleteBookingRequest(bookingHandson,index,amount);
                if(deleteList.length > 0)
                {
                 var objWholeData = {
                         'bookingRequestHeader' : $scope.bookingRequest,
                         'bookingRequest' : deleteList
                     };
                 ngDialog.openConfirm().then(function() {
                     if(dataVal !=undefined){
                               var deleteurl = 'prov/booking/request/deleteAllBookingRequest';
                               $http.post(deleteurl,objWholeData).success(function(result) {
                                   console.log(result);
                                   if(result.success){
                                       if(result.bookingRequest.length === 0){
                                           dataVal.splice(index,amount);
                                           bookingHandson.loadData(dataVal);
                                       }
                                       else{
                                           for(var h=0;h<result.bookingRequest.length;h++){
                                               var obj = result.bookingRequest[h];
                                               var selectedItem = $filter('filter')(dataVal, { mlo: obj.mlo }, true)[0];
                                               var index = dataVal.indexOf(selectedItem);
                                               if(index !=-1){
                                                   dataVal.splice(index,1);
                                               }
                                           }
                                           /*if(result.transMloList.length>0){
                                               var message ="Next level Transhipment Booking is available, can't delete these Booking Request(s)";
                                               message += result.transMloList;
                                               $scope.openNgConform(message);
                                           }*/
                                           bookingHandson.loadData(dataVal); 
                                       }
                                       logger.logSuccess("Provision Booking Request Deleted Sucessfully");
                                       $scope.reloadGrid ();
                                   }else{
                                       logger.logError(" Provision Booking Request Not Deleted");
                                       bookingHandson.loadData(dataVal);
                                   }
                               });
                     }
               
                }, function(reason) {
                    console.log('Modal promise rejected. Reason: ', reason);
                    bookingHandson.loadData(dataVal);
                });
             }else{
                 var message ="Please Select the Booking which is not loaded.";
                 $scope.openNgConform(message);
                 bookingHandson.loadData(dataVal);
             }
            }
            return isDefault;
        }
        
        $scope.reloadGrid = function(){
            var rlen = bookingHandson.countRows();
            var m20 = isNaN(bookingHandson.getDataAtCell(rlen-1, 7)) ? 0 : bookingHandson.getDataAtCell(rlen-1, 7);  
            if(m20 == null)
                {
                bookingHandson.setDataAtCell(rlen-1, 7, 0,'edit');
                }
            else
                {
                bookingHandson.setDataAtCell(rlen-1, 7, m20,'edit');
                }
        }
        
        $scope.openNgConform = function(message){
            $scope.view = message; 
            ngDialog.openConfirm({
                template : 'quotation',
                scope : $scope
            }).then(function(value) {});
        }
        
        function getTm20(m20) {
                 var sum = 0;
            angular.forEach(bookingHandson.getData(), function(dat, key) {
                    sum = sum + dat[m20];
            });
            return sum;
        }

        $scope.fetchOnChangePriority = function(customerarray) {
            for (var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {

                        if (customerarray[i].tues > value.slotallocteus) {
                            value.priorityutilteus = customerarray[i].tues;
                            value.priorityutilweight = customerarray[i].weight;

                            var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                            var newnumber = totalPercentage.toFixed(parseInt(2));
                            if (newnumber != 0 && newnumber != 'NaN') {
                                value.priorityutilpercentage = newnumber + '%';
                            } else {
                                value.priorityutilpercentage = 0;
                            }

                        } else {
                            value.priorityutilteus = '';
                            value.priorityutilweight = '';
                        }
                    }

                });
            }

        }

        $scope.fetchOnChangePriorityWeight = function(customerarray) {
            for (var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {

                        if (customerarray[i].tues > value.slotallocteus) {

                            value.priorityutilteus = customerarray[i].tues;
                            value.priorityutilweight = customerarray[i].weight;

                            var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                            var newnumber = totalPercentage.toFixed(parseInt(2));
                            if (newnumber != 0 && newnumber != 'NaN') {
                                value.priorityutilpercentage = newnumber + '%';
                            } else {
                                value.priorityutilpercentage = 0;
                            }

                        } else {
                            value.priorityutilteus = '';
                            value.priorityutilweight = '';
                        }
                    }

                });
            }

        }

        $scope.getpayer = function(ml) {
            var url = 'prov/booking/request/fetchpayerCode?ml=' + ml;
            $http.post(url).success(function(data) {

                $scope.payerlist = data;

                angular.forEach(data, function(value, key) {
                    if (value.invoiceToShort != '') {
                        $scope.hansonpayer.push(value.invoiceToShort);
                    } else {
                    }

                });

            });

        }

        $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
            var totalUtil = 0;
            for (var i = 0; i < bookingsplitteus.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == bookingsplitteus[i].slot) {

                        $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                        value.slotutilteus = bookingsplitteus[i].total;
                        $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;

                        totalUtil += value.slotutilteus;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }
                        
                        
                        //weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }

                    }
                    
                    if (value.slotName == 'MARSALINER') {
                        
                    }

                });

                if ($scope.totals > 0) {
                    $scope.totalutilized = $scope.totals;
    
                } else {
                    $scope.totalutilized = 0;
                }

            }
        }

        $scope.fetchOnChangeSlotWeight = function(slotarray) {
            var totalUtil = 0;
            for (var i = 0; i < slotarray.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == slotarray[i].slot) {
                        value.slotutilteus = slotarray[i].tues;
                        value.slotutilweight = slotarray[i].weight;

                        totalUtil += value.slotutilteus;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }
                        
                        //weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }
                    }
                });
                if ($scope.totals > 0) {
                    $scope.totalutilized = $scope.totals;
                } else {
                    $scope.totalutilized = 0;
                }
            }
        }

        $("#addRow").click(function(e) {
            var gtdata = bookingHandson.getData();
            bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
            bookingHandson.render()
        });

      var objWholeData = {};

        $scope.saveBooking = function(bookingRequestForm, bookingRequest,isConform) {
            var isValid = true;
            var warningMsg = "";
            var detailList = bookingHandson.getData();
            if (utilsService.isUndefinedOrNull(detailList[0].mlo) || utilsService.isUndefinedOrNull(detailList[0].pol) || utilsService.isUndefinedOrNull(detailList[0].pod) && utilsService.isUndefinedOrNull(detailList[0].slotShortName) && utilsService.isUndefinedOrNull(detailList[0].totTues) && utilsService.isUndefinedOrNull(detailList[0].stackCode)) {
                warningMsg = "<li>Please create a Booking!</li>";
                isValid = false;
            }

            for ( var objVoyage in detailList) {
                var mlo = detailList[objVoyage].mlo;
                var pol = detailList[objVoyage].pol;
                var pod = detailList[objVoyage].pod;
                var slot = detailList[objVoyage].slotShortName;
                var total = detailList[objVoyage].totTues;
                var stack = detailList[objVoyage].stackCode;
                var wo = detailList[objVoyage].wo;
                var oog20 =  detailList[objVoyage].oog20;
                var oog40 =  detailList[objVoyage].oog40;
                var oogsl =  detailList[objVoyage].oogsl;
                var weight =  detailList[objVoyage].weight;
                var total = detailList[objVoyage].totTues;
                var podSeq,polSeq;
                if (!utilsService.isUndefinedOrNull(pod)) {
                     podSeq = pod.split('-');
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                     polSeq = pol.split('-');
                }

                if(total ==0 || total==null && mlo!=null){
                    total = provbookingService.getBookingTotalTues(bookingHandson,Number(objVoyage));
                    bookingHandson.setDataAtRowProp(Number(objVoyage), 'totTues', total, 'loadData');
                }
                
                if ((mlo == 'HAP' || mlo == 'HAPAGDXB') && wo == '' && slot == 'MARSALINER') {
                    warningMsg = "<li>Please Enter Value in WO!</li>";
                    isValid = false;

                }
                //specially for mlo       
                if (!utilsService.isUndefinedOrNull(pol) || !utilsService.isUndefinedOrNull(pod) || !utilsService.isUndefinedOrNull(slot) || !utilsService.isUndefinedOrNull(stack)) {
                    if (total != 0 && total!=null && utilsService.isUndefinedOrNull(mlo)) {
                        warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }
                }
                //for ports    
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(stack) && isConform) {
                    var polv = pol.split('-');
                    if((polv[1] == 'AEJE1' ||polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && (slot == 'MARSALINER'))
                        {
                    warningMsg = "<li>Please select Stack!</li>";
                    isValid = false;
                        }
                   }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pol)) {
                    warningMsg = "<li>Please select POL</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pod)) {
                    warningMsg = "<li>Please select POD</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(slot)) {
                    warningMsg = "<li>Please select SLOT</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo)) {
                    if (total == 0) {
                        warningMsg = "<li>Please fill value for containers!</li>";
                        isValid = false;
                    }
                }
                if (total != 0 && total!=null) {
                    if (utilsService.isUndefinedOrNull(mlo)) {
                        warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }
                }
                /*if (weight == 0 || weight ==null) {
                    if (!utilsService.isUndefinedOrNull(mlo)) {
                        warningMsg = "<li>Please Enter value in Weight!</li>";
                        isValid = false;
                    }
                }*/
                if(!utilsService.isUndefinedOrNull(oog20) || !utilsService.isUndefinedOrNull(oog40)){
                    if(oog20 !=0 || oog40!=0){
                        if(utilsService.isUndefinedOrNull(oogsl) || oogsl ==0){
                            warningMsg = "<li>Please fill SlotLoss Value!</li>";
                            isValid = false;
                        }
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                    if (Number(polSeq[0]) > Number(podSeq[0])) {
                        warningMsg = "<li>POD SEQ should be greater than POL SEQ!</li>";
                        isValid = false;
                     }
                     if ((pol == pod)) {
                         warningMsg = "<li>POL and POD values should be different!</li>";
                         isValid = false;
                     }
                     if(podSeq[1] == undefined){
                         warningMsg = "<li>Please select a valid pod.</li>";
                         isValid = false;
                     }
                     if(polSeq[1] == undefined){
                         warningMsg = "<li>Please select a valid pol.</li>";
                         isValid = false;
                     }
                 }
            }

            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : bookingHandson.getData()
            };
      if ((isValid || isValid) && !isConform) {
          $scope.addProvBooking(objWholeData,false);
            }
      else if (isValid && isConform) {
          var sucess = false;
          $scope.tempList = provbookingService.saveDraft(objWholeData);
          $scope.tempList.then(function(data) {
              if (data.success) {
                            console.log(data)
                  console.log( $scope.tempList)
                  sucess = true;
                //  {    
                     if(!isConform){
                      logger.logSuccess("Saved Successfully!");
                      $scope.addBookReqResult = angular.copy(data);
                      $scope.slotheader = data.slotSet;
                      $scope.slotReportList = data.portsSplitList.resultList;
                      for (i = 0; i < data.bookingRequest.length; i++) {
                          var quotationCode = "", codes = "";
                          angular.forEach(data.bookingRequest, function(value, key) {
                              if (value.quotation == false) {
                                  if (quotationCode == '') {
                                      quotationCode = value.mlo;
                                  } else {
                                      quotationCode = quotationCode + ', ' + value.mlo;
                                  }
                              }
                          });
                      }

                      $scope.bookingRequest.vesselId = '';
                      $scope.bookingRequest.voyageNo ='';
                      $scope.bookingRequest.sectorId = '';
                      $scope.bookingRequest.provBookingReqId = '';
                      
                      $scope.bookingRequest.vesselId = data.bookingRequestHeader.vesselId;
                      $scope.bookingRequest.voyageNo =data.bookingRequestHeader.voyageNo;
                      $scope.bookingRequest.sectorId = data.bookingRequestHeader.sectorId;
                      $scope.bookingRequest.provBookingReqId = data.bookingRequestHeader.bookingRequestNo;
                      bookingHandson.loadData([]); 
                      bookingHandson.loadData(data.bookingRequest);
                      var gtdata = bookingHandson.getData();
                      bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
                      
                      
                      $scope.view = "No Quotation available for these Customers : " + quotationCode;
                      ngDialog.openConfirm({
                          template : 'quotation',
                          preCloseCallback: 'preCloseCallbackOnScope1',
                          scope : $scope
                      }).then(function(value) {

                      });
                      
                     }
                     else{
                      
                        debugger;
                       
                        /* $scope.bookingRequest.provBookingReqId = data.bookingRequestHeader.bookingRequestNo;*/
                         console.log("Id")
                         console.log( objWholeData)
                         if(sucess){
                             var myURL = 'prov/booking/request/conformBooking';
                             $http({
                                 url : myURL,
                                 data : objWholeData,
                                 method : 'post',
                                 dataType : 'json',
                                 headers : {
                                     'Accept' : 'application/json', 
                                     'Content-Type' : 'application/json'
                                 }
                             }).success(function(data) {
                                 console.log("data after save");
                                 console.log(data);
                                 if (data.success) {
                                   //  {    
                                         logger.logSuccess("Saved Successfully!");
                                         $scope.addBookReqResult = angular.copy(data);
                                         $scope.slotheader = data.slotSet;
                                         $scope.slotReportList = data.portsSplitList.resultList;
                                         for (i = 0; i < data.bookingRequest.length; i++) {
                                             var quotationCode = "", codes = "";
                                             angular.forEach(data.bookingRequest, function(value, key) {
                                                 if (value.quotation == false) {
                                                     if (quotationCode == '') {
                                                         quotationCode = value.mlo;
                                                     } else {
                                                         quotationCode = quotationCode + ', ' + value.mlo;
                                                     }
                                                 }
                                             });
                                         }

                                         bookingHandson.loadData([]); 
                                         bookingHandson.loadData(data.bookingRequest);
                                         var gtdata = bookingHandson.getData();
                                         bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
                                         
                                         $scope.view = "No Quotation available for these Customers : " + quotationCode;
                                         ngDialog.openConfirm({
                                             template : 'quotation',
                                             preCloseCallback: 'preCloseCallbackOnScope',
                                             scope : $scope
                                         }).then(function(value) {

                                         });
                                       
                                   //  }
                                        
                                 } else {
                                     console.log("inside error data")
                                         var errorData='';
                                     if(data.errorList !=undefined){
                                         if (data.errorList.length > 0) {
                                             for (var i = 0; i < data.errorList.length; i++) {
                                                 errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                             }
                                         }
                                     }   
                                     logger.logError(errorData);
                                 }
                             }).error(function(data) {

                             });
                             }  
                             else{
                                 logger.logError("Error please try again later.");
                             }
                     }
                //  }
              } else {
                  console.log("inside error data")
                      var errorData='';
                  if(data.errorList !=undefined){
                      if (data.errorList.length > 0) {
                          for (var i = 0; i < data.errorList.length; i++) {
                              errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                          }
                      }
                  }   
                  logger.logError(errorData);
              }
          });
      } 
      else {
                logger.logError("\n" + warningMsg);
                isValid = true;
            }
        };

    }
    
    $scope.preCloseCallbackOnScope = function (value) {
        $state.go('app.salesmarketing.provbookingrequest.list');
        return true;
    };
    $scope.preCloseCallbackOnScope1 = function (value) {
        $scope.pol = '';
        return true;
    };
    
    $scope.addProvBooking = function(objWholeData,isvalidConform){
        var isSucess = false;
        $scope.tempList = provbookingService.saveDraft(objWholeData);
        $scope.tempList.then(function(data) {
            if (data.success) {
                isSucess = true;
              //  {    
                   if(!isvalidConform){
                    logger.logSuccess("Saved Successfully!");
                    $scope.addBookReqResult = angular.copy(data);
                    $scope.slotheader = data.slotSet;
                    $scope.slotReportList = data.portsSplitList.resultList;
                    for (i = 0; i < data.bookingRequest.length; i++) {
                        var quotationCode = "", codes = "";
                        angular.forEach(data.bookingRequest, function(value, key) {
                            if (value.quotation == false) {
                                if (quotationCode == '') {
                                    quotationCode = value.mlo;
                                } else {
                                    quotationCode = quotationCode + ', ' + value.mlo;
                                }
                            }
                        });
                    }

                    $scope.bookingRequest.vesselId = '';
                    $scope.bookingRequest.voyageNo ='';
                    $scope.bookingRequest.sectorId = '';
                    $scope.bookingRequest.provBookingReqId = '';
                    
                    $scope.bookingRequest.vesselId = data.bookingRequestHeader.vesselId;
                    $scope.bookingRequest.voyageNo =data.bookingRequestHeader.voyageNo;
                    $scope.bookingRequest.sectorId = data.bookingRequestHeader.sectorId;
                    $scope.bookingRequest.provBookingReqId = data.bookingRequestHeader.bookingRequestNo;
                    
                    bookingHandson.loadData([]); 
                    bookingHandson.loadData(data.bookingRequest);
                    var gtdata = bookingHandson.getData();
                    bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
                    
                    $scope.view = "No Quotation available for these Customers : " + quotationCode;
                    ngDialog.openConfirm({
                        template : 'quotation',
                        preCloseCallback: 'preCloseCallbackOnScope1',
                        scope : $scope
                    }).then(function(value) {

                    });
                    
                   }
                   else{
                       $scope.bookingRequest.provBookingReqId = data.bookingRequestHeader.bookingRequestNo;
                   }
              //  }
            } else {
                console.log("inside error data")
                    var errorData='';
                if(data.errorList !=undefined){
                    if (data.errorList.length > 0) {
                        for (var i = 0; i < data.errorList.length; i++) {
                            errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                        }
                    }
                }   
                logger.logError(errorData);
            }
        });
        return isSucess;
    }
    
         $scope.portTotalSum = function(portList){
             var polSum = 0;
             for(var i=0;i<portList.length;i++){
                 polSum += portList[i].totTues;
             }
             return polSum;
         }
         
     $scope.editValues = function(){
         var provBookingId = $location.search().provBookingId;
         if(provBookingId!=undefined){
             $scope.bookingRequest.isEdit = true;
             var editUrl = 'prov/booking/request/editbookingRequestPol';
             $http({
                 url : editUrl,
                 params : {
                     "bookingRequestId" : provBookingId,
                     "pol":$scope.pol
                 },
                 method : "GET",
                 datatype : 'JSON',
                 'Accept' : 'application/json',
                 headers : {
                     'Content-Type' : 'application/json'
                 }

             }).success(function(datas1) {
                 //alert(data);
                 $scope.bookingRequest.vesselId = datas1.bookingRequestHeader.vesselId;
                 $scope.bookingRequest.voyageNo =datas1.bookingRequestHeader.voyageNo;
                 $scope.bookingRequest.sectorId = datas1.bookingRequestHeader.sectorId;
                 $scope.bookingRequest.provBookingReqId = datas1.bookingRequestHeader.bookingRequestNo;
                // bookingHandson.loadData(datas.bookingRequest);
                 //var gtdata = bookingHandson.getData();
               //  bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
             })
            
         }
     }
         
});


app.service("provbookingService",function($http,$q){
    var totalBookingData = [];
    var vesselData = $q.defer();
    
    this.initBookingTotalData = function(bookingHandson){
        totalBookingData = angular.copy(bookingHandson.getData());
    } 
    
    this.getBookingTotalTues = function(bookingHandson,i){
        //var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl'); 
        var   a = (this.getRowTotal20Weight(bookingHandson,i))+2*(this.getRowTotal40Weight(bookingHandson,i));
      //  a +=  1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)); 
        return a;
    };
    
   this.getFullTotal = function(bookingHandson,i){
       //var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');
       var fulltotal = (this.getRowTotal20Weight(bookingHandson,i)+ 2*(this.getRowTotal40Weight(bookingHandson,i)));
     //  fulltotal += 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)); 
       return fulltotal;
   }
   
   this.getRowWeight = function(bookingHandson,i){
       var weigh = (bookingHandson.getDataAtRowProp(i, 'weight') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'weight');
       var weight = 1 * (isNaN(parseFloat(weigh)) ? 0 : parseFloat(weigh));
       return weight;
   }
   
   this.getRowTotal20Weight = function(bookingHandson,i){
       var M20 = (bookingHandson.getDataAtRowProp(i, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm20');
       var D20 = (bookingHandson.getDataAtRowProp(i, 'd20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd20');
       var R20 = (bookingHandson.getDataAtRowProp(i, 'r20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'r20');
       var OOG20 = (bookingHandson.getDataAtRowProp(i, 'oog20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog20');
       var RI20 = (bookingHandson.getDataAtRowProp(i, 'ri20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri20');
       var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');
       var flexi_20 = (bookingHandson.getDataAtRowProp( i, 'flexi20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'flexi20');
       var im51_20 = (bookingHandson.getDataAtRowProp( i, 'im51_20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'im51_20');
       var totalRowWeight = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) 
       + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) 
       + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) 
       + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) 
       + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)
       + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl))
       + 1 * (isNaN(parseInt(flexi_20)) ? 0 : parseInt(flexi_20))
       + 1 * (isNaN(parseInt(im51_20)) ? 0 : parseInt(im51_20)));
       
       return totalRowWeight;
   }
   
   this.getRowTotal40Weight = function(bookingHandson,i){
       var M40 = (bookingHandson.getDataAtRowProp(i, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm40');
       var M45 = (bookingHandson.getDataAtRowProp(i, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm45');
       var D40 = (bookingHandson.getDataAtRowProp(i, 'd40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd40');
       var D45 = (bookingHandson.getDataAtRowProp(i, 'd45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd45');
       var R40 = (bookingHandson.getDataAtRowProp(i, 'r40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'r40');
       var OOG40 = (bookingHandson.getDataAtRowProp(i, 'oog40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog40');
       var RI40 = (bookingHandson.getDataAtRowProp(i, 'ri40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri40');
       var flexi_40 = (bookingHandson.getDataAtRowProp(i, 'flexi40') == null) ? 0 : bookingHandson.getDataAtRowProp( i, 'flexi40');
       var im51_40 = (bookingHandson.getDataAtRowProp(i, 'im51_40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'im51_40');
      var total40 = (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) 
       + (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) 
       + (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) 
       + (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) 
       + (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) 
       + (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) 
       + (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40) 
       + 1 * (isNaN(parseInt(flexi_40)) ? 0 : parseInt(flexi_40))  
       + 1 * (isNaN(parseInt(im51_40)) ? 0 : parseInt(im51_40)));
      
      return total40;
   }
   
   this.getLoadingWeight = function(bookingHandson,i){
       var totalLoadingWeight = (this.getRowTotal20Weight(bookingHandson,i))
       +2*(this.getRowTotal40Weight(bookingHandson,i));
       return totalLoadingWeight;
   }
   
   this.getEmptyContainers = function(bookingHandson,i){
       var M20 = (bookingHandson.getDataAtRowProp(i, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm20');
       var M40 = (bookingHandson.getDataAtRowProp(i, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm40');
       var M45 = (bookingHandson.getDataAtRowProp(i, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm45');
       var emptyContainerTotal = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20))+ 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40))+ 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45));
       return emptyContainerTotal;
   }
   
   this.getContainer = function(bookingHandson,i){
       var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');
       var containerTotal = (this.getRowTotal20Weight(bookingHandson,i))+(this.getRowTotal40Weight(bookingHandson,i));
       containerTotal += 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl));
       
       return containerTotal;
   }
   this.getColumnProperties = function(mloList,hansonstackList,polListhands,podListhands,hansonfpodList,
           hansonslotList,hansonsubslotList,speedExp,hansonpayer,stackValidator,decimalRegExp){
       var columnsval = [ {
           data : 'mlo',
           type : 'autocomplete',
           source : mloList,
           strict: true,
           allowInvalid: true
       }, {
           data : 'stackCode',
           type : 'autocomplete',
           source : hansonstackList,
           validator: stackValidator,
           allowInvalid: true
       }, {
           data : 'pol',
           type : 'autocomplete',
           source : polListhands,
           strict: true,
           allowInvalid: true
       }, {
           data : 'pod',
           type : 'autocomplete',
           source : podListhands,
           strict: true,
           allowInvalid: true
       }, {
           data : 'fpod',
           type : 'autocomplete',
           source : hansonfpodList,
           strict: true,
           allowInvalid: true
       }, {
           data : 'slotShortName',
           type : 'autocomplete',
           source : hansonslotList,
           strict: true,
           allowInvalid: true
       }, {
           data : 'subslotShortName',
           type : 'autocomplete',
           source : hansonsubslotList,
           strict: true,
           allowInvalid: true
       }, {
           data : 'm20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },
       {
           data : 'm40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'm45',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'd20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'd40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'd45',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'r20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'r40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'oog20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'oog40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'ri20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'ri40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },
       {
           data : 'flexi20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, 
       {
           data : 'flexi40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },
       {
           data : 'im51_20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },
       {
           data : 'im51_40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },{
           data : 'oogsl',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       },{
           data : 'totTues',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false,
           readOnly: true
       }, {
           data : 'weight',
           type : 'numeric',
           validator : decimalRegExp,
           format:'0.000',
           allowInvalid : false
       },{
               data : 'mh40',
               type : 'numeric',
               validator : speedExp,
               allowInvalid : false
       },{
               data : 'dh40',
               type : 'numeric',
               validator : speedExp,
               allowInvalid : false
       },{
               data : 'rh40',
               type : 'numeric',
               validator : speedExp,
               allowInvalid : false
       },{
               data : 'di20',
               type : 'numeric',
               validator : speedExp,
               allowInvalid : false
       },{
               data : 'di40',
               type : 'numeric',
               validator : speedExp,
               allowInvalid : false
       },
       {
           data : 'di45',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'mi20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'mi40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'odo20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'odo40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'oogi20',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'oogi40',
           type : 'numeric',
           validator : speedExp,
           allowInvalid : false
       }, {
           data : 'special',
           type : 'autocomplete',
           strict : false,
           allowInvalid : true,
           source : [ "One-Off Rate",  "SPECIAL RATE", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
           "BREAKBULK" ,"VESSEL SKIPPING","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS","MIXED IMCO",
           "REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           "AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()
       }, 
       
       {
           data : 'billingTerms',
           type : 'autocomplete',
           strict : false,
           allowInvalid : true,
           source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls"].sort()
       },
       {
           data : 'remarks'
       }, {
           data : 'wo',
         
       }, {
           data : 'invoiceToShort',
           type : 'autocomplete',
           source : hansonpayer,
           strict : false,
           allowInvalid : false,
           allowEmpty : true
       }, {
           data : 'imCharge',
           type : 'autocomplete',
           strict : false,
           allowInvalid : true,
           source : [ "DIRECT", "IN-DIRECT" ]
       }, {
           data : 'shipment',
           type : 'autocomplete',
           strict : true,
           allowInvalid : true,
           source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO", "CY/TK", "TK/CY" ].sort()
       }, ];

  
       
       return columnsval;
   }
   this.getHandsonTotalValidation =function(bookingHandson,$filter){
       var isDuplicate = true;
       var data = bookingHandson.getData();
       var specialArr = [];
       specialArr.push("SPECIAL RATE");
       specialArr.push("Multi Agent");
       var errorArr = [];
       for(var i=0;i<data.length;i++){
           var rowObj = data[i];
           if(rowObj.mlo !=null && rowObj.mlo !=''){
               var rowNum = "Row #"+(Number(i)+1);
               var slot = rowObj.slotShortName ? rowObj.slotShortName.trim() : "";
               var stack = rowObj.stackCode ? rowObj.stackCode.trim() : "";
               var special = rowObj.special  ? rowObj.special : "";
               var shipment = rowObj.shipment ? rowObj.shipment : "";
               var specialIndex = specialArr.indexOf(special);
           var selectedList = $filter('filter')(data, { mlo: rowObj.mlo }, true);
           var duplicateObj = $filter('filter')(selectedList, { shipment:rowObj.shipment,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod,invoiceTo:rowObj.invoiceTo,slotShortName:rowObj.slotShortName,subslotShortName:rowObj.subslotShortName,special:rowObj.special,mlo: rowObj.mlo }, true);
           if(duplicateObj.length > 1 && slot.toUpperCase() == 'MARSALINER' &&  (stack.toUpperCase() !='TASS' || stack.toUpperCase() !='VERESK') && specialIndex == -1 && shipment.toUpperCase() !='CY/FO'){
               isDuplicate = false;
               errorArr.push(rowNum);
               //break;
               }
           }
          /* if(!isDuplicate){
               break;
           }*/
       }
       console.log(errorArr+"errorArr");
       console.log(errorArr.join());
       isDuplicate = errorArr.length ===0 ? true :false;
       return errorArr;
   }
   
   this.deleteBookingRequest = function(bookingHandson,index,amount){
       var data = bookingHandson.getData();
      var deleteList = [];
       for(var i=index;i<index+amount;i++){
           if(data[i].approvedBy != 'Y'){
               deleteList.push(data[i]);    
           }
           else{
               deleteList = [];
           }
       }
       console.log(deleteList);
       return deleteList;
   }

  this.checkValidStack = function(stackList,hansonstackList){
      var isValid = true;
      for(var stack in stackList ){
          var cellvalue = stackList[stack].toUpperCase().trim();
          isValid = hansonstackList.indexOf(cellvalue)>-1 ? true : false;
          if(!isValid){break;}
      }
      if(isValid){
          var sorted_arr = stackList.sort();
          for (var i = 0; i < stackList.length - 1; i++) {
              if (sorted_arr[i + 1] == sorted_arr[i]) {
                  isValid = false;
                  break;
              }
          }
      }
      return isValid;
  }
 this.getBookingJson = function(){
     var json = {
         mlo : '',
         pol : '',
         pod : '',
         fpod : '',
         portCode : '',
         slotShortName : '',
         subslotShortName : '',
         m20 : 0,
         m40 : 0,
         m45 : 0,
         d20 : 0,
         d40 : 0,
         d45 : 0,
         r20 : 0,
         r40 : 0,
         oog20 : 0,
         oog40 : 0,
         ri20 : 0,
         ri40 : 0,
         flexi20 : 0,
         flexi40 :0,
         im51_20 : 0,
         im51_40 : 0,
         oogsl : 0,
         totTues : 0,
         weight : 0,
         mh40 : 0,
         dh40 : 0,
         rh40 : 0,
         di20 : 0,
         di40 : 0,
         mi20 : 0,
         mi40 : 0,
         remarks : '',
         wo : '',
         stack : '',
         invoiceToShort : '',
         billingTerms :'',
         imCharge : '',
         shipment : '',
         special : '',
         approvedBy : ''

     };
     return json;
 }


      this.getColHeaders = function() {
          var header = [ 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'FLEXI 20', 'FLEXI 40', 'IM51 20', 'IM51 40', 'SLOT LOSS', 'TOTAL TEUS', 'WEIGHT', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'SPECIAL CONDITIONS','BILLING TERMS', 'REMARKS', 'WO', 'INVOICE TO', 'IM CHARGE', 'SHIPMENT' ];
          return header;
      }  
  this.getColWidths = function(){
      return [ 100, 130, 90, 90, 90, 120, 120, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 70, 70, 70, 70, 70, 90,70, 40, 40, 40, 40, 40, 40, 40,120, 80, 80, 80,80,80,150];
  }

  this.loadSelectedPol = function(bookingHandson,selectedPol){
      var data = bookingHandson.getData();

      for(var i=0;i<data.length;i++){
          var rowObj = data[i];
          if(rowObj.totTues ==0 || rowObj.totTues == null){
              rowObj.pol = selectedPol;
          }
      }
      bookingHandson.loadData(data);
     return data;
  }

  // Removed
    this.loadSelectedPod = function(bookingHandson,selectedPod){
        var data = bookingHandson.getData();

        for(var i=0;i<data.length;i++){
            var rowObj = data[i];
            if(rowObj.totTues == 0 || rowObj.totTues == null){
                rowObj.pod = selectedPod;
                var res = selectedPod.split("-");
                rowObj.fpod = res[1];
                console.log(res[1]);
            }
        }
        bookingHandson.loadData(data);
        return data;
    }

    this.filterPolPodBased = function(bookingHandson,selectedPol,selectedPod,$filter){
        totalBookingData = angular.copy(bookingHandson.getData());
        var data = angular.copy(totalBookingData);
       if(selectedPol !=null){
        var polBasedFilteredList =  $filter('filter')(data, { pol: selectedPol }, true);
           if(polBasedFilteredList.length > 0 ){
               bookingHandson.loadData(polBasedFilteredList);
           }
       }
       else if(selectedPod !=null){
        var podBasedFilteredList = $filter('filter')(data, { pod: selectedPod }, true);
           if(podBasedFilteredList.length > 0){
               bookingHandson.loadData(podBasedFilteredList);
           }
       }
       else if(selectedPol !=null && selectedPod !=null){
           var filteredList = $filter('filter')(data, { pol: selectedPol,pod: selectedPod }, true);
           if(filteredList.length > 0){
               bookingHandson.loadData(filteredList);
           }
       }
    }
    
    this.filterSlotBased = function(bookingHandson,slot,$filter){
        if(totalBookingData.length ==0){
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = angular.copy(totalBookingData);
        if(slot!=""){
            var filteredList = $filter('filter')(data, { slotShortName: slot}, true);
            if(filteredList.length > 0){
                bookingHandson.loadData(filteredList);
            }else{
                bookingHandson.loadData([]);
            }
        } 
    }
    
    this.loadUnFilteredList = function(bookingHandson,$filter){
        if(totalBookingData.length == 0){
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = angular.copy(totalBookingData);
        for(var index in data){
            if(typeof data[index].bookingDetailId ==="undefined"){
                data[index]["bookingDetailId"] = null;
            }
        }
        var tempBookedList = angular.copy(bookingHandson.getData());
        for(var i=0;i<tempBookedList.length;i++){
            var rowObj = tempBookedList[i];
            if(rowObj.totTues == null || rowObj.totTues==0 && rowObj.mlo !=null){
                    rowObj.totTues = this.getBookingTotalTues(bookingHandson,i);
                    bookingHandson.setDataAtRowProp(i, 'totTues', rowObj.totTues, 'loadData');
            }
            var filteredObj = $filter('filter')(data, { bookingDetailId:rowObj.bookingDetailId }, true)[0];
            if(filteredObj !=undefined && rowObj.totTues != null && rowObj.bookingDetailId !=null){
            var index=data.indexOf(filteredObj);
            totalBookingData[index] = rowObj;
            }
            else if(rowObj.totTues !=null && rowObj.mlo !=null && rowObj.pol !=null && rowObj.pod !=null && rowObj.mlo !='' && rowObj.pol !='' && rowObj.pod !=''){
                var filterObj = $filter('filter')(data, { totTues:null }, true)[0];
                if(filterObj==undefined){var filterObj = $filter('filter')(data, { totTues:0,mlo:"" }, true)[0];}
                var index=data.indexOf(filterObj);
                if(rowObj.bookingDetailId ==null && rowObj.totTues !=0){
                    var tempIndex = angular.copy(index);
                     filterObj = $filter('filter')(data, { bookingDetailId:null,mlo: rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod }, true)[0];
                   //  if(filterObj == undefined){ filterObj = $filter('filter')(data, { bookingDetailId:undefined,mlo: rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod }, true)[0];}
                     index=data.indexOf(filterObj);
                     if(index > -1){
                         totalBookingData[index] = rowObj;
                         data[index] = rowObj;
                     }
                     else{
                        if(tempIndex > -1 ){
                            totalBookingData[tempIndex] = rowObj;
                            data[tempIndex].totTues = 0;
                            data[tempIndex].mlo = rowObj.mlo;
                        }else{
                            totalBookingData.push(rowObj);
                        }
                     }
                }
                else if(index > -1 && rowObj.totTues !=0 || rowObj.mlo !=null){
                    filterObj = $filter('filter')(data, { bookingDetailId:null,mlo: rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod }, true)[0];
                   // if(filterObj == undefined){ filterObj = $filter('filter')(data, { bookingDetailId:undefined,mlo: rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod }, true)[0];}
                    index=data.indexOf(filterObj);
                    if(index>-1){
                        totalBookingData[index] = rowObj;
                    }else{
                        totalBookingData.push(rowObj);
                    }
                }else {
                    totalBookingData.push(rowObj);
                }
            }
        }
        bookingHandson.loadData(totalBookingData);
    }
    this.saveDraft = function(object) {
        var vesselData = $q.defer();
        
        var myURL = 'prov/booking/request/add';
        $http({
            url : myURL,
            data : object,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json', 
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            console.log(" chech draft data");
            console.log(data);
            vesselData.resolve(data);
        }).error(function(data) {
        });
    return vesselData.promise;
    }
    this.clearDeleteRecords =function(bookingHandson,position,amount){
        if(totalBookingData.length == 0){
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        totalBookingData.splice(position,amount);   
    }
    
    this.getPolBasedBookings = function(bookingFilter){
        var bookingData = $q.defer();
        $http.post('prov/booking/request/polBasedVoyage', bookingFilter).success(function(bookResultBean) {
            if (bookResultBean.success = true) {
                bookingData.resolve(bookResultBean);
            } else {
                bookingData.reject;
            }
        }).error(function(data) {
            bookingData.reject;
        });
        return bookingData.promise;
    }

});

app.factory('provService', function($http) {
    var objectValue = {};
    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    }
});

(function(Handsontable){

    Handsontable.editors.AutocompleteEditor.prototype.updateChoicesList = function(choices){
        var queryVal = '';
        if(this.getValue().indexOf(',') > -1){queryVal = this.getValue().split(",").pop();}else{queryVal = this.getValue();}
        var pos = Handsontable.Dom.getCaretPosition(this.TEXTAREA),
            endPos = Handsontable.Dom.getSelectionEndPosition(this.TEXTAREA);

        var textPos = Handsontable.Dom.getCaretPosition(this.TEXTAREA);
        pos = this.TEXTAREA.value.indexOf(',') > -1 ? 0 : pos;

        var currentCellValue  = !queryVal.trim() ? '' : queryVal ;
        console.log(currentCellValue);
        var orderByRelevance = Handsontable.editors.AutocompleteEditor.sortByRelevance(currentCellValue.trim(), choices, this.cellProperties.filteringCaseSensitive);
        var highlightIndex;

        /* jshint ignore:start */
        if (this.cellProperties.filter != false) {
            var sorted = [];
            for(var i = 0, choicesCount = orderByRelevance.length; i < choicesCount; i++) {
                sorted.push(choices[orderByRelevance[i]]);
            }
            highlightIndex = 0;
            choices = sorted;
        }
        else {
            highlightIndex = orderByRelevance[0];
        }
        /* jshint ignore:end */
        this.choices = choices;

        this.htEditor.loadData(Handsontable.helper.pivot([choices]));

        this.updateDropdownHeight();
        if (this.cellProperties.strict === true) {
            this.highlightBestMatchingChoice(highlightIndex);
        }

        this.instance.listen();
        this.TEXTAREA.focus();
        Handsontable.Dom.setCaretPosition(this.TEXTAREA, textPos, (pos != endPos ? endPos : void 0));
    }

    Handsontable.editors.AutocompleteEditor.prototype.queryChoices = function(query){

        this.query = query.indexOf(',') > -1 ? '':query;
        query = this.query.trim();

        if (typeof this.cellProperties.source == 'function'){
            var that = this;

            this.cellProperties.source(query, function(choices){
                that.updateChoicesList(choices);
            });
        } else if (Array.isArray(this.cellProperties.source)) {

            var choices;
            if(!query || this.cellProperties.filter === false){
                choices = this.cellProperties.source;
            } else {

                var filteringCaseSensitive = this.cellProperties.filteringCaseSensitive === true;
                var lowerCaseQuery = query.toLowerCase().trim();

                choices = this.cellProperties.source.filter(function(choice){

                    if (filteringCaseSensitive) {
                        return choice.indexOf(query) != -1;
                    } else {
                        return choice.toLowerCase().indexOf(lowerCaseQuery) != -1;
                    }

                });
            }
            this.updateChoicesList(choices);
        } else {
            this.updateChoicesList([]);
        }

    };
}(Handsontable))
