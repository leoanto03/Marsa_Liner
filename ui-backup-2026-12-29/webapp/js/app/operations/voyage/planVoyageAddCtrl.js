'use strict';
app.factory('PLANVOYAGEADD', function($http, $q, logger) {
    var PLANVOYAGEADD = new Object();
    PLANVOYAGEADD.getPlanHeaderList = function(formCode) {
        var vesselData = $q.defer();
        $http.post('voyage/planVoyage/addPlanVoyageHeaderList', formCode).success(function(planVoyageResultBean) {
            if (planVoyageResultBean.success = true) {
                vesselData.resolve(planVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return vesselData.promise;
    }
    
    PLANVOYAGEADD.getServiceList = function(planVoyageHeader){
        var serviceData=$q.defer();
        $http.post('voyage/planVoyage/getServiceList',planVoyageHeader).success(function(planVoyageResultBean){
            if (planVoyageResultBean.success = true) {
                serviceData.resolve(planVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return serviceData.promise;
    }
    
    PLANVOYAGEADD.getVoyageDtlList = function(planVoyageHeader){
        var voyageDtlData=$q.defer();
        $http.post('voyage/planVoyage/getVoyageDtlList',planVoyageHeader).success(function(planVoyageResultBean){
            if(planVoyageResultBean.success == true){
                voyageDtlData.resolve(planVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logErroe("Error Please Try Again");
        })
        return voyageDtlData.promise;
    }
    
    PLANVOYAGEADD.getEditPlanHeaderList = function(planVoyageHeader){
        var editVoyageHeaderData=$q.defer();
        $http.post('voyage/planVoyage/getEditPlanVoyageHeaderList',planVoyageHeader).success(function(planVoyageResultBean){
            if(planVoyageResultBean.success == true){
                editVoyageHeaderData.resolve(planVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logError("Error Please Try Again");
        })
        return editVoyageHeaderData.promise;
    }
    
    PLANVOYAGEADD.getEditVoyageDtlList =function(planVoyageHeader){
        var editVoyageDtlData=$q.defer();
        $http.post('voyage/planVoyage/getEditVoyageDtlList',planVoyageHeader).success(function(planVoyageResultBean){
            if(planVoyageResultBean.success == true){
                editVoyageDtlData.resolve(planVoyageResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logErroe("Error Please Try Again");
        })
        return editVoyageDtlData.promise;
    }
    
   /* PLANVOYAGEADD.checkClosedVoyage =function(planVoyageHeader){
        alert(1)
        var closedStatus=$q.defer();
        $http.post('/voyage/planVoyage/checkClosedVoyage',planVoyageHeader).success(function(status){
            if(planVoyageResultBean.success == true){
                closedStatus.resolve(status);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data){
            logger.logErroe("Error Please Try Again");
        })
        return closedStatus.promise;
    }*/
    return PLANVOYAGEADD;

})
app.controller('planVoyageAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,validationService,toaster,
        $location, $filter, utilsService, PLANVOYAGEADD, $state, sharedProperties, $controller) {
    $scope.vesselList = [];
    $scope.companyList =[];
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
    $scope.terminalList=[];
    $scope.mloShortNameList=[];
    $scope.addNewRowIndex ='';
    $scope.copyVoyageId='';
    $scope.preScheduledStartDate='';
    $scope.preScheduledEndDate='';
    $scope.speed='0';
    $scope.totalPortStayTime='0';
    $scope.totalSteamingTime='0';
    $scope.totalVoyageTime='0';
    $scope.isEdit=false;
    var isRender = true;
    $scope.isClosed=false;
    $scope.isView=false;
    $scope.preVoyageFlag = false;
    
    $scope.voyagecheck=false;
    $scope.voyageList1 = [];
    
    var checkboxIndex=1;
    $scope.legList = ['WB','EB', 'NB','SB'];
    
    var formCode = $('#form_code_id').val();
    
    $scope.hourExp = /^[0-9]{1,10}$/;
    $scope.minExp=/^[0-9]{1,10}$/;
    $scope.speedExp=/^[0-9]{1,10}$/;
        $scope.planVoyageHeader ={
      voyageId:'',
      vesselCode:'',
      companyCode:'',
      /*activityCode:'A0001',*/
      activityCode:'',
      schStartDate:'',
      portCost:'',
      miscCost:0,
      gobunkerCost:'',
      sectorId:'',
      nextsectorId :'',
      schEndDate:'',
      hireCost:'',
      otherExpenses:0,
      reasonId:'',
      activityeId:'',
      foBunkerCost:'',
      vlsfobunkerCost:'',
      thcCost:'',
      ipaSteve:'',
      lsmgobunkerCost:'',
      agencyCost:0,
      voyageNo:'',
      proformaInsurance:0,
      proformaDays:'',
      proformaHours:'',
      proformaMins:'',
      mloShortName:'MARSALINER',
      charterLiability:0,
      awrp:0,
      addComm:0,
      ewri:0,
      focusFlag:'',
      preVoyageRequired : false,
      // --Edited
      ebAllocation: '0',
      ebAllocationWeight: '0',
      wbAllocation: '0',
      wbAllocationWeight: '0',
      nbAllocation: '0',
      nbAllocationWeight: '0',
      sbAllocation: '0',
      sbAllocationWeight: '0'
      // -- Edited
    };
    $scope.reasonList=[{id:'Dry Dock',text:'Dry Dock'},
                       {id:'OFF Hire',text:'OFF Hire'},
                       {id:'Repair',text:'Repair'},
                       {id:'Voyage Cut',text:'Voyage Cut'},
                       {id:'Bunker Supply',text:'Bunker Supply'}]
    $scope.getPlanHeaderList = function() {
        $scope.tempList = PLANVOYAGEADD.getPlanHeaderList(formCode);
        $scope.tempList.then(function(data) {
            console.log(data)
            $scope.vesselList = data.vesselList;
            $scope.speed=14;
            $scope.activityTypes = data.activityTypes;
            $scope.mloShortNameList=data.mloShortNameList;
            $scope.planVoyageAddHandson();
            if( $location.search().vesselCode != undefined){
                $scope.planVoyageHeader.vesselCode=$location.search().vesselCode;
            }
            if( $location.search().vesselName != undefined){
                $scope.planVoyageHeader.vesselName=$location.search().vesselName;
            }
            
            $('#sch_start_date').find(':text').attr('disabled','disabled')
            $('#sch_end_date').find(':text').attr('disabled','disabled')
        })
        
        $http.get('app/usermaster/getCompanyListVoyFlag?formCode='+$('#form_code_id').val()).success(function(datas) {
            //debugger;           
            $scope.companyList = datas;   
            }).error(function(datas) {
        }); 

    }
    
    $scope.add =function(){
        $location.url('operations/voyage/planVoyage/add');
    }
    $scope.getPlanHeaderList();
    
    
    $http.get('voyage/planVoyage/getsectorList').success(function(datas) {

        $scope.nextserviceList = datas.sectorList;     

    }).error(function(data) {

    });
    
    $scope.$watchCollection('[planVoyageHeader.vesselCode, planVoyageHeader.schStartDate]', function(newVal, oldVal) {
        if (newVal != '' && newVal != undefined) {
            $http.post('voyage/planVoyage/getPreviousVoyage', $scope.planVoyageHeader).success(function(datas) {
                if (datas.success && $scope.isEdit == false) {
                    $scope.planVoyageHeader.voyageNo = datas.preVoyage;
                }
            }).error(function(data) {
            });
        }
    });
    
    $scope.preVoyageValidation = function(isChecked){
        if(isChecked){
           $scope.preVoyageFlag = true;
           $scope.planVoyageHeader.preVoyageRequired = true;
           $scope.planVoyageHeader.voyageNo = '';
        }else{
           $scope.preVoyageFlag = false;
           $scope.planVoyageHeader.preVoyageRequired = false;
           if($scope.isEdit){
               $scope.planVoyageHeader.voyageNo = $scope.prevVoyage;
           } else {
               $http.post('voyage/planVoyage/getPreviousVoyage', $scope.planVoyageHeader).success(function(datas) {
                   if (datas.success) {
                        $scope.planVoyageHeader.voyageNo = datas.preVoyage;
                   }
              }).error(function(data) {
              });
           }
        }
    };
    
//   $scope.$watchCollection('[planVoyageHeader.vesselCode]', function(newValue,oldValue)  {
//            $scope.planVoyageHeader.voyageNo = ''
//            $scope.voyageList1 = [];
//            if($scope.planVoyageHeader.vesselCode != ''){
//                
//                $http.get('app/commonUtility/voyageList1?vesselCode='+$scope.planVoyageHeader.vesselCode).success(function(data) {
//                    $scope.voyageList1 = data;
//                    if(data.length==0){
//                        $scope.planVoyageHeader.isFirstVoyage='N';
//                    }
//                    
//                    if( $scope.prevVoyage!=null &&  $scope.prevVoyage!=undefined){
//                        $scope.planVoyageHeader.voyageNo = $scope.prevVoyage;
//                    }
//                    
//                });
//               
//               // $scope.onChangeVesselNew($scope.thirdPartyHeader.vesselCode);
//            }
//        });
        
    
     
    if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
        //debugger
        $scope.isEdit=true;
        $scope.planVoyageHeader.voyageId=$location.search().voyageId;
        $scope.planVoyageHeader.sectorId=$location.search().sectorId;
        $scope.planVoyageHeader.focusFlag=$location.search().focusFlag;
        $scope.tempList = PLANVOYAGEADD.getEditPlanHeaderList($scope.planVoyageHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            $scope.voyagecheck =  data.voyRotCheck;
            console.log($scope.voyagecheck);
            var planHeader=data.editPlanVoyageHeaderList[0];
            $scope.planVoyageHeader.preVoyageRequired=data.editPlanVoyageHeaderList[0].preVoyageRequired;
            $scope.planVoyageHeader=planHeader;
            
			$scope.planVoyageHeader.ebAllocation = $scope.planVoyageHeader.ebAllocation || '0';
			$scope.planVoyageHeader.ebAllocationWeight = $scope.planVoyageHeader.ebAllocationWeight || '0';
			$scope.planVoyageHeader.wbAllocation = $scope.planVoyageHeader.wbAllocation || '0';
			$scope.planVoyageHeader.wbAllocationWeight = $scope.planVoyageHeader.wbAllocationWeight || '0';
			$scope.planVoyageHeader.nbAllocation = $scope.planVoyageHeader.nbAllocation || '0';
			$scope.planVoyageHeader.nbAllocationWeight = $scope.planVoyageHeader.nbAllocationWeight || '0';
			$scope.planVoyageHeader.sbAllocation = $scope.planVoyageHeader.sbAllocation || '0';
			$scope.planVoyageHeader.sbAllocationWeight = $scope.planVoyageHeader.sbAllocationWeight || '0';
			
            $scope.prevVoyage=data.editPlanVoyageHeaderList[0].voyageNo;
            $scope.planVoyageHeader.voyageNo=data.editPlanVoyageHeaderList[0].voyageNo;
            if( $location.search().vesselCode != undefined){
                $scope.planVoyageHeader.vesselCode=$location.search().vesselCode;
            }
            if( $location.search().vesselName != undefined){
                $scope.planVoyageHeader.vesselName=$location.search().vesselName;
            }
			
            
        })
    }else if($location.search().voyageId != undefined){
        //debugger
        $scope.planVoyageHeader.voyageId=$location.search().voyageId;
        $scope.tempList = PLANVOYAGEADD.getEditPlanHeaderList($scope.planVoyageHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            var planHeader=data.editPlanVoyageHeaderList[0];
            $scope.prevVoyage=data.editPlanVoyageHeaderList[0].voyageNo;
            $scope.planVoyageHeader.voyageNo=data.editPlanVoyageHeaderList[0].voyageNo;
            $scope.planVoyageHeader.preVoyageRequired=data.editPlanVoyageHeaderList[0].preVoyageRequired;
            $scope.preScheduledStartDate=planHeader.schStartDate;
            $scope.preScheduledEndDate=planHeader.schEndDate;
            $scope.tempList = PLANVOYAGEADD.getVoyageDtlList(planHeader);
            $scope.tempList.then(function(data){
               if(data.voyageDtlList.length >0 && data.voyageDtlList[0].voyageId!=''){
                   $scope.copyVoyageId=data.voyageDtlList[0].voyageId;
                   console.log($scope.copyVoyageId);
                   $scope.planVoyageHeader=planHeader;
                   $scope.prevVoyage=data.editPlanVoyageHeaderList[0].voyageNo;
                   $scope.planVoyageHeader.voyageNo=data.editPlanVoyageHeaderList[0].voyageNo;
               }else{
                  logger.logError("Voyage schedule doesn't exist."); 
                  $scope.cancel();
               }
            });
           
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
          //   div1.style.visibility = "hidden";
             div1.title='click to add port';
             td.appendChild(div1);
             }
             $(div1).on('click', function() {
                 if (instance.getDataAtCell(row, 10) != null && instance.getDataAtCell(row, 10) != ''){
                   instance.alter('insert_row', row+1);
                   instance.setDataAtCell(row+1, 12,14);
                   instance.setDataAtCell(row+1, 11,0);
                   instance.setDataAtCell(row+1, 3,2);
                   instance.setDataAtCell(row+1, 4,0);
                   instance.setDataAtCell(row+1, 6,0);
                   instance.setDataAtCell(row+1, 7,0);
                   instance.setDataAtCell(row+1, 8,0);
                   instance.setDataAtCell(row+1, 13,0);
                   instance.setDataAtCell(row+1, 14,0);
                   instance.setDataAtCell(row+1, 15,0);
                   instance.setDataAtCell(row+1, 16,0);
                 $scope.addRowSpan(row,this);
                 $scope.renderMergeCell();
                 if(!$(this).parent().prev().find('.next_voyage').is(':checked')){
                     $('.next_voyage:checked').eq(0).parent().parent().nextAll().find('.next_voyage').prop('checked',true);
                     $('.next_voyage:checked').eq(0).prop('checked',false);
                 }else if($('.next_voyage').is(':checked')){
                     $('.next_voyage:checked').eq(0).parent().parent().nextAll().find('.next_voyage').prop('checked',true);
                     }
                 }else{
                     logger.logError('please select end port')
                 }
                 
          });
             if(isRender){
                 vesselsumRowSpan(instance,row);   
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
                  }, function(reason) {
                      console.log('Modal promise rejected. Reason: ', reason);
                  });
                
         });
            
               
         return td;
     }
    
    $scope.handsonCol= [
                 
                     {
                         data : 'voyageId',type : 'text',readOnly:true
                     },
                    
                     {
                         data : 'fromPort',type : 'autocomplete',source : $scope.startportList
                     }, 
                     {
                         data : 'eta',type:'date'
                     },
                     {
                         data : 'berthingHour', type : 'text',validator : $scope.hourExp,allowInvalid : false
                     }, 
                     {
                         data : 'berthingMin',type : 'text',validator : $scope.minExp,allowInvalid : false
                     }, 
                     {
                         data : 'etb',type : 'text',readOnly : true
                     },
                     {
                         data : 'portStayHour',type:'text',validator: $scope.hourExp,allowInvalid: false
                     },
                     {
                         data : 'portStayMin',type:'text',validator:$scope.minExp,allowInvalid: false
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
                         data : 'outValue',
                         type : 'text',
                         validator : $scope.hourExp,
                         allowInvalid : false
                     }
                     ,
                     {
                         data : 'zoneValue',
                     }
                     , 
                     {
                         data : 'leg',
                         type : 'autocomplete',
                         source : $scope.legList,
                     }
                     ,
                     {
                         data : 'rotationId', renderer: $scope.customRenderer
                     },
                     {
                         data : 'voyage_remarks',type :'text'
                     },
                     {
                         data : 'nextVoyage',renderer:check_box_renderer,readOnly:true
                     },
                     {
                         data : 'button',renderer:delete_row_renderer,readOnly:true
                     }
               ];
    

    
    $scope.planVoyageAddHandson= function() {
        var container = document.getElementById('planVoyage'), save = $('save'), planVoyageHandson;
        planVoyageHandson = new Handsontable(container, {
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
            colWidths :  [60,50,70,40,40,70,40,40,60,70,50,50,50,50,40,60,30,30,30,50,70,50,30],
            onSelection:function(r, c, r2, c2){
                
            },
              afterInit : function(){
                  $scope.buildHandsonHeader();    
                  
              },
              afterRender :function(){
                  var addFlag=true;
                      angular.forEach($scope.addRowIndex,function(value,key){
                        //  $('#planVoyage').find('table tbody tr:eq('+value+')').find('.add_voyage').css('visibility','');
                          if(value == 0){
                              $('.del_voyage:eq('+value+')').closest('tr').find('td[rowspan]:first').css('background','rgb(229, 247, 7)')
                          }else{
                              if(addFlag){
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background','rgb(229, 247, 7)');
                                  addFlag=false;
                              }else{
                                  $('.del_voyage:eq('+value+')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background','rgb(68, 234, 45)');
                                  addFlag=true;
                              }
                          }
                      });
                      if($location.search().focusFlag == 'V'){
                          $('.del_voyage,.add_voyage').css('visibility','hidden');
                          $('td[rowspan]').css('background','white');
                          $('.next_voyage').prop('disabled','true');
                      } 
                      $('#port_1').css('visibility','hidden');
                    
                     if($scope.handsonData.length > 0)
                         timeCalculation($scope.handsonData.length);
                     //For check box event
                     $('.next_voyage').click(function(){
                         if($(this).is(':checked')){
							$scope.planVoyageHeader.schEndDate=$(this).parent().parent().find('td:eq(2)').text().substring(0,16);
							$('#sch_end_date').find(':text').val($(this).parent().parent().find('td:eq(2)').text().substring(0,16));
                         $(this).parent().parent().nextAll().find('.next_voyage').prop('checked',true)
                         }
                         else
                         {
							var len = $scope.handsonData.length-1;
							$scope.planVoyageHeader.schEndDate=$scope.handsonData[len].eta;
							$('#sch_end_date').find(':text').val($scope.handsonData[len].eta);
                         $('.next_voyage:checked').prop('checked',false);
                         }
                         })
              },
              afterChange : function(change, source) {
                  $scope.buildHandsonHeader();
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
                          etbFormula(planVoyageHandson, selectedRowNum, colIndex)
                          
                      }else if(selectedColumn[1] == 'portStayHour' || selectedColumn[1] == 'portStayMin' ||
                              selectedColumn[1] =='portStayContHour'){
                           etdFormula(planVoyageHandson, selectedRowNum, colIndex)
                           
                       }
                      else if(selectedColumn[1] =='toPort' || selectedColumn[1] == 'fromPort'){
                          var validPort=$filter('filter')($scope.startportList,selectedColumn[3],true);
                          if(validPort.length ==0 && selectedColumn[3] != ''){
                              logger.logError('Please select valid port');
                              planVoyageHandson.setDataAtRowProp(selectedRowNum,selectedColumn[1],selectedColumn[2],'loadData');
                          }else{
                          if(selectedColumn[2] != selectedColumn[3])
                              distanceCalculation(planVoyageHandson, selectedRowNum, colIndex);
                          }
                      }
                      else if(selectedColumn[1] =='speed'){
                          distanceAndSpeedFormula(planVoyageHandson, selectedRowNum, colIndex);
                      }else if(selectedColumn[1] == 'steamingContHour'){
                          etaFormula(planVoyageHandson, selectedRowNum, colIndex);
                      }
                      else if(selectedColumn[1] =='rotationId'){
                          setRotationNo(planVoyageHandson, selectedRowNum, colIndex);
                      }else if (selectedColumn[1] == 'outValue') {
                          if(selectedColumn[2] != selectedColumn[3])
                              etaFormula(planVoyageHandson, selectedRowNum, colIndex)
                        }

                    
                  }
                  
              
              },
              afterUpdateSettings:function(){
                  for (var index = 0; index < $scope.handsonData.length; index++) {
                      if (typeof $scope.handsonData[index] != 'undefined' && $scope.handsonData[index].loadingFlag=='Y') {
                      $('#planVoyage').find('table tbody tr:eq(' + index + ')').addClass('loaded_port')
                      }
                  }
              }
        })
        
        function etbFormula(planVoyageHandson, selectedRowNum, colIndex) {
            var eta = planVoyageHandson.getDataAtRowProp(selectedRowNum, 'eta');
            if (eta != '' && eta != null) {
                planVoyageHandson.setDataAtCell(selectedRowNum, 5, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(C' + colIndex + ',"MINUTES",E' + colIndex + '),"HOURS",D' + colIndex + '))');
                /* distanceCalculation(voyageHandson, selectedRowNum, colIndex); */
                etdFormula(planVoyageHandson, selectedRowNum, colIndex);
            }
        }
        
        
        function etdFormula(planVoyageHandson, selectedRowNum, colIndex){
            var eta=planVoyageHandson.getDataAtRowProp(selectedRowNum,'eta');
            if(eta != '' && eta != null){
                planVoyageHandson.setDataAtCell(selectedRowNum,9,'=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(F'+colIndex+',"MINUTES",H'+colIndex+'),"HOURS",G'+colIndex+'),"HOURS",I'+colIndex+'))');
                etaFormula(planVoyageHandson, selectedRowNum, colIndex);
                var endDate=planVoyageHandson.getDataAtRowProp(planVoyageHandson.countRows()-1,'eta');
                var startDate=planVoyageHandson.getDataAtRowProp(0,'eta');
                if( ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(2)').text().substring(0,16))!=null && ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(2)').text().substring(0,16))!='' && ($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(2)').text().substring(0,16))!=undefined){
					$scope.planVoyageHeader.schEndDate=$('.next_voyage:checked').eq(0).parent().parent().find('td:eq(2)').text().substring(0,16);
					$('#sch_end_date').find(':text').val($('.next_voyage:checked').eq(0).parent().parent().find('td:eq(2)').text().substring(0,16));
				}else{
					$('#sch_end_date').find(':text').val(endDate);
					 $scope.planVoyageHeader.schEndDate=endDate;
				}
                $('#sch_start_date').find(':text').val(startDate);
                $scope.planVoyageHeader.schStartDate=startDate;
                timeCalculation(planVoyageHandson.countRows());
            }
        }
        function etaFormula(planVoyageHandson, selectedRowNum, colIndex){
            var nextRowSpanIndex = $('.add_voyage:eq('+selectedRowNum+')').closest('tr').next().index(); 
            if(nextRowSpanIndex !=-1){
                
            var etd=planVoyageHandson.getDataAtRowProp(selectedRowNum,'etd') ;
            var steamingHour=planVoyageHandson.getDataAtRowProp(selectedRowNum,'steamingHour') ;
            var steamingMin= planVoyageHandson.getDataAtRowProp(selectedRowNum,'steamingMin');
            var distance =planVoyageHandson.getDataAtRowProp(selectedRowNum,'distance');
            var speed=planVoyageHandson.getDataAtRowProp(selectedRowNum,'speed');
            var endPort =planVoyageHandson.getDataAtRowProp(selectedRowNum,"endPort");
            if(etd !='' && etd!= null && steamingHour !=null && steamingMin !=null 
                    && distance != null && speed !=null){
                var nextRowIndex = selectedRowNum+1;
                var index = $('.add_voyage:eq('+selectedRowNum+')').closest('tr').nextAll().find('td[rowspan]:first').first().closest('tr').index();
                
                var exsitingValue= planVoyageHandson.getCell(nextRowIndex,0).innerHTML;
                
                planVoyageHandson.setDataAtCell(nextRowIndex,0,'=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(MOMENTADD(J'+colIndex+',"MINUTES",O'+colIndex+'),"HOURS",N'+colIndex+'),"HOURS",P'+colIndex+'),"HOURS",Q'+colIndex+'))');
                var nextEta= planVoyageHandson.getCell(nextRowIndex,0).innerHTML;
                planVoyageHandson.setDataAtCell(nextRowIndex,2,nextEta);
                planVoyageHandson.setDataAtCell(nextRowIndex,0,exsitingValue);
               
                }
            }
        }
        
        function distanceCalculation(planVoyageHandson,selectedRowNum,colIndex){
            $scope.fromPort =planVoyageHandson.getDataAtRowProp(selectedRowNum,"fromPort");
            $scope.toPort =planVoyageHandson.getDataAtRowProp(selectedRowNum,"toPort");
            var gtdata = planVoyageHandson.getData();
            var len = parseInt(gtdata.length);
            if ($scope.fromPort == $scope.toPort) {
                logger.logError("Consequtive ports are same, Please verify");
            } else if ($scope.toPort != null && $scope.toPort != '' && len > selectedRowNum + 1) {
                planVoyageHandson.setDataAtCell(selectedRowNum + 1, 1, $scope.toPort);
            }
            if ($scope.fromPort != null && $scope.fromPort != '' && $scope.toPort != null && $scope.toPort != '') {
            var portUrl="voyage/planVoyage/getDistance";
            $http({
                method:'post',
                url:portUrl,
                params:{
                    fromPort:$scope.fromPort,
                    toPort:$scope.toPort,
                    sector:$scope.planVoyageHeader.sectorId
                }
            }).success(function(data){
                if(data == '' || data == null){
                    planVoyageHandson.setDataAtCell(selectedRowNum,11,0);
                    planVoyageHandson.setDataAtCell(selectedRowNum,13,0);
                    planVoyageHandson.setDataAtCell(selectedRowNum,14,0);
                    planVoyageHandson.setDataAtCell(selectedRowNum,15,0);
                    etdFormula(planVoyageHandson, selectedRowNum, colIndex);
                }
                else{
                planVoyageHandson.setDataAtCell(selectedRowNum,11,data);
                distanceAndSpeedFormula(planVoyageHandson, selectedRowNum, colIndex);
                }
            })
            }
    }
    function distanceAndSpeedFormula(planVoyageHandson, selectedRowNum, colIndex){
        if(planVoyageHandson.getDataAtRowProp(selectedRowNum,'distance') != '' && planVoyageHandson.getDataAtRowProp(selectedRowNum,'speed') != '' &&
                planVoyageHandson.getDataAtRowProp(selectedRowNum,'distance') != 0 && planVoyageHandson.getDataAtRowProp(selectedRowNum,'speed') != '0'){
            planVoyageHandson.setDataAtCell(selectedRowNum,13,'=QUOTIENT(L'+colIndex+',M'+colIndex+')');
            planVoyageHandson.setDataAtCell(selectedRowNum,14,'=MOD(L'+colIndex+',M'+colIndex+')');
             }else{
                 planVoyageHandson.setDataAtCell(selectedRowNum,13,'=QUOTIENT(0,1)');
                 planVoyageHandson.setDataAtCell(selectedRowNum,14,'=MOD(0,1)');
             }
        etaFormula(planVoyageHandson, selectedRowNum, colIndex);
        timeCalculation($scope.handsonData.length)
    }
    
    function setRotationNo(planVoyageHandson, selectedRowNum, colIndex){
                var rotationNo=planVoyageHandson.getDataAtRowProp(selectedRowNum,'rotationId');
                var fromPort=planVoyageHandson.getDataAtRowProp(selectedRowNum,'fromPort');
                var gtdata = planVoyageHandson.getData();
                if(fromPort == 'JAL'){
                    angular.forEach($scope.terminalList,function(value,key){
                        for(var index=0;index<gtdata.length;index++)
                        {
                            var currentvoyageId= gtdata[selectedRowNum].voyageId;
                            var terminalPort=planVoyageHandson.getDataAtRowProp(index,'fromPort');
                            if(value.terminalCode == terminalPort ){
                                planVoyageHandson.setDataAtCell(index, 13,rotationNo,'loadData');
                            }
                        }
                    });
                }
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
            var steamingHour=0;var steamingMin=0;
            var portHour=planVoyageHandson.getDataAtRowProp(index,'portStayHour');
            var portContHour=planVoyageHandson.getDataAtRowProp(index,'portStayContHour');
            var portMin=planVoyageHandson.getDataAtRowProp(index,'portStayMin');
            if(planVoyageHandson.getCell(index,13) != null)
             steamingHour=planVoyageHandson.getCell(index,13).innerHTML;
            var steamingContHour=planVoyageHandson.getDataAtRowProp(index,'steamingContHour');
            if(planVoyageHandson.getCell(index,14) != null)
             steamingMin=planVoyageHandson.getCell(index,14).innerHTML;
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
    
    $scope.$watch('planVoyageHeader.vesselCode',function(newValue,oldValue){
        console.log($scope.planVoyageHeader)
        if(newValue != ''){
        if(($location.search().voyageId != undefined && $location.search().sectorId != undefined) || ($location.search().voyageId != undefined)){
            $scope.getServiceList();
            if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageList1?vesselCode=' + newValue).success(function(datas) {
                    $scope.voyageList1 = datas;
                    if(datas.length==0){
                        $scope.planVoyageHeader.isFirstVoyage='N'; 
                    }
                });
                if( $scope.prevVoyage!=null &&  $scope.prevVoyage!=undefined){
                    $scope.planVoyageHeader.voyageNo = $scope.prevVoyage;
                }
            }
        }else{
            $scope.planVoyageHeader.reasonId='';
            $scope.handsonData.splice(0,$scope.handsonData.length);
            planVoyageHandson.updateSettings({data:$scope.handsonData});
            if($scope.planVoyageHeader.vesselCode != ''){
                $scope.checkClosedVoyage($scope.planVoyageHeader);
                if (newValue != '' && newValue != undefined) {
                    $http.get('app/commonUtility/voyageList1?vesselCode=' + newValue).success(function(datas) {
                        $scope.voyageList1 = datas;
                        if(datas.length==0){
                            $scope.planVoyageHeader.isFirstVoyage='N'; 
                        }
                    });
                    if( $scope.prevVoyage!=null &&  $scope.prevVoyage!=undefined){
                        $scope.planVoyageHeader.voyageNo = $scope.prevVoyage;
                    }
                }
            }
        }
        }else{
            $scope.planVoyageHeader.sectorId='';
        }
    });
    
    $scope.checkClosedVoyage =function(planVoyageHeader){
        $scope.result=false;
        $http.post('voyage/planVoyage/checkClosedVoyage',planVoyageHeader).success(function(data){
            
            if(!data.success){
                if(data.message != null && data.message != ''){
                logger.logError('Previous voyage ['+data.message+'] for this vessel is not closed.Please close that to create new voyage.Please select reason')
                }else{
                    logger.logError('Previous voyage for this vessel is not closed.Please close that to create new voyage.Please select reason')
                }
              }else{
                  $scope.result=true;
                  $scope.getServiceList(); 
              }
        });
        return $scope.result;
}
    
    $scope.getServiceList = function(){
        $scope.tempList = PLANVOYAGEADD.getServiceList($scope.planVoyageHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            $scope.serviceList = data.serviceList;
            if( $location.search().sectorId != undefined){
                $scope.planVoyageHeader.sectorId=$location.search().sectorId;
            }
            
        })
    }
    
    $scope.$watch('planVoyageHeader.reasonId',function(newValue,oldValue){
        if(newValue !=''){
            $scope.getServiceList();
        }
    })
    
    $scope.$watch('planVoyageHeader.sectorId',function(newValue,oldValue){
        if(newValue !=''){
            //debugger
            $scope.getVoyageDtlList();
            $scope.vesselAllocationList($scope.planVoyageHeader);
        }else{
            $scope.planVoyageHeader.schStartDate='';$scope.planVoyageHeader.schEndDate='';
            $('#sch_start_date').find(':text').attr('disabled','disabled')
            $('#sch_end_date').find(':text').attr('disabled','disabled')
            $scope.handsonData.splice(0,$scope.handsonData.length);
            planVoyageHandson.updateSettings({data:$scope.handsonData});
        }
    })
        
        /*service on select function*/
        var nextVoyageIndexList=[];
        $scope.getVoyageDtlList = function(){
            //debugger
            if(($location.search().vesselCode != undefined && $location.search().sectorId != undefined) || ($location.search().voyageId != undefined)){
                $scope.tempList = PLANVOYAGEADD.getEditVoyageDtlList($scope.planVoyageHeader);
            }else{
            $scope.tempList = PLANVOYAGEADD.getVoyageDtlList($scope.planVoyageHeader);
            }
            $scope.handsonData.splice(0,$scope.handsonData.length);
            $('#portTime').val('');
            $('#steamingTime').val('') 
            $('#voyageTime').val('');
            $scope.tempList.then(function(data){
                $scope.handsonData.splice(0,$scope.handsonData.length);
                angular.forEach(data.terminalList,function(value,key){
                    $scope.terminalList.push(value);
                })
                var firCheckBox = 0;
				angular.forEach(data.voyageDtlList, function(value, key) {
					if (key == 0) {
						$scope.planVoyageHeader.schStartDate = value.eta;
					}
					
					if(data.voyageDtlList[key].nextVoyage=='Y' && firCheckBox==0){
						firCheckBox=key;
						$scope.planVoyageHeader.schEndDate = value.eta;
					}

					if (key + 1 == data.voyageDtlList.length && data.voyageDtlList[key].nextVoyage!='Y') {
						$scope.planVoyageHeader.schEndDate = value.eta;
					}

					if ($scope.copyVoyageId != '' && $location.search().sectorId == undefined && $location.search().voyageId != undefined) {
						if (value.voyageId != '')
							value.voyageId = $scope.copyVoyageId;
					}
					$scope.handsonData.push(value);
                });
                if(data.voyageDtlList.length == 0) {
                    /* $scope.reloadHandson();*/
                  }
                  else{
                      $('#sch_start_date').find(':text').removeAttr('disabled')
                       $('#sch_end_date').find(':text').removeAttr('disabled')
                      $scope.planVoyageHeader.voyageId=$scope.handsonData[0].voyageId;
                     for(var index=0;index<$scope.handsonData.length;index++){
                      vesselsumRowSpan(planVoyageHandson,index);
                      $scope.renderMergeCell();
                      }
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
                   console.log(data.voyageDtlList)
                   angular.forEach(data.voyageDtlList,function(value,key){
                       if(value.nextVoyage == 'Y'){
                           var index=key+1;
                           $('#port_'+index).prop('checked','checked');
                       }
                   });  
                  
                 //FOR HIDE LOADED PORTS
                   planVoyageHandson.updateSettings({
                       cells : function(row, col, prop) {
                           var cellProperties = {};
                           if (typeof data.voyageDtlList[row] != 'undefined' && data.voyageDtlList[row].loadingFlag=='Y') {
                              // $('.del_voyage:eq(' + row + ')').closest('tr').find('td').css('color', 'green');
                               $('.del_voyage:eq(' + row + ')').css('visibility', 'hidden');
                               if(data.voyageDtlList[row+1].loadingFlag!='Y' && prop=='toPort'){
                                   
                               }else{
                                   //cellProperties.readOnly = true;    
                               }
//                               console.log(row,col,prop);
                           }
                           return cellProperties;
                       }
                   }) 
            })
            console.log($scope.handsonData)
            planVoyageHandson.updateSettings({data:$scope.handsonData});
           
        }
        
        
        $scope.renderMergeCell = function(){
            $scope.mergeCells = [];
            $scope.mergeCells = $scope.mergeCells.concat($scope.vesselMergeCells);
            $scope.mergeCells = $scope.mergeCells.concat($scope.voyageMergeCells);
            isRender = false;
            planVoyageHandson.mergeCells = new Handsontable.MergeCells($scope.mergeCells);
            $scope.addRowIndex = [];
            console.log($scope.vesselMergeCells);
            angular.forEach($scope.vesselMergeCells,function(value){
               var addRowIndex = value.row+value.rowspan-1;
               $scope.addRowIndex.push(addRowIndex);
            });
            planVoyageHandson.render(); 
           }
       /* $scope.renderMergeCell();*/
        $scope.cancel = function() {
             $location.path("operations/voyage/planVoyage");
          };
        
        $scope.deleteRow = function(){
            var $container = $("#scheduleVoyage");
            var data = planVoyageHandson.getData();
            if (data.length > 1) {
                planVoyageHandson.alter('remove_row', parseInt(data.length - 1));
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
                            planVoyageHandson.setDataAtCell(value.row, 0,vsl_voyage_dt_bean.vesselCode);
                            planVoyageHandson.setDataAtCell(value.row, 1,vsl_voyage_dt_bean.voyageId);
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
            if(planVoyageHandson.countRows() != row+1){
                planVoyageHandson.setDataAtCell(row , 10,vsl_voyage_dt_bean.toPort);
                  //etaFormula(planVoyageHandson, row, row+1);
                 
                  for(var index=row+1;index<planVoyageHandson.countRows();index++){
                      var colIndex=index+1;
                      planVoyageHandson.setDataAtCell(index,13,'=QUOTIENT(L'+colIndex+',M'+colIndex+')');
                      planVoyageHandson.setDataAtCell(index,14,'=MOD(L'+colIndex+',M'+colIndex+')');
                  }

              }
            
        }
            $scope.addRowSpan = function(row,obj){
                var index = $('.add_voyage:eq('+row+')').closest('tr').find('td[rowspan]:last').closest('tr').index();
                if(index == -1){
                    index = $('.add_voyage:eq('+row+')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
                }
                var toPort = planVoyageHandson.getDataAtRowProp(row,'toPort');
                planVoyageHandson.setDataAtCell(row+1,1,toPort);
                etaFormula(planVoyageHandson, row, row+1);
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
        
        $scope.viewMode=function(){
            $scope.isEdit=false;
            $scope.isView=true;
            planVoyageHandson.updateSettings({
                cells : function(row, col, prop) {
                    var cellProperties = {};
                        cellProperties.readOnly = true;
                    return cellProperties;
                }
            })
            $('#save').hide();
            $('#portTime,#steamingTime,#voyageTime').prop('readOnly','true')
            $('.del_voyage,.add_voyage').css('visibility','hidden');
            $('.next_voyage').prop('disabled','true')
            $('td[rowspan]').css('background','white');
        }
        if($location.search().focusFlag == 'V'){
            $scope.isEdit=false;
            $scope.viewMode();
        }
        
        $scope.validatePlanVoyage=function(obj){
            console.log('*********'+$scope.preScheduledStartDate);
            console.log($scope.preScheduledEndDate)
            
            if($scope.copyVoyageId != '' && $location.search().sectorId == undefined && $location.search().voyageId != undefined) {
                $http.post('voyage/planVoyage/checkClosedVoyage',$scope.planVoyageHeader).success(function(data){
                    if(!data.success && ($scope.planVoyageHeader.reasonId == null || $scope.planVoyageHeader.reasonId == '')){
                        if(data.message != null && data.message != ''){
                            logger.logError('Previous voyage ['+data.message+'] for this vessel is not closed.Please close that to create new voyage.Please select reason');
                        }else{
                            logger.logError('Previous voyage for this vessel is not closed.Please close that to create new voyage.Please select reason');
                        }
                      }else{
                          $scope.savePlanVoyage();
                      }
                });
                }else{
                    if(obj.vesselTab.length ==0){
                     if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
                         logger.logError('Vessel allocation details are Empty !')
                         $scope.savePlanVoyage();
                     }else{logger.logError('Vessel allocation is mandatory to save voyage.Please fill the allocation details.')}
                    }else{
                    $scope.savePlanVoyage();
                    }
                }
            /*if($scope.copyVoyageId != '' && $location.search().sectorId == undefined && $location.search().voyageId != undefined) {
               var result= $scope.checkClosedVoyage($scope.planVoyageHeader);
               if(result || (!result && $scope.planVoyageHeader.resonId != null && $scope.planVoyageHeader.resonId !='' )){
                   $scope.savePlanVoyage();
               }
            }else{
                $scope.savePlanVoyage();
            }*/
        }
        
        /*Save Functionality*/
        
        $scope.savePlanVoyage =function(){
            
            var vesselObj=$filter('filter')($scope.vesselList,{id:$scope.planVoyageHeader.vesselCode},true);
            var flag='';
            var isValid=true;
            var warningMsg=""; var noOfDays = 0;
            var planVoyageHandsonData=planVoyageHandson.getData();
            var planVoyageHeader=$scope.planVoyageHeader;
            var foBunkerCost = parseFloat(planVoyageHeader.foBunkerCost);
            var vlsfobunkerCost = parseFloat(planVoyageHeader.vlsfobunkerCost);
            var thcCost = parseFloat(planVoyageHeader.thcCost);
            var ipaSteve=parseFloat(planVoyageHeader.ipaSteve);
            var lsmgobunkerCost = parseFloat(planVoyageHeader.lsmgobunkerCost);
            var portCost = parseFloat(planVoyageHeader.portCost);
            var hireCost = parseFloat(planVoyageHeader.hireCost);
            console.log("Activity = "+planVoyageHeader.activityCode);
            if($location.search().voyageId != undefined && $location.search().sectorId != undefined){
                flag='E';
            }else{
                flag='S';
            }
            if(planVoyageHeader.vesselCode == null || planVoyageHeader.vesselCode == '' ){
                warningMsg="<li>Please Select Vessel Name</li>"
                    isValid=false;
            }else if(planVoyageHeader.sectorId == null || planVoyageHeader.sectorId == '' ){
                warningMsg+="<li>Please Select Service Id</li>"
                    isValid=false;
            }else if(planVoyageHeader.activityCode == null || planVoyageHeader.activityCode == '' ){
                warningMsg+="<li>Please Select Activity Type</li>"
                    isValid=false;
            }else if(planVoyageHeader.schStartDate == null || planVoyageHeader.schStartDate == '' ){
                warningMsg+="<li>Please Select Schedule Start date</li>"
                    isValid=false;
            }
            else if(planVoyageHeader.schEndDate == null || planVoyageHeader.schEndDate == '' ){
                warningMsg+="<li>Please Select Schedule End date</li>"
                    isValid=false;
            }else if((planVoyageHeader.foBunkerCost == null || planVoyageHeader.foBunkerCost == '' 
                || planVoyageHeader.foBunkerCost == '0' || foBunkerCost == 0 || foBunkerCost < 0) && flag == "S"){
                if (foBunkerCost < 0) {
                    warningMsg+="<li>Please do not Enter FO-RV Bunker Cost in negative</li>"
                        isValid=false;     
                } else if (foBunkerCost == 0) {
//                    warningMsg+="<li>Please do not Enter FO-RV Bunker Cost as zero</li>"
//                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter FO-RV Bunker Cost</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.vlsfobunkerCost == null || planVoyageHeader.vlsfobunkerCost == '' 
                || planVoyageHeader.vlsfobunkerCost == '0' || vlsfobunkerCost == 0 || vlsfobunkerCost < 0) && flag == "S"){
                if (vlsfobunkerCost < 0) {
                    warningMsg+="<li>Please do not Enter VLSFO-RV Bunker Cost in negative</li>"
                        isValid=false;     
                } else if (vlsfobunkerCost == 0) {
//                    warningMsg+="<li>Please do not Enter VLSFO-RV Bunker Cost as zero</li>"
//                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter VLSFO-RV Bunker Cost</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.thcCost == null || planVoyageHeader.thcCost == '' 
                || planVoyageHeader.thcCost == '0' || thcCost == 0 || thcCost < 0) && flag == "S"){
                if (thcCost < 0) {
                    warningMsg+="<li>Please do not Enter THC Cost in negative</li>"
                        isValid=false;     
                } else if (thcCost == 0) {
//                    warningMsg+="<li>Please do not Enter VLSFO-RV Bunker Cost as zero</li>"
//                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter THC Costt</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.ipaSteve == null || planVoyageHeader.ipaSteve == '' 
                || planVoyageHeader.ipaSteve == '0' || ipaSteve == 0 || ipaSteve < 0) && flag == "S"){
                if (ipaSteve < 0) {
                    warningMsg+="<li>Please do not Enter IPA STEVEDORING in negative</li>"
                        isValid=false;     
                } else if (ipaSteve == 0) {
//                    warningMsg+="<li>Please do not Enter VLSFO-RV Bunker Cost as zero</li>"
//                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter IPA STEVEDORING</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.lsmgobunkerCost == null || planVoyageHeader.lsmgobunkerCost == '' 
                || planVoyageHeader.lsmgobunkerCost == '0' || lsmgobunkerCost == 0 || lsmgobunkerCost < 0) && flag == "S"){
                if (lsmgobunkerCost < 0) {
                    warningMsg+="<li>Please do not Enter LSMGO-RV Bunker Cost in negative</li>"
                        isValid=false;     
                } else if (lsmgobunkerCost == 0) {
//                    warningMsg+="<li>Please do not Enter LSMGO-RV Bunker Cost as zero</li>"
//                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter LSMGO-RV Bunker Cost</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.portCost == null || planVoyageHeader.portCost == '' 
                || planVoyageHeader.portCost == '0' || portCost == 0 || portCost < 0) && flag == "S"){
                if (portCost < 0) {
                    warningMsg+="<li>Please do not Enter Proforma Port Cost in negative</li>"
                        isValid=false;     
                } else if (portCost == 0) {
                    warningMsg+="<li>Please do not Enter Proforma Port Cost as zero</li>"
                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter Proforma Port Cost</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.hireCost == null || planVoyageHeader.hireCost == '' 
                || planVoyageHeader.hireCost =='0' || hireCost == 0 || hireCost < 0) && flag == "S"){
                if (hireCost < 0) {
                    warningMsg+="<li>Please do not Enter Charter Hire Cost in negative</li>"
                        isValid=false;     
                } else if (hireCost == 0) {
                    warningMsg+="<li>Please do not Enter Charter Hire Cost as zero</li>"
                        isValid=false;                  
                } else {
                    warningMsg+="<li>Please Enter Charter Hire Cost</li>"
                        isValid=false;
                }
            }else if((planVoyageHeader.gobunkerCost == null || planVoyageHeader.gobunkerCost == '') 
                    && flag == "S"){
                warningMsg+="<li>Please Enter GO-RV Bunker Cost</li>"
                    isValid=false;
            }else if(planVoyageHeader.mloShortName == null || planVoyageHeader.mloShortName == '' ){
                warningMsg+="<li>Please Select Vessel Operator</li>"
                    isValid=false;
            }else if(!utilsService.isUndefinedOrNull(planVoyageHeader.schStartDate) && !utilsService.isUndefinedOrNull(planVoyageHeader.schEndDate)){
                    noOfDays = moment(planVoyageHeader.schEndDate, 'DD/MM/YYYY').diff(moment(planVoyageHeader.schStartDate, 'DD/MM/YYYY'), 'days');
                if (noOfDays < 0) {
                    $scope.planVoyageHeader.schEndDate='';
                    warningMsg="End date should be greater than Start date";
                    isValid=false;
                }else{
                    if(flag == "S"){
                    var before10Day=moment(new Date(new Date().setDate(new Date().getDate() - 10))).format('DD/MM/YYYY');
                    noOfDays = moment(planVoyageHeader.schStartDate, 'DD/MM/YYYY').diff(moment(before10Day, 'DD/MM/YYYY'), 'days');
                    if (noOfDays < 0) {
                        warningMsg="Schedule Start date should not be earlier to 10 days from today.";
                        isValid=false;
                    }
                    }
                }
            
            }
			if (($scope.planVoyageHeader.ebAllocation == null) || ($scope.planVoyageHeader.wbAllocation == null) || ($scope.planVoyageHeader.nbAllocation == null) || ($scope.planVoyageHeader.sbAllocation == null) || ($scope.planVoyageHeader.ebAllocationWeight == null) || ($scope.planVoyageHeader.wbAllocationWeight == null) || ($scope.planVoyageHeader.nbAllocationWeight == null) || ($scope.planVoyageHeader.sbAllocationWeight == null) || ($scope.planVoyageHeader.ebAllocation == '') || ($scope.planVoyageHeader.wbAllocation == '') || ($scope.planVoyageHeader.nbAllocation == '') || ($scope.planVoyageHeader.sbAllocation == '') || ($scope.planVoyageHeader.ebAllocationWeight == '') || ($scope.planVoyageHeader.wbAllocationWeight == '') || ($scope.planVoyageHeader.nbAllocationWeight == '') || ($scope.planVoyageHeader.sbAllocationWeight == '')) {
				// When the values of bound allocation input fields are empty, then don't save. Instead throw error
				warningMsg += "<li>Please Enter Bound Allocations</li>"
				isValid = false;
			}
			
			 if (planVoyageHeader.hireCost == ".") { warningMsg += "<li>Charter Hire Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.thcCost == ".") { warningMsg += "<li>THC Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.gobunkerCost == ".") { warningMsg += "<li>GO-RV Bunker Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.agencyCost == ".") { warningMsg += "<li>Total Agency Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.foBunkerCost == ".") { warningMsg += "<li>FO-RV Bunker Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.vlsfobunkerCost == ".") { warningMsg += "<li>VLSFO-RV Bunker Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.portCost == ".") { warningMsg += "<li>Proforma Port Cost cannot be just a dot (.)</li>"; isValid = false; }
            if (planVoyageHeader.lsmgobunkerCost == ".") { warningMsg += "<li>LSMGO-RV Bunker Cost cannot be just a dot (.)</li>"; isValid = false; }
            // --- Dot (.) Validation Ends ---
             
            for(var objPlanVoyageDtl in planVoyageHandsonData){
                planVoyageHandsonData[objPlanVoyageDtl].steamingHour=planVoyageHandson.getCell(objPlanVoyageDtl,13).innerHTML;
                planVoyageHandsonData[objPlanVoyageDtl].steamingMin=planVoyageHandson.getCell(objPlanVoyageDtl,14).innerHTML;
                var checkBoxIndex=objPlanVoyageDtl;
                var voyageId=planVoyageHandsonData[objPlanVoyageDtl].voyageId;
                var eta=planVoyageHandsonData[objPlanVoyageDtl].eta;
                var startPort=planVoyageHandsonData[objPlanVoyageDtl].fromPort;
                var rotationNo=planVoyageHandsonData[objPlanVoyageDtl].rotationId;
                
                if((eta == '' || eta == null) && isValid){
                    warningMsg+="<li>Please Select Eta</li>"
                    isValid=false;
                }
                if((startPort == '' || startPort == null) && isValid){
                    warningMsg+="<li>Please Select Start Port</li>"
                    isValid=false;
                }
                /*if((rotationNo == '' || rotationNo == null) && isValid && startPort == 'JAL'){
                    warningMsg+="<li>Please Enter Rotation Number</li>"
                    isValid=false;
                }*/
                if((rotationNo == '' || rotationNo == null) ){
                    angular.forEach($scope.terminalList,function(value,key){
                        if(value.terminalCode==startPort){
                            warningMsg+="<li>Please Enter Rotation Number for "+value.terminalCode+" Port</li>"
                            isValid=false;
                        }
                    })
                }
                checkBoxIndex++;
                if($('#port_'+checkBoxIndex).is(':checked')){
                    planVoyageHandsonData[objPlanVoyageDtl].nextVoyage='Y';
                }else{
                    planVoyageHandsonData[objPlanVoyageDtl].nextVoyage='N';
                }
                
            }
            
           
            var objPlanVoyageData={
                    planVoyageHeader : $scope.planVoyageHeader,
                    voyageDtlList  : planVoyageHandsonData,
                    voyageFlag:flag
            }
            console.log(planVoyageHandsonData);
            
           
       if(isValid){ 
           
           if($scope.planVoyageHeader.vesselCode != null && $scope.planVoyageHeader.sectorId != null){
               
               $http.get('voyage/planVoyage/checkprojectDeclaration?vesselCode=' + $scope.planVoyageHeader.vesselCode + '&sectorId=' +$scope.planVoyageHeader.sectorId).success(function(data){
                   
                   if(data.message != null){
                       logger.logError(data.message);
                   }
                   
               }).error(function(data) {
                   logger.logError("Error Please Try Again");
               });
               
           }
           
           
        if((!$scope.preVoyageFlag && $scope.planVoyageHeader.voyageNo != null && $scope.planVoyageHeader.voyageNo != "" && $scope.planVoyageHeader.voyageNo != undefined) 
                || ($scope.preVoyageFlag)){
            
          
        $http.post('voyage/planVoyage/savePlanVoyage',objPlanVoyageData).success(function(data){
                console.log(data);
                if(data.success == true){
                    if(flag == "E"){
                        logger.logSuccess('Plan Voyage Updated Successfully.')
                    }else{
                    logger.logSuccess('Plan Voyage Saved Successfully.')
                    }
                    
                    $scope.viewMode();
                /*$http.post('voyage/scheduleVoyage/getVesselName',$scope.vesselHeader.vesselCode).success(function(data){
                        $scope.vesselHeader.vesselName=data.vesselName;
                    })*/
                    $scope.actionFlag='V';
                    if(data.message != null && data.message != ''){
                        objPlanVoyageData.message=data.message;
                        logger.logError(data.message);
                        if(data.message!=undefined && data.message!=null && (data.message.toLowerCase().contains('insurance') || data.message.toLowerCase().contains('charter') || data.message.toLowerCase().contains('commercial')) ){
							$http.post('voyage/planVoyage/sendMail', objPlanVoyageData).success(function(result) {
                            	if (result.success == true) {
                                	logger.logSuccess('Mail Sent!.');
                            	} else {
                                	logger.logError('Mail Not Sent!.')
                            	}
                        	})	
						}
                    }
                    if(data.portAlertMessage != null && data.portAlertMessage != '' && 
                            data.portAlertMessage != 'null'){
                        objPlanVoyageData.portAlertMessage=data.portAlertMessage;
                        logger.logError(data.portAlertMessage);
                        $http.post('voyage/planVoyage/sendMailForSeqChanges', objPlanVoyageData).success(function(result) {
                            if (result.success == true) {
                                logger.logSuccess('Mail Sent!');

                            } else {
                                logger.logError('Mail Not Sent!')
                            }
                        })
                    }
                }else{
                    logger.logError(data.message);
                    
                    if(data.message != null && data.message != '' && data.message !='Date Overlaps with prev. Voyage!' && (data.message.toLowerCase().includes('insurance') || data.message.toLowerCase().includes('charter') || data.message.toLowerCase().includes('commercial')) ){
                        objPlanVoyageData.message=data.message;
                        logger.logError(data.message);
                        $http.post('voyage/planVoyage/sendMail', objPlanVoyageData).success(function(result) {
                            if (result.success == true) {
                                logger.logSuccess('Mail Sent!.');

                            } else {
                                logger.logError('Mail Not Sent!.')
                            }
                        })
                    }
                    
                }
                
               // $state.reload();
        }).error(function(data){
            logger.logError("Error Please Try Again");
        })
        
        } else {
            logger.logError('Previous Voyage is Mandatory.!') 
        }
        
        
       }else{
           if(warningMsg != '')
           logger.logError("\n"+warningMsg);
           isValid=true;
       }
            
        }
        
       /* $("#sch_end_date").on("dp.change", function(e) {
            var from = $scope.planVoyageHeader.schStartDate
            var dateTime=from.split(' ');
            var time=dateTime[1].split(':')
            var date = dateTime[0].split("/");
            from = new Date(date[2], date[1] - 1, date[0],time[0],time[1]);
            var to = e.date._d;
            if (to < from) {
                logger.logError("End date should be greater than start Date");
                $scope.planVoyageHeader.schEndDate=' ';
            }

        });
        $("#sch_start_date").on("dp.change", function(e) {
            debugger;
              var to = $scope.planVoyageHeader.schEndDate;
              if(to != '' && to != null){
              var dateTime=to.split(' ');
              var time=dateTime[1].split(':')
              var date = dateTime[0].split("/");
              to = new Date(date[2], date[1] - 1, date[0],time[0],time[1]);
              var from = e.date._d;
              if (from > to) {
                  logger.logError("Start date should be less than end Date");
                  $scope.planVoyageHeader.schStartDate=' ';
              }else if(from != '' && from != null){
                  var selectedDate=$('#sch_start_date').find(':text').val();
                  planVoyageHandson.setDataAtRowProp(0,'eta',selectedDate);
              }
              }
              

          });*/
        $scope.$watch('planVoyageHeader.schStartDate',function(oldValue,newValue){
            if(!utilsService.isUndefinedOrNull($scope.planVoyageHeader.schStartDate))
            planVoyageHandson.setDataAtRowProp(0,'eta',$scope.planVoyageHeader.schStartDate);
        })
        $scope.checkDates = function(toDate, fromDate) {
            var noOfDays = 0;
            if (!utilsService.isUndefinedOrNull(fromDate) && !utilsService.isUndefinedOrNull(toDate)) {
                noOfDays = moment(toDate, 'DD/MM/YYYY').diff(moment(fromDate, 'DD/MM/YYYY'), 'days');
            }
            console.log(noOfDays);
            if (noOfDays < 0) {
                toDate = fromDate = '';$scope.planVoyageHeader.schEndDate='';
                logger.logError("End date should be greater than Start date");
            }
        };
    }
    
    
    
     $scope.customRenderer=function(instance, td) {
        $('#planVoyage thead:last th:eq(0)').css({'border-right':'0px'})
        Handsontable.renderers.TextRenderer.apply(this, arguments);
          td.style.borderRight = '0px';
        return td;
      }
    $('#planVoyage thead:last th:eq(0)').css({'border-right':'0px'})
    
    
        $scope.buildHandsonHeader =function(){
            $('table.htCore thead').html('');
            $('table.htCore thead').append('<tr></tr>')
            $('table.htCore thead').append('<tr>'
                    +'<th> VOYAGE *</th>'
                    +'<th>FROM PORT *</th>'
                    +'<th> ETA *</th>'
                    +'<th colspan=2>BERTHING</th>'
                    +'<th>ETB</th>'
                    +'<th colspan=2> PORT STAY</th>'
                    +'<th> PORT STAY <br>CONT.</th>'
                    +'<th>ETD</th>'
                    +'<th>TO PORT *</th>'
                    +'<th> DISTANCE</th>'
                    +'<th> SPEED *</th>'
                    +'<th colspan=2> STEAMING <br> TIME</th>'
                    +'<th> STEAMING <br> CONT.</th>'
                    +'<th>Out</th>'
                    +'<th>Zone</th>'
                    +'<th>Leg</th>'
                    +'<th>ROT NO *</th>'
                    +'<th>REMARKS</th>'
                    +'<th>Next<br>Voyage</th>'
                    +'<th></th>'
                   +'</tr>');
            $('table.htCore thead').append('<tr>'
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
                    +'<th></th>'
                    +'<th></th>'
                    +'</tr>'); 
        }
  
    
 $('table.htCore thead').closest('.wtHolder').css('overflow','hidden');
    
    var vslRowObject = {row:0,col:0,rowspan:1};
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
    
    app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

        $scope.closeHelpDialog = function() {
            ngDialog.close();
        };
    }); 
//******************************Priority Allocation********************************************//
    $scope.vesselSectorData = {
            vesselTab:[],
            priorityTab:[],
            vesFromDate:'',
            vesToDate:'',
            ebAllocation : '',
            ebAllocationWeight : '',
            wbAllocation : '',
            wbAllocationWeight : '',
            nbAllocation : '',
            nbAllocationWeight : '',
            sbAllocation : '',
            sbAllocationWeight : ''
            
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

        };
   var objOfVesselAlloc = {
           slNo : '',
           select : '',
           mloCode : '',
           totalTeus :'',
           percentage : '',
           weight : ''

       };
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

            };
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
        $http.post('voyage/planVoyage/getVesselAllocationList',obj).success(function(data){
            $scope.vesselSectorData.vesselTab=data.vesselTab;
            $scope.vesselSectorData.priorityTab=data.priorityTab;
            $scope.vesselSectorData.vesFromDate=data.vesselTab[0].vesFromDate;
            $scope.vesselSectorData.vesToDate=data.vesselTab[0].vesToDate;
            $scope.vesselSectorData.ebAllocation=data.vesselTab[0].ebAllocation;
            $scope.vesselSectorData.ebAllocationWeight=data.vesselTab[0].ebAllocationWeight;
            $scope.vesselSectorData.wbAllocation=data.vesselTab[0].wbAllocation;
            $scope.vesselSectorData.wbAllocationWeight=data.vesselTab[0].wbAllocationWeight;
            $scope.vesselSectorData.nbAllocation=data.vesselTab[0].nbAllocation;
            $scope.vesselSectorData.nbAllocationWeight=data.vesselTab[0].nbAllocationWeight;
            $scope.vesselSectorData.sbAllocation=data.vesselTab[0].sbAllocation;
            $scope.vesselSectorData.sbAllocationWeight=data.vesselTab[0].sbAllocationWeight;
            
            // -- Edited
            // Getting vessel allocation data from VESSEL_SERVICE_MASTER in "Add" Page
            $scope.planVoyageHeader.ebAllocation=data.vesselTab[0].ebAllocation;
            $scope.planVoyageHeader.ebAllocationWeight=data.vesselTab[0].ebAllocationWeight;
            $scope.planVoyageHeader.wbAllocation=data.vesselTab[0].wbAllocation;
            $scope.planVoyageHeader.wbAllocationWeight=data.vesselTab[0].wbAllocationWeight;
            $scope.planVoyageHeader.nbAllocation=data.vesselTab[0].nbAllocation;
            $scope.planVoyageHeader.nbAllocationWeight=data.vesselTab[0].nbAllocationWeight;
            $scope.planVoyageHeader.sbAllocation=data.vesselTab[0].sbAllocation;
            $scope.planVoyageHeader.sbAllocationWeight=data.vesselTab[0].sbAllocationWeight;
        })
    }
    }
    
    
    $scope.saveVoyagePriority=function(vesselSectorForm,data,allocationType){
        if (new validationService().checkFormValidity(vesselSectorForm)) {
        var tabData=[];var allocation='';var isValid=true;
       if($scope.planVoyageHeader.voyageId != null && $scope.planVoyageHeader.voyageId !=''){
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
            'planVoyageHeader':$scope.planVoyageHeader,
            'voyageFlag':flag,
            'allocationType':allocationType,
            'vesFromDate':data.vesFromDate,
            'vesToDate':data.vesToDate,
            'ebAllocation' :data.ebAllocation,
            'ebAllocationWeight' :data.ebAllocationWeight,
            'wbAllocation' :data.wbAllocation,
            'wbAllocationWeight' :data.wbAllocationWeight,
            'nbAllocation' :data.nbAllocation,
            'nbAllocationWeight' :data.nbAllocationWeight,
            'sbAllocation' :data.sbAllocation,
            'sbAllocationWeight' :data.sbAllocationWeight
        }
      if(isValid){
        $http.post('voyage/planVoyage/saveVoyagePriority',obj).success(function(result){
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
        $http.post('voyage/planVoyage/editVoyagePriority',$location.search().voyageId).success(function(data){
            console.log(data)
            $scope.vesselSectorData.priorityTab=data.priorityTab;
            $scope.vesselSectorData.vesselTab=data.vesselTab;
            $scope.vesselSectorData.vesFromDate=data.vesFromDate;
            $scope.vesselSectorData.vesToDate=data.vesToDate;
            $scope.vesselSectorData.ebAllocation=data.ebAllocation;
            $scope.vesselSectorData.ebAllocationWeight=data.ebAllocationWeight;
            $scope.vesselSectorData.wbAllocation=data.wbAllocation;
            $scope.vesselSectorData.wbAllocationWeight=data.wbAllocationWeight;
            $scope.vesselSectorData.nbAllocation=data.nbAllocation;
            $scope.vesselSectorData.nbAllocationWeight=data.nbAllocationWeight;
            $scope.vesselSectorData.sbAllocation=data.sbAllocation;
            $scope.vesselSectorData.sbAllocationWeight=data.sbAllocationWeight;
        })
    }

});

