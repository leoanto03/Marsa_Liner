'use strict';
app.factory('THIRDPARTYVOYAGEADD', function($http, $q, logger) {
    var THIRDPARTYVOYAGEADD = new Object();
    THIRDPARTYVOYAGEADD.getThirdPartyHeaderList = function(formCode,voyageId) {
        var vesselData = $q.defer();
        var url='voyage/thirdPartyVoyage/addThirdPartyHeaderList?formCode='+formCode+'&voyageId='+voyageId;
        $http.post(url).success(function(ThirdPartyVoyageResultBean) {
            if (ThirdPartyVoyageResultBean.success = true) {
                vesselData.resolve(ThirdPartyVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return vesselData.promise;
    }
    
    THIRDPARTYVOYAGEADD.getServiceList = function(thirdPartyHeader){
        var serviceData=$q.defer();
        $http.post('voyage/thirdPartyVoyage/getServiceList',thirdPartyHeader).success(function(ThirdPartyVoyageResultBean){
            if (ThirdPartyVoyageResultBean.success = true) {
                serviceData.resolve(ThirdPartyVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return serviceData.promise;
    }
    
    THIRDPARTYVOYAGEADD.getVoyageDtlList = function(thirdPartyHeader){
        var voyageDtlData=$q.defer();
        $http.post('voyage/thirdPartyVoyage/getVoyageDtlList',thirdPartyHeader).success(function(ThirdPartyVoyageResultBean){
            if(ThirdPartyVoyageResultBean.success == true){
                voyageDtlData.resolve(ThirdPartyVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logErroe("Error Please Try Again");
        })
        return voyageDtlData.promise;
    }
    
    THIRDPARTYVOYAGEADD.getEditThirdPartyHeaderList = function(thirdPartyHeader){
        var editVoyageHeaderData=$q.defer();
        $http.post('voyage/thirdPartyVoyage/getEditThirdPartyHeaderList',thirdPartyHeader).success(function(ThirdPartyVoyageResultBean){
            if(ThirdPartyVoyageResultBean.success == true){
                editVoyageHeaderData.resolve(ThirdPartyVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logError("Error Please Try Again");
        })
        return editVoyageHeaderData.promise;
    }
    
    THIRDPARTYVOYAGEADD.getEditVoyageDtlList =function(thirdPartyHeader){
        var editVoyageDtlData=$q.defer();
        $http.post('voyage/thirdPartyVoyage/getEditVoyageDtlList',thirdPartyHeader).success(function(ThirdPartyVoyageResultBean){
            if(ThirdPartyVoyageResultBean.success == true){
                editVoyageDtlData.resolve(ThirdPartyVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logError("Error Please Try Again");
        })
        return editVoyageDtlData.promise;
    }
    return THIRDPARTYVOYAGEADD;

})
app.controller('thirdPartyAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, THIRDPARTYVOYAGEADD, $state, sharedProperties,$timeout,validationService) {
    $scope.vesselList = [];
    $scope.vesselList1 = [];
    $scope.companyList = [];
    $scope.serviceList = [];
    $scope.activityTypes = [];
    $scope.handsonData=[];
    $scope.startportList=[];
    $scope.endPortList=[];
    $scope.distanceList=[];
    $scope.handsonCol=[];
    $scope.mergeCells = [];  
    $scope.voyageMergeCells = [];  
    $scope.vesselMergeCells = [];
    $scope.addRowIndex =[];
    $scope.mloShortNameList=[];
    $scope.addNewRowIndex ='';
    $scope.speed='14';
    $scope.totalPortStayTime='0';
    $scope.totalSteamingTime='0';
    $scope.totalVoyageTime='0';
    $scope.isEdit=false;
    $scope.isView=false;
    var isRender = true;
    var checkboxIndex=1;
    $scope.voyagecheck=false;
    $scope.flagIsExits = false;

    var formCode = $('#form_code_id').val();
  
    
    $scope.hourExp=/^[0-9]{1,10}$/;
     $scope.minExp= /^([0-5][0-9])$/;
    $scope.speedExp=/^[0-9]{1,10}$/;
        $scope.thirdPartyHeader ={
      voyageId:'',
      companyCode:'',
      vesselCode:'',
      vesselCode1:'',
      schStartDate:'',
      portCost:0,
      miscCost:0,
      gobunkerCost:0,
      sectorId:'',
      schEndDate:'',
      hireCost:0,
      otherExpenses:0,
      reasonId:'',
      activityeId:'',
      foBunkerCost:0,
      vlsfobunkerCost:0,
      lsmgobunkerCost:0,
      agencyCost:0,
      proformaInsurance:0,
      proformaDays:'',
      proformaHours:'',
      proformaMins:'',
      mloshortName:'',
      charterLiability:0,
      awrp:0,
      addComm:0,
      ewri:0,
      isFirstVoyage:'N',
      picfinalizingPQ : '',
      isLastVoyage:'Y'
    };
        
                
       /* $scope.$watchCollection('[thirdPartyHeader.vesselCode, thirdPartyHeader.sectorId,thirdPartyHeader.schStartDate]', function(newValue,oldValue)  {
            $scope.thirdPartyHeader.voyageNo = ''
            $scope.voyageList = [];
            if($scope.thirdPartyHeader.vesselCode != ''){
                
                $http.get('app/commonUtility/voyageList?vesselCode='+$scope.thirdPartyHeader.vesselCode).success(function(data) {
                 
                    if(data.length==0){
                        $scope.thirdPartyHeader.isFirstVoyage='N';
                    }
                    
                });
                
                $scope.onChangeVesselNew($scope.thirdPartyHeader.vesselCode);
            }
        });*/
       
        $scope.$watchCollection('[thirdPartyHeader.vesselCode]', function(newValue,oldValue)  {
            $scope.thirdPartyHeader.voyageNo = ''
            $scope.voyageList1 = [];
            if($scope.thirdPartyHeader.vesselCode != ''){
                
                $http.get('app/commonUtility/voyageList1?vesselCode='+$scope.thirdPartyHeader.vesselCode).success(function(data) {
                    $scope.voyageList1 = data;
                    if(data.length==0){
                        $scope.thirdPartyHeader.isFirstVoyage='N';
                    }
                    
                    if( $scope.prevVoyage!=null &&  $scope.prevVoyage!=undefined){
                        $scope.thirdPartyHeader.voyageNo = $scope.prevVoyage;
                    }
                    
                });
               
               // $scope.onChangeVesselNew($scope.thirdPartyHeader.vesselCode);
            }
        });
        
        //Get Voyage dropDown
        $scope.onChangeVesselNew = function(vesselId) {
            
            if( ($scope.thirdPartyHeader.sectorId!=undefined &&  $scope.thirdPartyHeader.sectorId!='')  
                    && ($scope.thirdPartyHeader.schStartDate!=undefined &&  $scope.thirdPartyHeader.schStartDate!='')){
            $http.get('app/commonUtility/getVoyageListforGalex?vesselCode='+vesselId+'&service='+$scope.thirdPartyHeader.sectorId+'&startDate='+$scope.thirdPartyHeader.schStartDate).success(function(data) {
              
                if(data!=undefined && data.length!=0 ){
                 $scope.voyageList1 = data;
                }else{
                    
                   $scope.thirdPartyHeader.isFirstVoyage='Y';
                }
             
                if( $scope.prevVoyage!=null &&  $scope.prevVoyage!=undefined){
                    $scope.thirdPartyHeader.voyageNo = $scope.prevVoyage;
                }
                
               
            });
            
            
            }
        };
  
        
      /*  $timeout(function() {
            $scope.thirdPartyHeader.voyageNo;
        }, 2, false);
        */
        
        
    $scope.reasonList=[{id:'Dry Dock',text:'Dry Dock'},
                       {id:'OFF Hire',text:'OFF Hire'},
                       {id:'Repair',text:'Repair'},
                       {id:'Voyage Cut',text:'Voyage Cut'},
                       {id:'Bunker Supply',text:'Bunker Supply'}]
    $scope.getThirdPartyHeaderList = function() {
        $scope.tempList = THIRDPARTYVOYAGEADD.getThirdPartyHeaderList(formCode,$location.search().voyageId === undefined ? '':$location.search().voyageId);
        $scope.tempList.then(function(data) {
            $('#sch_start_date').find(':text').attr('disabled','disabled')
            $('#sch_end_date').find(':text').attr('disabled','disabled')
            $scope.vesselList = data.vesselList;
            $scope.vesselList1 = data.vesselList1;
           /* $scope.speed=data.vesselList[0].speed;
            console.log($scope.speed)*/
            //$scope.thirdPartyHeader.isLastVoyage = 'Y';
            $scope.activityTypes = data.activityTypes;
            $scope.mloShortNameList=data.mloShortNameList;
            $scope.thirdPartyAddHandson();
            if( $location.search().vesselCode != undefined){
                $scope.thirdPartyHeader.vesselCode=$location.search().vesselCode;
            }
            if( $location.search().vesselName != undefined){
                $scope.thirdPartyHeader.vesselName=$location.search().vesselName;
            }
            if($location.search().flag == "COPY"){
                $scope.thirdPartyHeader.flag=$location.search().flag;
            }
            
        })
        
        
    $scope.companyList = [
                          { id : 'C0001', text : 'DXB-MKTG'} ,
                          { id : 'C0028', text : 'SIN-MKTG'} ,
                          { id : 'C0029', text : 'PKG-MKTG'}
                          ];
        /*$http.get('app/usermaster/getCompanyListVoyFlag?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;   
            }).error(function(datas) {
        }); */
    }
    
    $scope.add =function(){
        $location.url('operations/voyage/thirdPartyVoyage/add');
    }
    $scope.getThirdPartyHeaderList();
    
    
   
    
     $scope.thirdPartyHeader ={
             companyCode :'',
      voyageId:'',
      vesselCode:'',
      vesselCode1:'',
      schStartDate:'',
      portCost:0,
      miscCost:0,
      gobunkerCost:0,
      sectorId:'',
      schEndDate:'',
      hireCost:0,
      otherExpenses:0,
      reasonId:'',
      activityCode:'',
      foBunkerCost:0,
      vlsfobunkerCost:0,
      lsmgobunkerCost:0,
      agencyCost:0,
      proformaInsurance:0,
      proformaDays:'',
      proformaHours:'',
      proformaMins:'',
      mloShortName:'',
      charterLiability:0,
      awrp:0,
      addComm:0,
      ewri:0,
      flag:'',
      focusFlag:'',
      // --Edited
      ebAllocation: '0',
      ebAllocationWeight: '0',
      wbAllocation: '0',
      wbAllocationWeight: '0',
      nbAllocation: '0',
      nbAllocationWeight: '0',
      sbAllocation: '0',
      sbAllocationWeight: '0',
      picfinalizingPQ : '',
      isLastVoyage:'Y'
      // -- Edited
    };
    if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
        $scope.isEdit=true;
        $scope.thirdPartyHeader.voyageId=$location.search().voyageId;
        $scope.thirdPartyHeader.oldVoyageId=$location.search().voyageId;
        $scope.thirdPartyHeader.sectorId=$location.search().sectorId;
        $scope.thirdPartyHeader.focusFlag=$location.search().focusFlag;
     //   $timeout(callAtTimeout, 3000);
        $scope.tempList = THIRDPARTYVOYAGEADD.getEditThirdPartyHeaderList($scope.thirdPartyHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            $scope.voyagecheck = data.voyRotCheck;
            console.log($scope.voyagecheck);
            var thirdPartyHeader=data.editThirdPartyVoyageHeaderList[0];
            
            if(thirdPartyHeader!=null && thirdPartyHeader!=undefined && thirdPartyHeader!=''){
                if(thirdPartyHeader.companyCode!=undefined && thirdPartyHeader.companyCode!=null && thirdPartyHeader.companyCode!=''){
                    $scope.flagIsExits = true;
                }
            }
            
            $scope.prevVoyage=data.editThirdPartyVoyageHeaderList[0].voyageNo;
            $scope.thirdPartyHeader=thirdPartyHeader;
            $scope.thirdPartyHeader.ebAllocation = $scope.thirdPartyHeader.ebAllocation || '0';
			$scope.thirdPartyHeader.ebAllocationWeight = $scope.thirdPartyHeader.ebAllocationWeight || '0';
			$scope.thirdPartyHeader.wbAllocation = $scope.thirdPartyHeader.wbAllocation || '0';
			$scope.thirdPartyHeader.wbAllocationWeight = $scope.thirdPartyHeader.wbAllocationWeight || '0';
			$scope.thirdPartyHeader.nbAllocation = $scope.thirdPartyHeader.nbAllocation || '0';
			$scope.thirdPartyHeader.nbAllocationWeight = $scope.thirdPartyHeader.nbAllocationWeight || '0';
			$scope.thirdPartyHeader.sbAllocation = $scope.thirdPartyHeader.sbAllocation || '0';
			$scope.thirdPartyHeader.sbAllocationWeight = $scope.thirdPartyHeader.sbAllocationWeight || '0';
            if( $location.search().vesselCode != undefined){
                $scope.thirdPartyHeader.vesselCode=$location.search().vesselCode;
                $scope.thirdPartyHeader.oldVoyageId=$location.search().voyageId;
            }
            if( $location.search().vesselName != undefined){
                $scope.thirdPartyHeader.vesselName=$location.search().vesselName;
            }
            
            if($location.search().flag == "COPY"){
                $scope.thirdPartyHeader.flag=$location.search().flag;
            }
          
        })
    }else if($location.search().flag == "COPY"){
        //debugger;
        $scope.thirdPartyHeader.voyageId=$location.search().voyageId;
        $scope.thirdPartyHeader.flag = $location.search().flag;
        $scope.tempList = THIRDPARTYVOYAGEADD.getEditThirdPartyHeaderList($scope.thirdPartyHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            var thirdPartyHeader=data.editThirdPartyVoyageHeaderList[0];
            $scope.thirdPartyHeader=angular.copy(thirdPartyHeader);
          
        })
    }else if($location.search().voyageId != undefined){
        //debugger;
        $scope.thirdPartyHeader.voyageId=$location.search().voyageId;
        $scope.tempList = THIRDPARTYVOYAGEADD.getEditThirdPartyHeaderList($scope.thirdPartyHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            var thirdPartyHeader=data.editThirdPartyVoyageHeaderList[0];
            $scope.thirdPartyHeader=angular.copy(thirdPartyHeader);
          
        })
    }
    var check_box_renderer = function(instance, td, row, col, prop, value, cellProperties) {
        var checkbox = document.createElement('input');
        checkbox.type = "checkbox";
        checkbox.name = "nextVoyage";
        checkbox.value = false;
        checkbox.id = "port_"+checkboxIndex;
        checkbox.className="next_voyage";
        if($(td).find('input').length > 0){
            
        }else{
        td.appendChild(checkbox);
        checkboxIndex++;
        }
    }    
    
    var delete_row_renderer = function(instance, td, row, col, prop, value, cellProperties) {
             var div;
             var div1;
             if(!$(td).find('div').hasClass('del_voyage')){
             $(td).children('.del_voyage').remove();
             div = document.createElement('div');
             div.className = 'del_voyage fa fa-trash-o text-danger-dker text';
             div.title ='click to delete port';
             td.appendChild(div);
             }
             if(!$(td).find('div').hasClass('add_voyage')){
             $(td).children('.add_voyage').remove();
             div1 = document.createElement('div');
             div1.className = 'add_voyage fa fa-plus';
            // div1.style.visibility = "hidden";
             div1.title='click to add port';
             td.appendChild(div1);
             }
             $(div1).on('click', function() {
                 if (instance.getDataAtCell(row, 11) != null && instance.getDataAtCell(row, 11) != ''){
                   instance.alter('insert_row', row+1);
                   instance.setDataAtCell(row+1, 13,$scope.speed,'loadData');
                   instance.setDataAtCell(row+1, 4,2,'loadData');
                   instance.setDataAtCell(row+1, 5,0,'loadData');
                   instance.setDataAtCell(row+1, 7,2,'loadData');
                   instance.setDataAtCell(row+1, 8,0,'loadData');
                   instance.setDataAtCell(row+1, 9,2,'loadData');
                   instance.setDataAtCell(row+1, 14,0,'loadData');
                   instance.setDataAtCell(row+1, 15,0,'loadData');
                   instance.setDataAtCell(row+1, 16,0,'loadData');
                 $scope.addRowSpan(row,this);
                 $scope.renderMergeCell();
                 if(!$(this).parent().prev().find('.next_voyage').is(':checked')){
                     $('.next_voyage:checked').eq(0).parent().parent().nextAll().find('.next_voyage').prop('checked',true);
                     $('.next_voyage:checked').eq(0).prop('checked',false);
                 }else if($('.next_voyage').is(':checked')){
                     $('.next_voyage:checked').eq(0).parent().parent().nextAll().find('.next_voyage').prop('checked',true)
                     }
                 }else{
                     logger.logError('please select end port')
                 }
                 
          });
             if(isRender){
                 vesselsumRowSpan(instance,row);   
                 voyagesumRowSpan(instance,row);
                 }
                   
              $(div).on('click', function() {
                 ngDialog.openConfirm().then(function() {
                     var vsl_voyage_dt_bean=instance.getSourceDataAtRow(row);
                     if(vsl_voyage_dt_bean.nextVoyage !='Y'){
                         $('.next_voyage:checked').eq(0).parent().parent().prev().find('.next_voyage').prop('checked',true);
                     }
                      instance.alter('remove_row', row);
                      $scope.deleteRowSpan(row-1,this,vsl_voyage_dt_bean);
                      console.log(instance.getSourceDataAtRow(row));
                      isRender = false;
                      $scope.renderMergeCell();
                      checkboxIndex = $scope.handsonData.length + 1;
                  }, function(reason) {
                      console.log('Modal promise rejected. Reason: ', reason);
                  });
                
         });
               
         return td;
     }
    
    $scope.handsonCol= [
                     {
                            data : 'vesselCode',readOnly:true ,renderer: customRenderer
                     },
                     {
                         data : 'voyageId',type : 'text'
                     },
                    
                     {
                         data : 'fromPort',type : 'autocomplete',source : $scope.startportList
                     }, {
                         data : 'eta',type:'date'
                     },
                     {
                         data : 'berthingHour',type : 'text',validator : $scope.hourExp,allowInvalid : false
                     }, {
                         data : 'berthingMin',type : 'text',validator : $scope.speedExp,allowInvalid : false
                     }, {
                         data : 'etb',type : 'text',readOnly : true
                     },
                     {
                         data : 'portStayHour',type:'text',validator: $scope.hourExp,allowInvalid: false
                     },
                     {
                         data : 'portStayMin',type:'text',validator:$scope.speedExp,allowInvalid: false
                     },
                    
                     {
                        data :'portStayContHour',type:'text',validator: $scope.hourExp,allowInvalid: false
                     }, 
                     {
                         data : 'etd',type :'text',readOnly:true
                     },
                     {
                         data : 'toPort',type : 'autocomplete',source : $scope.startportList
                     },
                     {
                         data : 'distance',readOnly:true
                     },
                     {
                         data : 'speed',validator:$scope.speedExp,allowInvalid: false
                     },
                     {
                         data : 'steamingHour',readOnly:true
                     },
                     {
                         data : 'steamingMin',readOnly:true
                     },
                     {
                         data : 'steamingContHour'
                     },
                     {
                         data : 'rotationId', renderer: $scope.customRenderer
                     },
                     {
                         data : 'leg_dec',type :'text'
                     },
                     {
						data : 'remarks'
					 },
                     {
                         data : 'nextVoyage',renderer:check_box_renderer,readOnly:true
                     },
                     {
                         data : 'button',renderer:delete_row_renderer,readOnly:true
                     }
               ];
    

    
    $scope.thirdPartyAddHandson= function() {
        var container = document.getElementById('thirdParty'), save = $('save'), thirdPartyHandson;
        thirdPartyHandson = new Handsontable(container, {
            data : $scope.handsonData,
            minSpareRows : 0,
            fixedColumnsLeft : 0,
            manualColumnFreeze : true,
            stretchH : 'all',
            columns : $scope.handsonCol,
            contextMenu : false,
            nativeScrollbars : true,           
            formulas : true,
            autoWrapRow:true,
            colWidths :  [40,45,55,70,40,40,70,40,40,65,70,50,50,50,40,40,65,40,40,70,40,40],
            onSelection:function(r, c, r2, c2){
                
            },
              afterInit : function(){
                  $scope.buildHandsonHeader();    
                  
              },
              afterRender :function(){
                  var addFlag=true;
                      angular.forEach($scope.addRowIndex,function(value,key){
                         // $('#thirdParty').find('table tbody tr:eq('+value+')').find('.add_voyage').css('visibility','');
                          if(value == 0){
                              $('.del_voyage:eq('+value+')').closest('tr').find('td[rowspan]:first').css('background','rgb(229, 247, 7)')
                              $('.del_voyage:eq('+value+')').closest('tr').find('td[rowspan]:last').css('background','rgb(229, 247, 7)')
                          }else{
                              if(addFlag){
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background','rgb(229, 247, 7)');
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:last').last().css('background','rgb(229, 247, 7)');
                                  addFlag=false;
                              }else{
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background','rgb(68, 234, 45)');
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:last').last().css('background','rgb(229, 247, 7)');
                                  addFlag=true;
                              }
                          }
                          //For check box event
                          $('.next_voyage').change(function(){
                              if($(this).is(':checked')){
                              $(this).parent().parent().nextAll().find('.next_voyage').prop('checked',true)
                              $scope.thirdPartyHeader.schEndDate=$(this).parent().parent().find('td:eq(3)').text().substring(0,16);
							$('#sch_end_date').find(':text').val($(this).parent().parent().find('td:eq(3)').text().substring(0,16));
                              }
                              else
							  {
								  var len = $scope.handsonData.length - 1;
								  $scope.thirdPartyHeader.schEndDate = $scope.handsonData[len].eta;
								  $('#sch_end_date').find(':text').val($scope.handsonData[len].eta);
								  $('.next_voyage:checked').prop('checked', false);
                              }
                              })

                      });
                      $('#port_1').css('visibility','hidden');
                      if($location.search().focusFlag == 'V'){
                          $('.del_voyage,.add_voyage').css('visibility','hidden');
                          $('td[rowspan]').css('background','white');
                          $('.next_voyage').prop('disabled','true')
                      } 
              },
              afterChange : function(change, source) {
                  //$scope.buildHandsonHeader();
                  $scope.eta='';
                  $scope.berthingTime='';
                  $scope.berthingHour='';
                  $scope.berthingMin='';
                  $scope.fromPort='';
                  $scope.toPort='';
                  if (source === 'loadData') {
                      return;
                  } else {
                      var selectedColumn = change[0];
                      var selectedRowNum=selectedColumn[0];
                      var colIndex=selectedRowNum+1;
                      if(selectedColumn[1] == 'eta' || selectedColumn[1] == 'berthingHour' || selectedColumn[1] == 'berthingMin'){
                          etbFormula(thirdPartyHandson, selectedRowNum, colIndex);
                          timeCalculation($scope.handsonData.length);
                      }else if(selectedColumn[1] == 'portStayHour' || selectedColumn[1] == 'portStayMin' ||
                              selectedColumn[1] =='portStayContHour'){
                          etdFormula(thirdPartyHandson, selectedRowNum, colIndex)
                      }
                      else if(selectedColumn[1] =='toPort'  || selectedColumn[1] == 'fromPort'){
                          var validPort=$filter('filter')($scope.startportList,selectedColumn[3],true);
                          if(validPort ==0 && selectedColumn[3] != ''){
                              logger.logError('Please select valid port');
                              thirdPartyHandson.setDataAtRowProp(selectedRowNum,selectedColumn[1],selectedColumn[2],'loadData');
                          }else{
                          if(selectedColumn[2] != selectedColumn[3])
                              distanceCalculation(thirdPartyHandson, selectedRowNum, colIndex);                          }
                      }
                      else if(selectedColumn[1] =='speed'){
                          distanceAndSpeedFormula(thirdPartyHandson, selectedRowNum, colIndex);
                      }else if(selectedColumn[1] == 'steamingContHour'){
                          etaFormula(thirdPartyHandson, selectedRowNum, colIndex);
                      }
                    
                  }
                  
              
              }
        })
        function etbFormula(thirdPartyHandson, selectedRowNum, colIndex) {
            var eta = thirdPartyHandson.getDataAtRowProp(selectedRowNum, 'eta');
            var berthingHour = thirdPartyHandson.getDataAtRowProp(selectedRowNum, 'berthingHour');
            var berthingMin = thirdPartyHandson.getDataAtRowProp(selectedRowNum, 'berthingMin');
            if (eta != '' && eta != null) {
                thirdPartyHandson.setDataAtCell(selectedRowNum, 6, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D' + colIndex + ',"MINUTES",F' + colIndex + '),"HOURS",E' + colIndex + '))','loadData');
                /* distanceCalculation(voyageHandson, selectedRowNum, colIndex); */
                etdFormula(thirdPartyHandson, selectedRowNum, colIndex);
            }
        }
        function etdFormula(thirdPartyHandson, selectedRowNum, colIndex){
            var eta=thirdPartyHandson.getDataAtRowProp(selectedRowNum,'eta');
            if(eta != '' && eta != null){
                thirdPartyHandson.setDataAtCell(selectedRowNum,10,'=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(G'+colIndex+',"MINUTES",I'+colIndex+'),"HOURS",H'+colIndex+'),"HOURS",J'+colIndex+'))','loadData');
                etaFormula(thirdPartyHandson, selectedRowNum, colIndex);
                var endDate=thirdPartyHandson.getDataAtRowProp(thirdPartyHandson.countRows()-1,'eta');
                var startDate=thirdPartyHandson.getDataAtRowProp(0,'eta');
                
                if( ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(3)').text().substring(0,16))!=null && ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(3)').text().substring(0,16))!='' && ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(3)').text().substring(0,16))!=undefined){
					$scope.thirdPartyHeader.schEndDate=$('.next_voyage:checked').eq(0).parent().parent().find('td:eq(3)').text().substring(0,16);
					$('#sch_end_date').find(':text').val($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(3)').text().substring(0,16));
				}else{
					$('#sch_end_date').find(':text').val(endDate);
					 $scope.thirdPartyHeader.schEndDate=endDate;
				}
                $('#sch_start_date').find(':text').val(startDate);
                $scope.thirdPartyHeader.schStartDate=startDate;
            }
        }
        function etaFormula(thirdPartyHandson, selectedRowNum, colIndex){
            var nextRowSpanIndex = $('.add_voyage:eq('+selectedRowNum+')').closest('tr').next().index(); 
            if(nextRowSpanIndex !=-1){
                
            var etd=thirdPartyHandson.getDataAtRowProp(selectedRowNum,'etd') ;
            var steamingHour=thirdPartyHandson.getDataAtRowProp(selectedRowNum,'steamingHour') ;
            var steamingMin= thirdPartyHandson.getDataAtRowProp(selectedRowNum,'steamingMin');
            var distance =thirdPartyHandson.getDataAtRowProp(selectedRowNum,'distance');
            var speed=thirdPartyHandson.getDataAtRowProp(selectedRowNum,'speed');
            var endPort =thirdPartyHandson.getDataAtRowProp(selectedRowNum,"endPort");
            if(etd!= null && etd !='' && steamingHour !=null && steamingMin !=null 
                    ){
                var nextRowIndex = selectedRowNum+1;
                var index = $('.add_voyage:eq('+selectedRowNum+')').closest('tr').nextAll().find('td[rowspan]:first').first().closest('tr').index();
                
                var exsitingValue= thirdPartyHandson.getCell(nextRowIndex,0).innerHTML;
                thirdPartyHandson.setDataAtCell(nextRowIndex,1,'=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(K'+colIndex+',"MINUTES",P'+colIndex+'),"HOURS",O'+colIndex+'),"HOURS",Q'+colIndex+'))');
                var nextEta= thirdPartyHandson.getCell(nextRowIndex,1).innerHTML;
                thirdPartyHandson.setDataAtCell(nextRowIndex,3,nextEta);
                thirdPartyHandson.setDataAtCell(nextRowIndex,1,exsitingValue);
               
                }
            }
        }
        
        function distanceCalculation(thirdPartyHandson,selectedRowNum,colIndex){
            $scope.fromPort =thirdPartyHandson.getDataAtRowProp(selectedRowNum,"fromPort");
            $scope.toPort =thirdPartyHandson.getDataAtRowProp(selectedRowNum,"toPort");
            var gtdata = thirdPartyHandson.getData();
            var len = parseInt(gtdata.length);
            if ($scope.fromPort == $scope.toPort) {
                logger.logError("Consequtive ports are same, Please verify");
            } else if (len > selectedRowNum + 1) {
                thirdPartyHandson.setDataAtCell(selectedRowNum + 1, 2, $scope.toPort);
            }
            if ($scope.fromPort != null && $scope.fromPort != '' && $scope.toPort != null && $scope.toPort != '') {
            var portUrl="voyage/thirdPartyVoyage/getDistance";
            $http({
                method:'post',
                url:portUrl,
                params:{
                    fromPort:$scope.fromPort,
                    toPort:$scope.toPort
                }
            }).success(function(data){
                if(data == '' || data == null){
                    thirdPartyHandson.setDataAtCell(selectedRowNum,12,0,'loadData');
                    thirdPartyHandson.setDataAtCell(selectedRowNum,13,14,'loadData');
                    thirdPartyHandson.setDataAtCell(selectedRowNum,14,0,'loadData');
                    thirdPartyHandson.setDataAtCell(selectedRowNum,15,0,'loadData');
                    etdFormula(thirdPartyHandson, selectedRowNum, colIndex);
                }
                else{
                thirdPartyHandson.setDataAtCell(selectedRowNum,12,data,'loadData');
                distanceAndSpeedFormula(thirdPartyHandson, selectedRowNum, colIndex);
                }
            })
            }
    }
    function distanceAndSpeedFormula(thirdPartyHandson, selectedRowNum, colIndex){
        if(thirdPartyHandson.getDataAtRowProp(selectedRowNum,'distance') != '' && thirdPartyHandson.getDataAtRowProp(selectedRowNum,'speed') != '' &&
                thirdPartyHandson.getDataAtRowProp(selectedRowNum,'speed') != 0 && thirdPartyHandson.getDataAtRowProp(selectedRowNum,'speed') != '0'){
            thirdPartyHandson.setDataAtCell(selectedRowNum,14,'=QUOTIENT(M'+colIndex+',N'+colIndex+')','loadData');
            thirdPartyHandson.setDataAtCell(selectedRowNum,15,'=MOD(M'+colIndex+',N'+colIndex+')','loadData');
             }else{
                 thirdPartyHandson.setDataAtCell(selectedRowNum,14,'=QUOTIENT(0,1)','loadData');
                 thirdPartyHandson.setDataAtCell(selectedRowNum,15,'=MOD(0,1)','loadData');
             }
        etaFormula(thirdPartyHandson, selectedRowNum, colIndex);
        timeCalculation($scope.handsonData.length);
    }
    
    function timeCalculation(handsonLength){
        var totalPortTime;
        var totalSteamingTime;
        var totVoyageTime;
        var totPortHour=0;
        var totPortMin=0;
        var totSteamingHour=0;
        var totSteamingMin=0;
       
        for(var index=0;index<handsonLength;index++){
            
            var nextVoyage=thirdPartyHandson.getDataAtRowProp(index,'nextVoyage');
            if(nextVoyage=='N'){
            
            var portHour=thirdPartyHandson.getDataAtRowProp(index,'portStayHour');
            var portContHour=thirdPartyHandson.getDataAtRowProp(index,'portStayContHour');
            var portMin=thirdPartyHandson.getDataAtRowProp(index,'portStayMin');
            var steamingHour=thirdPartyHandson.getCell(index,14).innerHTML;
            var steamingContHour=thirdPartyHandson.getDataAtRowProp(index,'steamingContHour');
            var steamingMin=thirdPartyHandson.getCell(index,15).innerHTML;
            if(portHour != null && portHour != '')
                totPortHour +=parseInt(portHour);
            if(portContHour != null && portContHour !='')
                totPortHour += parseInt(portContHour);
            if(portMin != null && portMin != '')
                totPortMin +=parseInt(portMin);
           if(steamingHour != null && steamingHour != '')
               totSteamingHour += parseInt(steamingHour);
           if(steamingContHour != null && steamingContHour != '')
               totSteamingHour += parseInt(steamingContHour);
           if(steamingMin != null && steamingMin !='')
               totSteamingMin+=parseInt(steamingMin);
           
            }
            }
        if(totPortMin > 60){
            totPortHour+=parseInt(totPortMin)/60;
            totPortMin=parseInt(totPortMin)%60;
        }
        if(totSteamingMin > 60){
            totSteamingHour+=parseInt(totSteamingMin)/60;
            totSteamingMin=parseInt(totSteamingMin)%60;
        }
        /*$scope.totalPortStayTime='sasa';
        $scope.totalPortStayTime=parseInt(totPortHour);*/
        var totVoyageDays=(parseInt(totPortHour)+parseInt(totSteamingHour))/24;
        var totVoyageHours=(parseInt(totPortHour)+parseInt(totSteamingHour))%24;
        var totVoyageMins=parseInt(totPortMin)+parseInt(totSteamingMin);
        if(totVoyageMins > 60){
            totVoyageHours+=parseInt(totVoyageMins)/60;
            totVoyageMins=parseInt(totVoyageMins)%60;
        }
        $('#portTime').val(parseInt(totPortHour) +" Hrs " +parseInt(totPortMin) +" Mins");
        $('#steamingTime').val(parseInt(totSteamingHour) +" Hrs "+ parseInt(totSteamingMin) +" Mins") 
        $('#voyageTime').val(parseInt(totVoyageDays) +" Days "+ parseInt(totVoyageHours) +" Hours "+ parseInt(totVoyageMins) +" Mins");
       
    }
        
        /*service on select function*/
        
        $scope.getVoyageDtlList = function(){
            if(($location.search().vesselCode != undefined && $location.search().sectorId != undefined) ||($location.search().voyageId != undefined)) {
                $scope.tempList = THIRDPARTYVOYAGEADD.getEditVoyageDtlList($scope.thirdPartyHeader);
            }else{
            $scope.tempList = THIRDPARTYVOYAGEADD.getVoyageDtlList($scope.thirdPartyHeader);
            }
            $scope.handsonData.splice(0,$scope.handsonData.length);
            $('#portTime').val('');
            $('#steamingTime').val('') 
            $('#voyageTime').val('');
            $scope.tempList.then(function(data){
                console.log(data);
                console.log(data.voyageDtlList.length);
                 var firCheckBox = 0;
                angular.forEach(data.voyageDtlList,function(value,key){
                  if (key == 0) {
						$scope.thirdPartyHeader.schStartDate = value.eta;
					}
					
					if(data.voyageDtlList[key].nextVoyage=='Y' && firCheckBox==0){
						firCheckBox=key;
						$scope.thirdPartyHeader.schEndDate = value.eta;
					}

					if (key + 1 == data.voyageDtlList.length && data.voyageDtlList[key].nextVoyage!='Y') {
						$scope.thirdPartyHeader.schEndDate = value.eta;
					}
                  
                  
                      //For Copy voyage Data
                      if($location.search().vesselCode == undefined && $location.search().sectorId == undefined && $location.search().voyageId != undefined) {
                          value.voyageId='';
                      }else{
                          thirdPartyHandson.updateSettings({
                              cells : function(row, col, prop) {
                                  var cellProperties = {};
                                  if ($scope.thirdPartyHeader.bookingCount > 0 && col ==1) {
                                      cellProperties.readOnly = true;
                                  }
                                  return cellProperties;
                              }
                          }) 
                          
                      }
                    $scope.handsonData.push(value);
                });
                console.log($scope.handsonData);
                //FOR HIDE LOADED PORTS
                if(data.voyageDtlList.length == 0) {
                    /* $scope.reloadHandson();*/
                  }
                  else{
                      thirdPartyHandson.updateSettings({
                          cells : function(row, col, prop) {
                              var cellProperties = {};
                              if (typeof $scope.handsonData[row] != 'undefined' && $scope.handsonData[row].loadingFlag=='Y' && $scope.handsonData[row].loadingFlag!=" ") {
                                  console.log('Green---------------------');_
                                  $('.del_voyage:eq(' + row + ')').closest('tr').find('td').css('color', 'green');
                                  $('.del_voyage:eq(' + row + ')').css('visibility', 'hidden');
                                  $('.add_voyage:eq(' + row + ')').css('visibility', 'hidden','!important');
                                  if($scope.handsonData[row+1].loadingFlag!='Y' && prop=='toPort'){
                                      
                                  }else{
                                      cellProperties.readOnly = true;    
                                  }
                              }else{
                               //   $('.del_voyage:eq(' + row + ')').closest('tr').find('td').css('color', 'black');
                              }
                              return cellProperties;
                          }
                      }) 
                      
                      $('#sch_start_date').find(':text').removeAttr('disabled')
                      $('#sch_end_date').find(':text').removeAttr('disabled')
                      $scope.thirdPartyHeader.voyageId=$scope.handsonData[0].voyageId;
                      thirdPartyHandson.updateSettings({data:$scope.handsonData});
                     for(var index=0;index<$scope.handsonData.length;index++){
                      vesselsumRowSpan(thirdPartyHandson,index);
                      voyagesumRowSpan(thirdPartyHandson,index);
                      $scope.renderMergeCell();
                      }
                      timeCalculation($scope.handsonData.length)
                  } 
              /*  console.log(data.totalTime)
                $scope.totalPortStayTime=data.totalTime.totalPortStayTime;
                $scope.totalSteamingTime=data.totalTime.totalSteamingTime;
                $scope.totalVoyageTime=data.totalTime.totalVoyageTime;*/
                $scope.startportList.splice(0,$scope.startportList.length);
                $scope.endPortList.splice(0,$scope.endPortList.length);
                $scope.distanceList.splice(0,$scope.distanceList.length);
                   angular.forEach(data.portList,function(value,key){
                      //  voyageHandson.setDataAtCell(key,2,value.port);
                       $scope.startportList.push(value.fromPort);
                       $scope.endPortList.push(value.toPort);
                       $scope.distanceList.push(value.distance);
                   })
                   angular.forEach(data.voyageDtlList,function(value,key){
                       if(value.nextVoyage == 'Y'){
                           var index=key+1;
                           $('#port_'+index).prop('checked','checked');
                       }
                   });   
            })
            
        }
        
        
        $scope.renderMergeCell = function(){
            $scope.mergeCells = [];
            $scope.mergeCells = $scope.mergeCells.concat($scope.vesselMergeCells);
            $scope.mergeCells = $scope.mergeCells.concat($scope.voyageMergeCells);
            isRender = false;
            thirdPartyHandson.mergeCells = new Handsontable.MergeCells($scope.mergeCells);
            $scope.addRowIndex = [];
            console.log($scope.vesselMergeCells);
            angular.forEach($scope.vesselMergeCells,function(value){
               var addRowIndex = value.row+value.rowspan-1;
               $scope.addRowIndex.push(addRowIndex);
            });
            thirdPartyHandson.render(); 
           }
       /* $scope.renderMergeCell();*/
        $scope.cancel = function() {
             $location.path("/operations/voyage/thirdPartyVoyage");
          };
        
        $scope.deleteRow = function(){
            var $container = $("#scheduleVoyage");
            var data = thirdPartyHandson.getData();
            if (data.length > 1) {
                thirdPartyHandson.alter('remove_row', parseInt(data.length - 1));
            }
            $scope.buildHandsonHeader();
        }
        $scope.deleteRowSpan = function(row,obj,vsl_voyage_dt_bean){
            var index = $('.del_voyage:eq('+row+')').closest('tr').find('td[rowspan]:last').closest('tr').index()
            if(index == -1){
                index = $('.del_voyage:eq('+row+')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
            }
            
            var removeIndex = -1;
            var tempIndex = 0;
            var isContinue = true;
            angular.forEach($scope.vesselMergeCells,function(value){
                if(isContinue){
                    /*alert('index '+index);*/
                    if(parseInt(value.row) == index ){
                        if(value.rowspan > 1){
                            value.rowspan = value.rowspan-1;
                            
                            /*alert('rowspan '+value.rowspan);*/
                            if(vsl_voyage_dt_bean.vesselCode!=''&&vsl_voyage_dt_bean.vesselCode!=null)
                                {
                            //thirdPartyHandson.setDataAtCell(value.row, 0,vsl_voyage_dt_bean.vesselCode);
                            //thirdPartyHandson.setDataAtCell(value.row, 1,vsl_voyage_dt_bean.voyageId);
                                }
                        }else{
                            removeIndex = tempIndex;
                        }
                        angular.forEach($scope.vesselMergeCells,function(value1){
                            if(parseInt(value1.row) > index ){
                                value1.row = value1.row-1;
                            }
                        });
                        isContinue = false;
                        
                    }
                }
                tempIndex++;
            });
            console.log($scope.vesselMergeCells);
            isContinue = true;
            angular.forEach($scope.voyageMergeCells,function(value){
                if(isContinue){
                if(value.row == index ){
                    if(value.rowspan > 1){
                        value.rowspan = value.rowspan-1;
                    }
                    angular.forEach($scope.voyageMergeCells,function(value1){
                        if(parseInt(value1.row) > index ){
                            value1.row = value1.row-1;
                        }
                    });
                    isContinue = false;
                }
                }
            });
            console.log($scope.vesselMergeCells)
            if(removeIndex != -1){
                $scope.vesselMergeCells.splice(removeIndex,1);
                $scope.voyageMergeCells.splice(removeIndex,1);
            }
            if(thirdPartyHandson.countRows() != row+1){
                thirdPartyHandson.setDataAtCell(row , 11,vsl_voyage_dt_bean.toPort);
                 // etaFormula(thirdPartyHandson, row, row+1);
                 
                  for(var index=row+1;index<thirdPartyHandson.countRows();index++){
                      var colIndex=index+1;
                      thirdPartyHandson.setDataAtCell(index,14,'=QUOTIENT(M'+colIndex+',N'+colIndex+')','loadData');
                      thirdPartyHandson.setDataAtCell(index,15,'=MOD(M'+colIndex+',N'+colIndex+')','loadData');
                  }

              }
            
        }
            $scope.addRowSpan = function(row,obj){
                
                var index = $('.add_voyage:eq('+row+')').closest('tr').find('td[rowspan]:last').closest('tr').index();
                if(index == -1){
                    index = $('.add_voyage:eq('+row+')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
                }
                var toPort = thirdPartyHandson.getDataAtRowProp(row,'toPort');
                if(toPort != null && toPort != '')
                  thirdPartyHandson.setDataAtCell(row+1,2,toPort,'loadData');
                etaFormula(thirdPartyHandson, row, row+1);
//              instance.setDataAtRowProp(row+1,'voyageId',instance.getSourceDataAtRow(index).voyageId);
                var isContinue = true;
                console.log($scope.vesselMergeCells)
               angular.forEach($scope.vesselMergeCells,function(value){
                   if(isContinue == true){
                       if(parseInt(value.row) == index ){
                           value.rowspan = value.rowspan+1;
                           angular.forEach($scope.vesselMergeCells,function(value1){
                               if(parseInt(value1.row) > index ){
                                   value1.row = value1.row+1;
                               }
                           });
                           isContinue=false;
                       }
                   }
                   
                });
               isContinue = true;
                angular.forEach($scope.voyageMergeCells,function(value){
                    if(isContinue == true){
                        if(value.row == index ){
                            value.rowspan = value.rowspan+1;
                            angular.forEach($scope.voyageMergeCells,function(value1){
                                if(parseInt(value1.row) > index ){
                                    value1.row = value1.row+1;
                                }
                            });
                            isContinue=false;
                        }
                    }
                    
                });
                console.log($scope.vesselMergeCells)
        };
        $scope.$watch('thirdPartyHeader.vesselCode',function(newValue,oldValue){
            console.log($scope.thirdPartyHeader)
            if(newValue !=""){
                $scope.getServiceList();
            }else{
                $scope.thirdPartyHeader.sectorId='';
            }
        });
        $scope.getServiceList = function(){
            $scope.handsonData.splice(0,$scope.handsonData.length);
            thirdPartyHandson.updateSettings({data:$scope.handsonData});
            $scope.tempList = THIRDPARTYVOYAGEADD.getServiceList($scope.thirdPartyHeader);
            $scope.tempList.then(function(data){
                console.log(data);
                $scope.serviceList = data.serviceList;
                if( $location.search().sectorId != undefined){
                    $scope.thirdPartyHeader.sectorId=$location.search().sectorId;
                }
                
            })
        }
        
        // During copy voyage, the vesselallocation list shouldn't be loaded when the sectorId is set automatically at first.
        // If user changed the sectorId after it is automatically set, then only vesselAllocationList is retrieved.
        $scope.isSectorChanged = false;
        
        /*Service On Change*/
        $scope.$watch('thirdPartyHeader.sectorId',function(newValue,oldValue){
           
            if(newValue !=''){
                $scope.getVoyageDtlList(); 
                if($location.search().flag == "COPY") {
					if($scope.isSectorChanged == true) {
						$scope.vesselAllocationList($scope.thirdPartyHeader)
					} else {
						$scope.isSectorChanged = true;
					}
				} else {
					$scope.vesselAllocationList($scope.thirdPartyHeader)
				}
            }else{
                $('#sch_start_date').find(':text').attr('disabled','disabled')
                $('#sch_end_date').find(':text').attr('disabled','disabled')
            }
        })
        
        $scope.viewMode=function(){
            $scope.isEdit=false;
            $scope.isView=true;
            if($scope.thirdPartyHeader.companyCode == 'C0001'){
                $scope.thirdPartyHeader.companyCode = 'DXB-MKTG';
            }else if($scope.thirdPartyHeader.companyCode == 'C0028'){
                $scope.thirdPartyHeader.companyCode = 'SIN-MKTG';
            }else if($scope.thirdPartyHeader.companyCode == 'C0029'){
                $scope.thirdPartyHeader.companyCode = 'PKG-MKTG';
            }else if($scope.thirdPartyHeader.companyCode == ''){
                $scope.thirdPartyHeader.companyCode = '';  
            }
            
            thirdPartyHandson.updateSettings({
                cells : function(row, col, prop) {
                    var cellProperties = {};
                        cellProperties.readOnly = true;
                    return cellProperties;
                }
            })
            $('#save').hide();
            $('#portTime,#steamingTime,#voyageTime').prop('readOnly','true');
            $('.del_voyage,.add_voyage').css('visibility','hidden','!important');
            $('td[rowspan]').css('background','white');
            $('.next_voyage').prop('disabled','true')
        }
        
        if($location.search().focusFlag == 'V'){
            $scope.isEdit=false;
            $scope.viewMode();
        }
        
        /*Save Functionality*/
        

		var Temails;
		$scope.checkEmails = function() {
			var emails = document.getElementById("picFinalizing_PQ").value;
			if (emails.split(" ").join("").length == 0)
				return true;
			else {
				Temails = emails.split(' ').join(',');
				Temails = Temails.split(' ').join('');
				Temails = Temails.split(':').join(',');
				Temails = Temails.split('\n').join(',');
				Temails = Temails.split(';').join(',');
				Temails = Temails.split(',,').join(',');
				Temails = removeLastComma(Temails);
				//replace(/ /g,',')

				console.log("Temails+++++" + Temails)
				var emailArray = Temails.split(",");

				console.log("emailArray++++" + emailArray)
				if (emailArray[emailArray.length - 1] == "") {
					logger.logError("Email Ids not ended properly .")
				}
				else {
					var a = true;
					for (var i = 0; i < emailArray.length; i++) {
						var check = emailArray[i];
						if (a) {
							a = checkEmail(check);
						}
					}
					return a;

				}
			}
		}
		function checkEmail(email) {
			debugger
			var regExp = /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,5})$/;

			var test = regExp.test(email);
			if (test)
				return true;
			else {
				logger.logError("Please correct the email " + email);
				return false;
			}
		}

		function removeLastComma(strng) {
			var lastCharValue = strng.slice(-1);
			if (lastCharValue == ',') {
				var a = strng.substring(0, -1);
			} else {
				var a = strng;
			}
			return a;
		}
        
        $scope.saveThirdPartyVoyage =function(){
            var flag='';
            var isValid=true;
            var notflagged = false;
            var warningMsg="";
            var firstVoyageId='';
            var thirdPartyHandsonData=thirdPartyHandson.getData();
            var thirdPartyHeader=$scope.thirdPartyHeader;
            var noOfDays=0;
            if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
                flag='E';
            }else{
                flag='S';
            }
            if(thirdPartyHeader.vesselCode == null || thirdPartyHeader.vesselCode == '' ){
                warningMsg+="<li>Please Select Vessel Name</li>"
                    isValid=false;
            } 
            /*else if(thirdPartyHeader.vlsfobunkerCost == null || thirdPartyHeader.vlsfobunkerCost == '' 
                || thirdPartyHeader.vlsfobunkerCost == '0') {
                warningMsg+="<li>Please Enter VLSFO-RV Bunker Cost</li>"
                    isValid=false;
            }else if(thirdPartyHeader.lsmgobunkerCost == null || thirdPartyHeader.lsmgobunkerCost == '' 
                || thirdPartyHeader.lsmgobunkerCost == '0'){
                warningMsg+="<li>Please Enter LSMGO-RV Bunker Cost</li>"
                    isValid=false;
            }*/
            else if(thirdPartyHeader.sectorId == null || thirdPartyHeader.sectorId == '' ){
                warningMsg+="<li>Please Select Service Id</li>"
                    isValid=false;
            }else if(thirdPartyHeader.activityCode == null || thirdPartyHeader.activityCode == '' ){
                warningMsg+="<li>Please Select Activity Type</li>"
                    isValid=false;
            }else if(thirdPartyHeader.schStartDate == null || thirdPartyHeader.schStartDate == '' ){
                warningMsg+="<li>Please Select Schedule Start date</li>"
                    isValid=false;
            }else if(thirdPartyHeader.schEndDate == null || thirdPartyHeader.schEndDate == '' ){
                warningMsg+="<li>Please Select Schedule End date</li>"
                    isValid=false;
            }else if(thirdPartyHeader.mloShortName == null || thirdPartyHeader.mloShortName == '' ){
                warningMsg+="<li>Please Select Vessel Operator</li>"
                    isValid=false;
            }else if(thirdPartyHeader.companyCode == null || thirdPartyHeader.companyCode == '' ){
				warningMsg+="<li>Please Select Flag</li>"
					  isValid=false;
			}
            else if(thirdPartyHeader.voyageNo == null || thirdPartyHeader.voyageNo == '' ){
                if($scope.voyageList1.length>0){
                    if( ($scope.thirdPartyHeader.sectorId=='GALEX') && ($scope.thirdPartyHeader.activityCode=='A0004' ||  $scope.thirdPartyHeader.activityCode=='A0009')){
                        if($scope.thirdPartyHeader.isFirstVoyage!='Y'){
                            warningMsg+="<li>Please Select Previous Voyage</li>"
                                isValid=false;
                        }
                    }
                
                }
            }
            
            else if(!utilsService.isUndefinedOrNull(thirdPartyHeader.schStartDate) && !utilsService.isUndefinedOrNull(thirdPartyHeader.schEndDate)){
                //debugger;
                    noOfDays = moment(thirdPartyHeader.schEndDate, 'DD/MM/YYYY').diff(moment(thirdPartyHeader.schStartDate, 'DD/MM/YYYY'), 'days');
                if (noOfDays < 0) {
                    $scope.thirdPartyHeader.schEndDate='';
                    warningMsg="End date should be greater than Start date";
                    isValid=false;
                }else{
                    if(flag == "S"){
                    var before10Day=moment(new Date(new Date().setDate(new Date().getDate() - 10))).format('DD/MM/YYYY');
                    noOfDays = moment(thirdPartyHeader.schStartDate, 'DD/MM/YYYY').diff(moment(before10Day, 'DD/MM/YYYY'), 'days');
                    if (noOfDays < 0) {
                        warningMsg="Schedule Start date should not be earlier to 10 days from today.";
                        isValid=false;
                    }
                    }
                }
            
			}

			if (thirdPartyHeader.picfinalizingPQ == null || thirdPartyHeader.picfinalizingPQ == '') {
				if (thirdPartyHeader.activityCode == 'A0003') {
					warningMsg += "<li>Please enter PIC of Finalizing Purchase Rate</li>"
					isValid = false;
				}
			}
            
			if (thirdPartyHeader.activityCode == 'A0003' && thirdPartyHeader.picfinalizingPQ != null && thirdPartyHeader.picfinalizingPQ != '' && thirdPartyHeader.picfinalizingPQ != undefined) {
				var a = $scope.checkEmails();
				if (a != true) {
					warningMsg += "<li>Please check PIC of Finalizing Purchase Rate email ID</li>"
					isValid = false;
				}
			}
            
            if (($scope.thirdPartyHeader.ebAllocation == null) || ($scope.thirdPartyHeader.wbAllocation == null) || ($scope.thirdPartyHeader.nbAllocation == null) || ($scope.thirdPartyHeader.sbAllocation == null) || ($scope.thirdPartyHeader.ebAllocationWeight == null) || ($scope.thirdPartyHeader.wbAllocationWeight == null) || ($scope.thirdPartyHeader.nbAllocationWeight == null) || ($scope.thirdPartyHeader.sbAllocationWeight == null) || ($scope.thirdPartyHeader.ebAllocation == '') || ($scope.thirdPartyHeader.wbAllocation == '') || ($scope.thirdPartyHeader.nbAllocation == '') || ($scope.thirdPartyHeader.sbAllocation == '') || ($scope.thirdPartyHeader.ebAllocationWeight == '') || ($scope.thirdPartyHeader.wbAllocationWeight == '') || ($scope.thirdPartyHeader.nbAllocationWeight == '') || ($scope.thirdPartyHeader.sbAllocationWeight == '')) {
				// When the values of bound allocation input fields are empty, then don't save. Instead throw error
				warningMsg += "<li>Please Enter Bound Allocations</li>"
				isValid = false;
			}
			
            for(var objThirdPartyDtl in thirdPartyHandsonData){
                thirdPartyHandsonData[objThirdPartyDtl].steamingHour=thirdPartyHandson.getCell(objThirdPartyDtl,14).innerHTML;
                thirdPartyHandsonData[objThirdPartyDtl].steamingMin=thirdPartyHandson.getCell(objThirdPartyDtl,15).innerHTML;
                thirdPartyHandsonData[objThirdPartyDtl].etd=thirdPartyHandson.getCell(objThirdPartyDtl,10).innerHTML;
                var voyageId=thirdPartyHandsonData[objThirdPartyDtl].voyageId;
                var eta=thirdPartyHandsonData[objThirdPartyDtl].eta;
                var startPort=thirdPartyHandsonData[objThirdPartyDtl].fromPort;
                var rotationNo=thirdPartyHandsonData[objThirdPartyDtl].rotationId;
                var checkBoxIndex=objThirdPartyDtl;
                
			    if(flag == 'S' && voyageId.includes(' ')){
			        warningMsg += "<li>Voyage ID should not contain space</li>";
			        isValid = false;
			        break;
			    }
                if(firstVoyageId == '' && voyageId !=''){
                    firstVoyageId=voyageId;
                    $scope.thirdPartyHeader.voyageId=firstVoyageId;
                }
                if((firstVoyageId == '' || firstVoyageId == null ) && isValid){
                    warningMsg+="Please Enter voyage Id";
                    isValid=false;
                }else{
                    thirdPartyHandsonData[objThirdPartyDtl].voyageId=firstVoyageId;
                }
                if((eta == '' || eta == null) && isValid){
                    warningMsg+="<li>Please Select Eta</li>"
                    isValid=false;
                }
                if((startPort == '' || startPort == null) && isValid){
                    warningMsg+="<li>Please Select Start Port</li>"
                    isValid=false;
                }
                /*if((rotationNo == '' || rotationNo == null) && isValid){
                    warningMsg+="<li>Please Enter Rotation Number</li>"
                    isValid=false;
                }*/
                checkBoxIndex++;
                if($('#port_'+checkBoxIndex).is(':checked')){
                    thirdPartyHandsonData[objThirdPartyDtl].nextVoyage='Y';
                }else{
                    thirdPartyHandsonData[objThirdPartyDtl].nextVoyage='N';
                }
                
                
            }
            
            if (thirdPartyHeader.sectorId =='GALEX' || thirdPartyHeader.sectorId =='CSC' || thirdPartyHeader.sectorId =='SGS' || thirdPartyHeader.sectorId =='JKS' || thirdPartyHeader.sectorId =='KDS' || thirdPartyHeader.sectorId =='IG1' || thirdPartyHeader.sectorId =='NDX'){
                if(thirdPartyHeader.proformaDays == '' && thirdPartyHeader.proformaHours == '' && thirdPartyHeader.proformaMins == ''){
                    warningMsg+="<li>Please Select Proforma Hours Days and Mins!</li>"
                    //logger.logError('Please Select Proforma Hours Days and Mins!');
                    isValid = false;
                }          
                if(thirdPartyHeader.proformaDays == '0'&& thirdPartyHeader.proformaHours == '0' && thirdPartyHeader.proformaMins == '0'){
					warningMsg+="<li>Please Enter Valid Input Proforma Days Hours and Mins!</li>";
                    isValid = false;
				
				}
            }
                 
            /*else if($scope.thirdPartyHeader.voyageNo == '' && ($scope.thirdPartyHeader.isFirstVoyage=='' || $scope.thirdPartyHeader.isFirstVoyage=='N')){
                warningMsg+="<li>Please Select First Voyage / Previous Voyage</li>"
                    isValid=false;
            }*/
         if(isValid){   
            /*if(thirdPartyHeader.vesselCode != null || thirdPartyHeader.vesselCode != '' && isValid){
                thirdPartyHeader.vesselCode=thirdPartyHeader.vesselCode+"-";
            }*/
             if($scope.thirdPartyHeader.voyageNo != ''){
                 $scope.thirdPartyHeader.isFirstVoyage='N';
             }
            console.log($scope.thirdPartyHeader)
            console.log(thirdPartyHandsonData)
            var objThirdPartyVoyageData={
                    thirtyPartyVoyageHeader : $scope.thirdPartyHeader,
                    voyageDtlList  : thirdPartyHandsonData,
                    voyageFlag:flag
            }
      
           console.log(objThirdPartyVoyageData);
            
            
            if(thirdPartyHeader.sectorId=="ADHOC" && thirdPartyHeader.activityCode!='A0003'){
                logger.logError('ADHOC Voyages are not allowed for this activity!');
                
           }
//           else if(thirdPartyHeader.companyCode == undefined || thirdPartyHeader.companyCode == '' || thirdPartyHeader.companyCode == null){
//               logger.logError('Flag should not be empty');
//            }
            else{
    $http.post('voyage/thirdPartyVoyage/saveThirdPartyVoyage',objThirdPartyVoyageData).success(function(data){
                console.log(data);
                if(data.status == 'true'){
	   
                    if(flag == "E"){
                        logger.logSuccess('Third Party Voyage Updated Successfully.')
                    }else{
                    logger.logSuccess('Third Party Voyage Saved Successfully.')
                    }
                    /*if(data.purchaseQutMsg != null && data.purchaseQutMsg != ''){
                        logger.logError(data.purchaseQutMsg); 
                        var dtlList = $.grep(thirdPartyHandsonData, function(n, i) {
                            return $.inArray(i, data.removedIndex) ==-1;
                        });
                        thirdPartyHandson.updateSettings({data:dtlList});
                    }*/
                    $scope.viewMode();
                }
                else if(data.status == 'Exist'){
                    logger.logError('Voyage already Exist.')
                }else if(data.status == 'RepeatPort'){
                    logger.logError('Repeated ports are not allowed in Third party!')
                }else if(data.status == 'false'){
                    logger.logError('Third Party Voyage Not Saved.');
                    logger.logError( data.message);
                    /*if(data.purchaseQutMsg != null && data.purchaseQutMsg != ''){
                        logger.logError(data.purchaseQutMsg); 
                    }*/
                }else if(data.status == 'PreviousVoyage'){
                    logger.logError(data.message);
                }
                else{
                    logger.logError(data.status +" Service Can't Be Added.");
                }
                if((data.message != null && data.message != '' && 
                        data.message != 'null' && data.message!='Repeated ports are not allowed in Third party!') && data.status != 'PreviousVoyage'){
                    objThirdPartyVoyageData.message=data.message;
                    logger.logError(data.message);
                    $http.post('voyage/thirdPartyVoyage/sendMail', objThirdPartyVoyageData).success(function(result) {
                        if (result.success == true) {
                            logger.logSuccess('Mail Sending Successfully.');

                        } else {
                            logger.logSuccess('Mail Not Sending.')
                        }
                    })
                }
                /*if(data.purchaseQuotMailMsg != null && data.purchaseQuotMailMsg != '' && 
                        data.purchaseQuotMailMsg != 'null'){
                    objThirdPartyVoyageData.purchaseQuotMailMsg=data.purchaseQuotMailMsg;
                    $http.post('voyage/thirdPartyVoyage/sendMailForPurchaseQuote', objThirdPartyVoyageData).success(function(result) {
                        
                    })
                }*/
               
                
    })
        }error(function(data){
            logger.logError("Error Please Try Again");
        })
       }else{
           logger.logError("\n"+warningMsg);
           isValid=true;
       }
    }
   
        
        $("#sch_end_date").on("dp.change", function(e) {
            var from = $scope.thirdPartyHeader.schStartDate;
            if(from != '' && from != null){
                var dateTime=from.split(' ');
                var time=dateTime[1].split(':')
                var date = dateTime[0].split("/");
                from = new Date(date[2], date[1] - 1, date[0],time[0],time[1]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("End date should be greater than start Date");
                    $scope.thirdPartyHeader.schEndDate=' ';
                }
            }

        });
        $("#sch_start_date").on("dp.change", function(e) {
              var to = $scope.thirdPartyHeader.schEndDate;
              var from = e.date._d;
               if(from != '' && from != null){
                      var selectedDate=$('#sch_start_date').find(':text').val();
                      $scope.thirdPartyHeader.schStartDate=selectedDate;
                      thirdPartyHandson.setDataAtRowProp(0,'eta',selectedDate);
                  }
              

          });
    }
    
    
    
    function customRenderer(instance, td) {
        $('#thirdParty thead:last th:eq(0)').css({'border-right':'0px'})
        Handsontable.renderers.TextRenderer.apply(this, arguments);
          td.style.borderRight = '0px';
        return td;
      }
    $('#thirdParty thead:last th:eq(0)').css({'border-right':'0px'})
    
    
        $scope.buildHandsonHeader =function(){
            $('table.htCore thead').html('');
            $('table.htCore thead').append('<tr></tr>')
            $('table.htCore thead').append('<tr>'
                    +'<th colspan=2>VOYAGE*</th>'
                    +'<th>FROM<br>PORT</th>'
                    +'<th>ETA*</th>'
                    + '<th colspan=2>BERTHING<br>TIME</th>' 
                    + '<th>ETB</th>'
                    +'<th colspan=2>PORT STAY</th>'
                    +'<th>PORT STAY<br>CONTIGENCY</th>'
                    +'<th>ETD</th>'
                    +'<th>TO PORT</th>'
                    +'<th> DISTANCE</th>'
                    +'<th>SPEED</th>'
                    +'<th colspan=2> STEAMING <br> TIME</th>'
                    +'<th>STEAMING<br>CONTIGENCY</th>'
                    +'<th>ROT NO</th>'
                    +'<th>LEG</th>'
					+'<th>REMARKS</th>'
                    +'<th>Next<br>Voyage</th>'
                    +'<th></th>'
                   +'</tr>');
            $('table.htCore thead').append('<tr>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th>Hr</th><th>Min</th>'
                    +'<th></th>'
                    +'<th>Hr</th><th>Min</th>'
                    +'<th>Hr</th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th>Hr</th><th>Min</th>'
                    +'<th>Hr</th>'
                    +'<th></th>'
					+'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'<th></th>'
                    +'</tr>'); 
        }
  
    
 $('table.htCore thead').closest('.wtHolder').css('overflow','hidden');
    
    var vslRowObject = {row:0,col:0,rowspan:1,colspan:1};
    var vogRowObject = {row:0,col:1,rowspan:1,colspan:1};
    function vesselsumRowSpan(instance,row){
        var rowNum = row;
        var currentRowSpan = $scope.vesselMergeCells.length;
       var totalLength= $scope.handsonData.length;
       var handsonLength = instance.countRows();
      
       if(totalLength == 1){
           $scope.addRowIndex.push(row)
       }
        if(rowNum == 0){
            $scope.currentRow = {} ;
            angular.copy(vslRowObject,$scope.currentRow);
            $scope.vesselMergeCells = [];
            $scope.vesselMergeCells.push({row:0,col:0,rowspan:1,colspan:1});
        }
        else{
            if((instance.getDataAtCell(row,0)) === instance.getDataAtCell(row-1,0)){
                var rowSpan = $scope.vesselMergeCells[currentRowSpan-1].rowspan;
                rowSpan++;
                if(rowSpan <= $scope.handsonData.length)
                    $scope.vesselMergeCells[currentRowSpan-1].rowspan = rowSpan;
                
                if(totalLength == row+1){
                    $scope.addRowIndex.push(row);
                }
               }
            else {
                $scope.addRowIndex.push(row-1);
                $scope.currentRowSel = {} ;
                angular.copy(vslRowObject,$scope.currentRowSel);
                $scope.vesselMergeCells.push($scope.currentRowSel);
                $scope.vesselMergeCells[currentRowSpan].row = rowNum;
            }
        }
    }
    function voyagesumRowSpan(instance,row){
        var rowNum = row;
        var currentRowSpan = $scope.voyageMergeCells.length;
        if(rowNum == 0){
            $scope.currentRow = {} ;
            angular.copy(vogRowObject,$scope.currentRow);
            $scope.voyageMergeCells = [];
            $scope.voyageMergeCells.push($scope.currentRow);
        }
        else{
            if((instance.getDataAtCell(row,1)) === instance.getDataAtCell(row-1,1)){
                var rowSpan = $scope.voyageMergeCells[currentRowSpan-1].rowspan;
                rowSpan++;
                if(rowSpan <= $scope.handsonData.length)
                    $scope.voyageMergeCells[currentRowSpan-1].rowspan = rowSpan;
               }
            else {
                $scope.currentRowSel = {} ;
                angular.copy(vogRowObject,$scope.currentRowSel);
                $scope.voyageMergeCells.push($scope.currentRowSel);
                $scope.voyageMergeCells[currentRowSpan].row = rowNum;
            }
        }
    }
    


//******************************Priority Allocation********************************************//
    $scope.vesselSectorData = {
            vesselTab:[],
            priorityTab:[],
            vesFromDate:'',
            vesToDate:''
        };
   var objOfPriority = {
            slNo : '',
            select : '',
            mloCode : '',
            polCode : '',
            capacity : '',
            totalTeus :'',
            percentage : '',
            weight : ''

        } ;
   var objOfVesselAlloc = {
           slNo : '',
           select : '',
           mloCode : '',
           totalTeus :'',
           percentage : '',
           weight : ''

       } ;
   $scope.customerList=[];
   $scope.polList=[];
   $scope.jvPartnerList=[];
   $scope.vesselSectorData.priorityTab.push(objOfPriority);
   $scope.vesselSectorData.vesselTab.push(objOfVesselAlloc);
   var flag='';
   $scope.getPriorityDropdownValue = function(){
       $http.post('voyage/planVoyage/getPriorityDropdownValue').success(function(data) {
           console.log(data)
           $scope.customerList = data.customerList;
           $scope.polList = data.polList;
           $scope.jvPartnerList=data.jvPartnerList;
       }).error(function(data) {
   
       });
   }
   $scope.getPriorityDropdownValue();
    $scope.addRowPriority = function(priorityTab) {
        var objOfPriority = {
                slNo : '',
                select : '',
                customerCode : '',
                pol : '',
                totalTeus :'',
                percentage : '',
                weight : ''

            } ;
        priorityTab.push(objOfPriority);
        $scope.getPriorityDropdownValue();
    }
    $scope.addRowVesselAlloc = function(vesselTab) {
            var table = {
                    slNo : '',
                    select : '',
                    mloCode : '',
                    totalTeus :'',
                    percentage : '',
                    weight : ''
            };

            vesselTab.push(table);
            $scope.getPriorityDropdownValue();
        }
    
    $scope.removeRow = function(table,flag) {
        $scope.tablerow=[];
        angular.forEach(table, function(table, index) {
            var check =table.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "" ) {
                $scope.tablerow.push(table);
            }else{

            }
        });
        if(flag=='P'){
        $scope.vesselSectorData.priorityTab=$scope.tablerow;
        }else{
            $scope.vesselSectorData.vesselTab=$scope.tablerow;
        }
    };

    if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
        flag='E';
    }else{
        flag='S'
    }
    if(flag == 'S'){
    $scope.vesselAllocationList=function(obj){
        //debugger
        $http.post('voyage/thirdPartyVoyage/getVesselAllocationList',obj).success(function(data){
            $scope.vesselSectorData.vesselTab=data.vesselTab;
            $scope.vesselSectorData.priorityTab=data.priorityTab;
            $scope.vesselSectorData.vesFromDate=data.vesselTab[0].vesFromDate;
            $scope.vesselSectorData.vesToDate=data.vesselTab[0].vesToDate;
            
            // -- Edited
            // Getting vessel allcoation data from VESSEL_SERVICE_MASTER in "Add" Page
            $scope.thirdPartyHeader.ebAllocation=data.vesselTab[0].ebAllocation;
            $scope.thirdPartyHeader.ebAllocationWeight=data.vesselTab[0].ebAllocationWeight;
            $scope.thirdPartyHeader.wbAllocation=data.vesselTab[0].wbAllocation;
            $scope.thirdPartyHeader.wbAllocationWeight=data.vesselTab[0].wbAllocationWeight;
            $scope.thirdPartyHeader.nbAllocation=data.vesselTab[0].nbAllocation;
            $scope.thirdPartyHeader.nbAllocationWeight=data.vesselTab[0].nbAllocationWeight;
            $scope.thirdPartyHeader.sbAllocation=data.vesselTab[0].sbAllocation;
            $scope.thirdPartyHeader.sbAllocationWeight=data.vesselTab[0].sbAllocationWeight;
        })
    }
    }
    
    
    $scope.saveVoyagePriority=function(vesselSectorForm,data,allocationType){
        if (new validationService().checkFormValidity(vesselSectorForm)) {
        var tabData=[];var allocation='';var isValid=true;
       if($scope.thirdPartyHeader.voyageId != null && $scope.thirdPartyHeader.voyageId !=''){
        if(allocationType == 'V'){
            tabData=data.vesselTab;
            allocation='Vessel';
        }else{
            tabData=data.priorityTab;
            allocation='Priority';
        }
        if(data.vesFromDate == null || data.vesFromDate =='' ){
            logger.logError('Please Select From Date');isValid=false;
        }
        else if(data.vesToDate == null || data.vesToDate =='' ){
            logger.logError('Please Select To Date');isValid=false;
        }else if(tabData ==0 ){
            logger.logError('Vessel allocation details are mandatory');isValid=false;
        }
        var obj={
            'priorityTab':tabData,
            'thirtyPartyVoyageHeader':$scope.thirdPartyHeader,
            'voyageFlag':flag,
            'allocationType':allocationType,
            'vesFromDate':data.vesFromDate,
            'vesToDate':data.vesToDate
        }
      if(isValid){
        $http.post('voyage/thirdPartyVoyage/saveVoyagePriority',obj).success(function(result){
            if(result.success){
                logger.logSuccess(allocation+' allocation Saved .')
            }else{
                logger.logError(allocation+' allocation not Saved .')
            }
        })
      }
       }else{
           logger.logError('Voyage not exist.')
       }
        }else{
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew(vesselSectorForm.$validationSummary), 555000, 'trustedHtml');
                       }
         
    }
    if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
        $http.post('voyage/thirdPartyVoyage/editVoyagePriority',$location.search().voyageId).success(function(data){
            console.log(data)
            $scope.vesselSectorData.priorityTab=data.priorityTab;
            $scope.vesselSectorData.vesselTab=data.vesselTab;
            $scope.vesselSectorData.vesFromDate=data.vesFromDate;
            $scope.vesselSectorData.vesToDate=data.vesToDate;
        })
    }
    
    
    // --------------- Added export
    
	$scope.exportData = function() {
		
		
		var myURL = 'voyage/thirdPartyVoyage/exportExcel';
		$http({
			url: myURL,
			data: $scope.thirdPartyHeader,
			method: 'post',
			dataType: 'json',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json'
			}
		}).success(function(data) {
			if (data.success == true) {
				$("#tbPdfExport").bind('click', function() {});
				$('#tbPdfExport').simulateClick('click');
				logger.logSuccess("Excel Exported Successfully");
			} else {
				logger.logError(data.message);
			}
		}).error(function(data) {
				logger.logError("Error while export excel");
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
