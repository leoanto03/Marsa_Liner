/**
 * jv Agreement List page
 */
app.controller('jvAgreementListCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$state) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getJVAgreementListUtil = function(limit, offset) {
        var start = new Date().getTime();
        
        var url = 'app/jvAgreement/jvalist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushJVAgreementListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    };
    $scope.pushJVAgreementListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lJointVentureAgreementBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lJointVentureAgreementBean);

        }
    };
    $scope.getJVAgreementListUtil();
    
    $scope.add = function() {        
        $state.go('app.finance.transaction.jvaccounts.jvagreement.add');
    };
    $scope.editRowBtn=function(jvAgreementNo){
       $location.url('/transaction/jvaccounts/jvagreement/add?jvAgreementNo='+jvAgreementNo);
    }
});

app.controller("jvAgreementViewCtrl", function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$compile,$stateParams){
    
  
    $scope.jvAgreementModelData = {
            jvPartner : [], jvPartnerCode : '', jvPartnerName : '', jvPartnerShortName:'', jvTypes : 'CRP',jvSharePercent:[], percentageOfShare:'', 
            jvVesselCode:'', jvVessel : [], voyage : [],  jvVoyageCode:'', 
            commencementDate:'', completionDate:'', jvRemarks:'', jvagreetables: []
    };
    
    
});

/**
 * jv Agreement Form
 */
app.controller("jvAgreementAddCtrl", function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$compile,$stateParams){
    
    
    $scope.dataLoopCount = 0;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;   
    $scope.edit =false;
    $scope.jvPartnerList=[{select:false}];
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.containerTypeList=[];
    $scope.jvAgreementModelData = {
            jvPartner : [], jvPartnerCode : '', jvPartnerName : '', jvPartnerShortName:'', jvTypes : 'CRP',jvSharePercent:[], percentageOfShare:'', 
            jvVesselCode:'', jvVessel : [], voyage : [],  jvVoyageCode:'', 
            commencementDate:'', completionDate:'', jvRemarks:'', jvagreetables: []
    };
    $scope.jvAgreementModelPercentData={
            percentageOfShare:''
    }
    
    
    
    var jvAgreementNo=$location.search().jvAgreementNo;
    $http.get('app/jvAgreement/getJvAgreementDetailViewDatas?jvAgreementNo='+jvAgreementNo).success(function(data) {
        $scope.jvAgreementModelData = data;
        $scope.jvAgreementModelData.jvPartner = data.jvPartner1;
        $scope.temp = [];
debugger;
        for (var i = 0; i < $scope.jvAgreementModelData.jvPartner.length; i++) {
            var data1 = {};
            data1['id'] = $scope.jvAgreementModelData.jvPartner[i];
            data1['name'] = $scope.jvAgreementModelData.jvPartner[i];
            data1['jvPartnerShortName'] = $scope.jvAgreementModelData.jvPartner[i];
            $scope.temp.push(data1);
         
        }
        $scope.jvAgreementModelData.jvPartner = $scope.temp;
        $scope.jvPartnerList = $scope.jvAgreementModelData.jvPartner;
        console.log("temp")
        console.log( $scope.jvAgreementModelData.jvPartner)
 
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.
            $("#txtJVPartner").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                  $("#shareOfJVCodeDiv").empty();
                  angular.forEach($scope.jvAgreementModelData.jvPartner, function (item, key) {
                      if($scope.jvAgreementModelData.jvPartner.length>0){
                          if($scope.jvAgreementModelData.jvPartner[key]!=undefined){
                              var jvPartName = $scope.jvAgreementModelData.jvPartner[key].jvPartnerShortName;
                              //var jvPartCode = $scope.jvAgreementModelData.jvPartner[key].jvPartnerCode;
                           //   $scope.createPercentOfShareForJVPartner(jvPartCode,jvPartName,key);
                          }
                      }else{
                          $("#shareOfJVCodeDiv").html('');
                      }
                  });
                }
              });
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            
         }, 2, false);  
    }).error(function(data) {
    });
    
    
   /* 
    * angular multielect dropdown - properties
    * 
    * $scope.jvPartnerSearch= {enableSearch: true,showCheckAll:false,showUncheckAll:false};
    * */
    
    
    /**
     * Datepicker ***********************************************************************************************
     */
    $('#commencementDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    $('#completionDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) { dd = '0' + dd }
    if (mm < 10) { mm = '0' + mm }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.jvAgreementModelData.commencementDate = today;
    $scope.jvAgreementModelData.completionDate = today;
      
    /**
     * dropdown values ***********************************************************************************************
     */
  
    var sJVPercentageHtml="";
    $scope.getDropdownValues = function(){ //initialise
        $http.get('app/jvAgreement/getJVPartnerList').success(function(datas) {
            $scope.jvPartnerList = datas;
            console.log("$scope.jvPartnerList::::::::::::::::::::::::::::::");         
            console.log($scope.jvPartnerList);
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtJVPartner option:selected").each(function (index, option) { 
                    option.remove();                     
                }); 
                
                $("#txtJVPartner").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                      $("#shareOfJVCodeDiv").empty();
                      var jvpCodes = "", jvpShortNames="";
                      angular.forEach($scope.jvAgreementModelData.jvPartner, function (item, key) {                         
                          if($scope.jvAgreementModelData.jvPartner.length>0){
                              if($scope.jvAgreementModelData.jvPartner[key]!=undefined){
                                  var jvPartName = $scope.jvAgreementModelData.jvPartner[key].jvPartnerShortName;
                                  var jvPartCode = $scope.jvAgreementModelData.jvPartner[key].jvPartnerCode;
                                  $scope.createPercentOfShareForJVPartner(jvPartCode,jvPartName,key);     
                                  
                                  if(jvpCodes=="" && jvpShortNames==""){
                                      jvpCodes = $scope.jvAgreementModelData.jvPartner[key].jvPartnerCode;
                                      jvpShortNames = $scope.jvAgreementModelData.jvPartner[key].jvPartnerShortName;
                                      
                                  }else{
                                      jvpCodes +=","+ $scope.jvAgreementModelData.jvPartner[key].jvPartnerCode;
                                      jvpShortNames +=","+ $scope.jvAgreementModelData.jvPartner[key].jvPartnerShortName;
                                  }       
                                  $scope.jvAgreementModelData.jvPartnerCode = jvpCodes;
                                  $scope.jvAgreementModelData.jvPartnerShortName = jvpShortNames;
                              }                             
                          }else{
                              $("#shareOfJVCodeDiv").html('');
                          }
                          
                      });
                    }
                  });
                
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 2, false);
              
                //$("button#multiselect-button").attr('class','width_100');
            }).error(function(datas) {
            });

        //get Vessel List
        $http.get('app/jvAgreement/getVesselList').success(function(datas) {
            console.log("datas::::::::::::::::::::::::vesselList::::::::::");
            console.log(datas);
                    $scope.vesselList = datas;
                    $timeout(function() { // You might need this timeout to be sure its run after DOM render.                
                        $("#txtJVVessel").multiselect({
                            maxHeight: 200,
                            includeSelectAllOption: true,
                            selectAllText: 'Select All',
                            enableFiltering: true,
                            enableCaseInsensitiveFiltering: true,
                            filterPlaceholder: 'Search',
                            onChange: function(element, checked) {
                               var vesselCodes="";
                              if($scope.jvAgreementModelData.jvVessel.length>0){                                  
                                  angular.forEach($scope.jvAgreementModelData.jvVessel, function (item, key) {
                                      if(vesselCodes==""){
                                          vesselCodes = $scope.jvAgreementModelData.jvVessel[key].vesselCode;
                                      }else{
                                          vesselCodes +=","+ $scope.jvAgreementModelData.jvVessel[key].vesselCode;
                                      }       
                                      $scope.jvAgreementModelData.jvVesselCode = vesselCodes;
                                  });
                              }else{
                                  $scope.voyageList = [];
                                  $scope.voyageList = 'Select';
                                  $("#txtVoyage").empty();
                                  $scope.fetchVoyageListNoData();
                              }
                              $scope.fetchVoyageList(vesselCodes);
                            }
                        });
                        $("#txtJVVessel").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                    }, 2, false);                
           }).error(function(datas) {
        });
               
        $scope.fetchVoyageListNoData = function(){         
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.  
                //   $("#txtVoyage").append('<option value="select">Select</option>');              
                $("#txtVoyage").multiselect({
                    maxHeight: 200,                    
                  });
                $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
             }, 2, false);
             
        }
        $scope.fetchVoyageListNoData();
    } //getDropdownValues - End 
    $scope.getDropdownValues(); //declared 
    
    
      /**
       * create new field for 'Percentage of Share for JV Name' ********************************
       */
    $scope.jvLabelName= []; $scope.jvLabelCode= []; 
    $scope.createPercentOfShareForJVPartner= function(jvCode,jvName,key){        
        $scope.jvLabelName[key] = jvName;
        $scope.jvLabelCode[key]= jvCode;
        sJVPercentageHtml='<div class="form-group width_50 pull-left" ng-model="jvAgreementModelData.jvSharePercent" id="shareOfJVName_'+key+'">'+
                              '<label class="col-md-2 width_40 control-label" ng-model="jvLabelName['+key+']" >'+jvName+'</label>'+
                              '<div class="col-md-4 padding-left-5 padding-right-5">'+
                                  '<input type="text" class="form-control col-md-2" id="percentOfshare" name="percentOfshare" '+
                                    'ng-model="jvAgreementModelPercentData.percentageOfShare'+key+'" '+ 
                                    'ng-blur="pushJVShareToModelData(jvAgreementModelPercentData.percentageOfShare'+key+',jvLabelCode,jvLabelName,'+key+')" />'+                                    
                              '</div>'+
                              '<span class="width_5 pull-left line-height-30">%</span>'+
                          '</div>';       
        
        $("#shareOfJVCodeDiv").append($compile(sJVPercentageHtml)($scope));        
    }
    
    
    $scope.pushJVShareToModelData = function(jvShare,jvCode,jvName, ui){
        var object = new Object();
        object.jvCode = jvCode[ui];
        object.jvName = jvName[ui];
        object.jvShare = jvShare;
        
        angular.forEach($scope.jvAgreementModelData.jvSharePercent, function (row, index) {
            if(row.jvName ==jvName[ui]){
                $scope.jvAgreementModelData.jvSharePercent.splice(index, 1);
            }
        });
        
        $scope.jvAgreementModelData.jvSharePercent.push(object);
    }
   
   
    /**
     * fetch voyage list with vessel code
     */
    $scope.fetchVoyageList = function(vesselCodes){
      
        if(vesselCodes!="" && vesselCodes!=undefined && vesselCodes!=null){
            $http.get('app/commonUtility/voyageList?vesselCode='+vesselCodes).success(function(datas) {            
                
                if(datas.length>0){
                    $scope.voyageList = datas;                    
                }else{
                    $scope.voyageList = [];
                    $scope.voyageList = 'Select';
                }              
                
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                    $("#txtVoyage").multiselect('destroy');                    
                    $("#txtVoyage").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {

                            var voyageCodes="";
                           if($scope.jvAgreementModelData.voyage.length>0){   
                               angular.forEach($scope.jvAgreementModelData.voyage, function (item, key) {
                                   if(voyageCodes==""){
                                       voyageCodes = $scope.jvAgreementModelData.voyage[key].id;
                                   }else{
                                       voyageCodes +=","+ $scope.jvAgreementModelData.voyage[key].id;
                                   }       
                                   $scope.jvAgreementModelData.jvVoyageCode = voyageCodes;
                               });                                  
                           }else{                              
                               $scope.jvAgreementModelData.jvVoyageCode = '';
                           }
                        }
                      });
                    $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                 }, 2, false);                
            }).error(function(datas) {
            });
        }else{
            debugger;
            $("#txtVoyage").multiselect('destroy');  
            $("#txtVoyage").multiselect({
                maxHeight: 200,                    
              });
            $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
    }
    
  
    
    $scope.getOptionId = function(option) {
        return option.id;
    };
    
    $scope.getVesselOptionId = function(option) {
        return option.id;
    };
    $scope.getVoyageOptionId = function(option) {
        return option.id;
    };
    
    
    
    $scope.loadJVAgreeDetailTable = function() {
        var jvagreetable = {};    
        
        jvAgrTblRow = {
            select : '', fromPort : '', toPort :'', tuesAllocation: '', weightAllocation : '', legSelection : 'select', containerChargesData : []
        };
        $scope.jvAgreementModelData.jvagreetables.push(jvAgrTblRow);
        
        
        $http.get('app/TransQuot/getPort').success(function(datas) {
            
            if(datas.length>0){
                $scope.fromPortList = 'Select';
                $scope.fromPortList = [];
                $scope.fromPortList = datas;
                $scope.toPortList = 'Select';
                $scope.toPortList = [];
                $scope.toPortList = datas;    
            }else{
                $scope.fromPortList = 'Select';
                $scope.fromPortList = [];
                $scope.toPortList = 'Select';
                $scope.toPortList = [];
            }
            
        }).error(function(data) {
        });
        
        $http.get('app/jvAgreement/getContainer').success(function(datas) {
            $scope.containerTypeList = datas;            
        }).error(function(data) {
        });
        
        $timeout(function() {
            showTypeOfContainerCharges("0", 'jvAgreeHandsonTbl');
            $("#jvHandsonDiv .wtHolder").css('height','70px');
            $("#jvHandsonDiv .wtHolder").find('.wtHider').css('height','70px');
            $("#jvHandsonDiv .wtHolder").find('.wtHider').css('overflow-y','hidden');            
            $("#jvHandsonDiv .wtSpreader").css('height','70px');            
            
        },500);
       // $(".table-responsive").css('overflow','hidden');
        
    }    
    
    //addRow
    $scope.addJVAgreeDtlRow = function(tables) {
        
        var len = tables.length;
        var table = {
                select : '', fromPort : '', toPort :'', tuesAllocation: '', weightAllocation : '', legSelection : 'select', containerChargesData : []
        };
        tables.push(table);

                 $timeout(function() {
                    var ln = len - 1;                    
                    showTypeOfContainerCharges(len, 'jvAgreeHandsonTbl');
                    $("#jvHandsonDiv .wtHolder").css('height','70px');
                    $("#jvHandsonDiv .wtHolder").find('.wtHider').css('height','70px');
                    $("#jvHandsonDiv .wtHolder").find('.wtHider').css('overflow-y','hidden');            
                    $("#jvHandsonDiv .wtSpreader").css('height','70px');   
                }, 1000);

    };

    //removeRow
    $scope.removeJVAgreeDtlRow = function(table) {
        debugger;
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;            
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.jvAgreementModelData.jvagreetables = $scope.tablerow;
    };
    $scope.loadJVAgreeDetailTable();
    
    
    /***
     * container charges in Handson tbl ***************************************************************************
     *    colHeaders : [  "M20", "M40", "M45", "D20", "D40", "D45","R20","R40", "OOG20", "OOG40", "RI20", "RI40",
                                "MH40","DH40","RH40","DI20" ,"DI40","OOG SLOT","20's","40's","Grand Total","Cost Per Teu"],
     */
    $scope.buildJVHandsonHeader =function(){
        $('table.htCore thead').html('');
     
        $('table.htCore thead').append('<tr>'+
                '<tr><th colspan=12> Type Of Containers</th>'+
                '<th style="width:30px;">MH40</th>'+
                '<th> DH40</th>'+
                '<th>RH40</th>'+
                '<th>DI20</th>'+
                '<th>DI40</th>'+
                '<th>OOG SLOT</th>'+
                '<th>20s</th>'+
                '<th>40s</th>'+
                '<th>Grand Total</th>'+
                '<th>Cost Per Teu</th>'+                
               +'</tr>');
        $('table.htCore thead').append('<tr>'+
                '<tr><th>M20</th><th>M40</th><th>M45</th><th>D20</th>'+
                '<th>D40</th><th>D45</th><th>R20</th><th>R40</th><th>OOG20</th><th>OOG40</th><th>RI20</th><th>RI40</th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '<th></th>'+
                '</tr>'); 
    }
    
   
   function showTypeOfContainerCharges(index, handsontable) {
        var myData = [];
        for (var i = 1; i <= 1; i++) {
            var json = {m20 : 0, m40 : 0, m45 : 0, d20 : 0, d40 : 0, d45 : 0, r20 : 0, r40 : 0, oog20 : 0, oog40 : 0, ri20 : 0, ri40 : 0, mh40 : 0, 
                dh40 : 0, rh40 : 0, di20 : 0, di40 : 0, oogSlot : 0, con20s : 0, con40s : 0, grandTotal : 0.0, costPerTue : 0};
            myData.push(json);
        }
        var handsonCol= [                 
                         {data : 'm20',type : 'numeric'},
                         {data : 'm40',type : 'numeric'},
                         {data : 'm45',type:'numeric'},
                         {data : 'd20',type : 'numeric'},
                         {data : 'd40',type : 'numeric'},
                         {data : 'd45',type:'numeric'},
                         {data : 'r20',type : 'numeric'},
                         {data : 'r40',type : 'numeric'},
                         {data : 'oog20',type:'numeric'},
                         {data : 'oog40',type:'numeric'},
                         {data : 'ri20',type:'numeric'},
                         {data : 'ri40',type:'numeric'},
                         
                         {data : 'mh40',type:'numeric'},
                         {data : 'dh40',type:'numeric'},
                         {data : 'rh40',type:'numeric'},
                         {data : 'di20',type:'numeric'},
                         {data : 'di40',type:'numeric'},
                         {data : 'oogSlot',type:'numeric'},
                         {data : 'con20s',type:'numeric'},
                         {data : 'con40s',type:'numeric'},
                         {data : 'grandTotal',type:'numeric',readOnly:true},
                         {data : 'costPerTue',type:'numeric'}                 
                       ];
            var jvHandSonTbl = $("#" + handsontable + "" + index).handsontable({
                data : myData,
                //fixedColumnsLeft : 3,
                //manualColumnFreeze : true,
                stretchH : 'all',
                contextMenu : false,
                nativeScrollbars : true,
                autoWrapRow:true,
                formulas : true,
                                
               /* colHeaders : [  "M20", "M40", "M45", "D20", "D40", "D45","R20","R40", "OOG20", "OOG40", "RI20", "RI40",
                                "MH40","DH40","RH40","DI20" ,"DI40","OOG SLOT","20's","40's","Grand Total","Cost Per Teu"],*/
                colWidths : [ 30, 30, 30, 30, 30, 30, 30, 30, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 20, 20, 60, 60 ],
                columns : handsonCol,
              afterInit : function(){
                  $scope.buildJVHandsonHeader();
              }, 
              afterChange : function(change, source) {
                    $scope.buildJVHandsonHeader();                 
                    if (source === 'loadData') {
                        return;
                    } else {
                        var selectedColumn = change[0];
                        var selectedRowNum=selectedColumn[0];
                        var colIndex=selectedRowNum+1;
                        
                        if(selectedColumn[1] == "m20" || selectedColumn[1] == "d20" || selectedColumn[1] == "r20" || selectedColumn[1] == "oog20" || 
                           selectedColumn[1] == "ri20" || selectedColumn[1] == "m40" || selectedColumn[1] == "m45" || selectedColumn[1] == "d40" || 
                           selectedColumn[1] == "d45" || selectedColumn[1] == "r40" || selectedColumn[1] == "oog40" || selectedColumn[1] == "ri40" ||
                           selectedColumn[1] == "mh40" || selectedColumn[1] == "dh40" || selectedColumn[1] == "rh40" || selectedColumn[1] == "di20" ||
                           selectedColumn[1] == "di40"){
                            calculationForContainerCharges(handsontable,index,selectedRowNum,selectedColumn, colIndex);
                        }
                    }                   
              },                
              tabMoves : function(row, col, event) {
                  var selec = $('#' + handsontable + '' + index).handsontable('getSelected');
                  var lastRow = $('#' + handsontable + '' + index).handsontable('countRows') - 1;
                  var lastCell = $('#' + handsontable + '' + index).handsontable('getCell',lastRow, 0);               
                  
                  return {
                      row : parseInt($("#"+handsontable+''+index).handsontable("getData").length),
                      col : 1
                  }
              }   
                
            });
            
        /**
         * calculate the container charges
         */
        function calculationForContainerCharges(handsontable,index,selectedRowNum,selectedColumn, colIndex){
            debugger;
            var M20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'm20');
            var M40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'm40');
            var M45= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'm45');
            var D20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'd20');
            var D40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'd40');
            var D45= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'd45');
            var R20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'r20');
            var R40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'r40');
            var OOG20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'oog20');
            var OOG40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'oog40');
            var RI20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'ri20');
            var RI40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'ri40');
            
            var MH40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'mh40');
            var DH40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'dh40');
            var RH40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'rh40');
            
            var DI20= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'di20');
            var DI40= $('#' + handsontable + '' + index).handsontable("getDataAtRowProp", selectedRowNum, 'di40');
            
            var twentys=0, fortys=0,tw=0,fw=0,grandTotal=0;
            
            tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 
            1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 
            1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 
            1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 
            1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20));            
            
            fw =  2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 
                    2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 
                    2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 
                    2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 
                    2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 
                    2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 
                    2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
           
            var totalM40andM45 = (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) +  (isNaN(parseInt(M45)) ? 0 : parseInt(M45));
            var totalD40andD45 = (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) +  (isNaN(parseInt(D45)) ? 0 : parseInt(D45));
            
            if(totalM40andM45< MH40){
                logger.logError("MH40 value should be less than or equal to the sum of M40 and M45");                
                $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'mh40', '');
            }if(totalD40andD45<DH40){
                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45");                
                $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'dh40', '');
            }if(R40<RH40){
                logger.logError("RH40 value should be less than or equal to R40");
                $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'rh40', '');
            }if(D20<DI20){
                logger.logError("D40 value should be less than or equal to the DI20");
                $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'di20', '');
            }if(totalD40andD45<DI40){
                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45");
                $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'di40', '');
            }
            
            twentys += tw;
            fortys += fw;
            grandTotal = twentys+fortys;
            $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'con20s', twentys);
            $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'con40s', fortys);
            $('#' + handsontable + '' + index).handsontable('setDataAtRowProp', selectedRowNum, 'grandTotal', grandTotal);            
        }
        
        
        /**
         * save functionality with validation **********************************************************************************
         */
        $scope.submit = function(jvAgreementForm){
            $scope.save();
        }
        $scope.save= function(){
            
            $scope.jvAgreementModelData.commencementDate = $("#txtCommencementDate").val();
            $scope.jvAgreementModelData.completionDate = $("#txtCompletionDate").val();
            
            angular.forEach($scope.jvAgreementModelData.jvagreetables, function(row, index) {
                var gtdata =  JSON.stringify($("#jvAgreeHandsonTbl" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                //row['jvAgreeHandsonTbl' + index] = gtJSON;
                row.containerChargesData = gtJSON;
            });       
                    
            if($scope.edit==false){
                
                $http.post('app/jvAgreement/save', $scope.jvAgreementModelData).success(function(result) {
                    console.log("result:::::::app/jvAgreement/save:::::::::::");
                    console.log(result);
                    if(result) {
                        logger.logSuccess("Saved successfully!");
                        $location.path('/transaction/jvaccounts/jvagreement/list');
                    } else {
                        logger.logError("JV Agreement Code Already Exist!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            }
        }
        
      }  
     
    
    
    
    
    
    $scope.cancel = function(){
        $state.go('app.finance.transaction.jvaccounts.jvagreement.list');
    };
});



