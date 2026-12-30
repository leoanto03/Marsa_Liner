<style>
/* #bk_summary{height: 57px;} */
#bk_summary th{padding: 0px 0px 0px 0px;}
#bk_summary th:not(:last-child){border-right: 1px solid  #dedede;}
.text_nowrap{
white-space: nowrap;
}
</style>
<script>
$("#bk_summary").parent().css('padding','0px 0px 0px 0px');
$("#bk_summary").parent().css('vertical-align','bottom');
$("#slotheadertd").parent().css('padding','0px 0px 0px 0px');
</script>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0 width_100">
   <div class="table-responsive" style="overflow-y: scroll;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
    
     <div class="panel-body">
   <form class="form-horizontal" name="bookingSummaryForm" role="form">
   
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
        <label class="col-md-4 control-label">{{summaryReportList[0].vesselName}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage</label>
        <label class="col-md-4 control-label">{{summaryReportList[0].voyageNo}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Slot A/C</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].slotshortName}}</label>
       </div>
      </fieldset>
     </div>
    <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POL</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pol}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POD</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pod}}</label>
       </div>
      </fieldset>
     </div>
    </div>
   </form>
  </div>
 
  	<header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12"  data-ng-click="isCollapsed = !isCollapsed">
    <div class="row"><a>Report Header</a></div>
    </header>
 	<div  data-role="content" class="form-horizontal panel"  data-collapse="isCollapsed">
   <ul class="dragList row list-unstyled">     
          <li data-ng-repeat="column in messageHeaderList" 
          class="col-sm-3 col-md-3 col-lg-3">
	        <div  class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)" 
	        data-ng-drag-data="column" style="width: 100%">
	        <label  class="control-label col-md-8">{{column.title}} :</label> 
	        <div class="col-md-4">
	        <label class="i-checks m-b-none checkbox">
	        <input type="checkbox"  data-ng-click="getSelectedColumn(column)" 
	         data-ng-model="column.visible"  data-ng-disabled="column.isDefault"/><i></i>
	         </label>
	        </div>
	        </div>
        </li>
	       <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" 
          		data-ng-drop-success="onDropComplete($index, $data,$event)" >
	             <div class="row" >
			        <div class="col-md-4">
			        <label class="i-checks m-b-none checkbox">
			         </label>
			        </div>
			        </div>
	        </li>
        </ul>
   </div>
  </div>
     
  
<tr>
         <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
         </tr>
     </thead>
     <tbody ng-repeat="bookingSummary in summaryReportList" ng-init="$rowIndex = $index">
      <tr>
       <td class="width_6 padding-number-align text-right"   data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="$index > 1 || ($index<=1 && summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol)">{{bookingSummary[column.id]}}</span>
          
          </td>
   
      </tr>
      <tr ng-if="summaryReportList[$index].pol != summaryReportList[$index+1].pol">

       <th class="width_6" colspan="4"><span class="tool-tip-span">Total for
         {{summaryReportList[$index].pol}} to {{summaryReportList[$index].pod}}</span></th>
		<th class="width_6 padding-number-align text-right"   data-ng-repeat ="column in messageHeaderList" ng-if="$index>3"
          data-ng-class={hide:(!column.visible)}>
             <span ng-if="column.id!='remarks' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special'">{{summaryReportList|sumByST:column.id:bookingSummary.pol:bookingSummary.pod}}</span>
          <span ng-if="column.id=='remarks' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment' || column.id=='special'">-</span>
          </th>
      
      </tr>
     </tbody>
     <tfoot>
      <tr>
       <th colspan="4">Grand Total</th>
       <th class="width_6 padding-number-align text-right"   data-ng-repeat ="column in messageHeaderList" ng-if="$index>3"
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="column.id!='remarks' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special'">{{summaryReportList|sumGrand:column.id}}</span>
          <span ng-if="column.id=='remarks' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'|| column.id =='special'">-</span>
          </th>
     
      </tr>
     </tfoot>
    </table>
    </div>
   <table class="table table-striped table-bordered table-hover dataTable no-footer width_75" role="grid">
    <thead>
     <tr>
      <th class="width_6 text-center">POL</th>
      <th class="width_6 text-center">POD</th>
      <th class="width_12 text-center" colspan="4" ng-repeat="slothdr in slotheader">{{slothdr}}</th>
      <th class="width_12 text-center" colspan="4">Total</th>
     </tr>
     <tr class="width_12">
      <th colspan=2>&nbsp;</th>
      <th colspan="4" ng-repeat="slotReportList in slotheader">
       <table class="width_100" id="bk_summary">
        <tr>
         <th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[0]}}</th>
         <th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[1]}}</th>
         <th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[2]}}</th>
         <th class="ng-binding width_6 text-center" align="right">Wt</th>
        </tr>
       </table>
      </th>
      <th>{{totContainerHdr[0]}}</th>
      <th>{{totContainerHdr[1]}}</th>
      <th>{{totContainerHdr[2]}}</th>
      <th class="width_6">Total Wt</th>
     </tr>
    </thead>
    <tbody ng-repeat="slotReport in slotReportList">
     <tr>
     <td class="width_6   text-right"
        ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL ">{{
         slotReport.POL}}</td>
       <td class="width_6  text-right"
        ng-if="slotReportList[$index].POD != slotReportList[$index-1].POD ">{{
         slotReport.POD}}</td>
      <!-- <td class="width_6">{{slotReport.POL}}</td>
      <td class="width_6">{{slotReport.POD}}</td> -->
      <td colspan="4" ng-repeat="slothed in slotheader">
       <table class="width_100" id="slotheadertd">
        <tr>
         <td class="width_6  padding-number-align text-right">{{slotReport[slothed].sum20}}</td>
         <td class="width_6  padding-number-align text-right">{{slotReport[slothed].sum40}}</td>
         <td class="width_6  padding-number-align text-right">{{slotReport[slothed].totaltues}}</td>
         <td class="width_6  padding-number-align text-right">{{slotReport[slothed].totlWeight}}</td>
        </tr>
       </table>
      </td>
      <td class="width_6  padding-number-align text-right">{{slotReport.TOTAL.sum20}}</td>
      <td class="width_6  padding-number-align text-right">{{slotReport.TOTAL.sum40}}</td>
      <td class="width_6  padding-number-align text-right">{{slotReport.TOTAL.totaltues}}</td>
      <td class="width_6  padding-number-align text-right">{{slotReport.TOTAL.totlWeight}}</td>
     </tr>
      <!-- For Sub Total -->
     <tr>
     <tr ng-if="slotReportList[$index].POL != slotReportList[$index+1].POL">
      <th colspan="2" ><span class="tool-tip-span">Sub Total for
         {{slotReportList[$index].POL}}</span></th>
     <!--  <th colspan="2">Sub Total</th> -->
      <th colspan="4" ng-repeat="slothed in slotheader">
       <table style="width: 100%">
        <tr>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</th>
        </tr>
       </table>
      </th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:'TOTAL' :'sum20':slotReport.POL}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:'TOTAL' :'sum40':slotReport.POL}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:'TOTAL' :'totaltues':slotReport.POL}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumSubTot:'TOTAL' :'totlWeight':slotReport.POL}}</th>
     </tr>
     <!-- End For Sub Total -->
    </tbody>
    <tfoot>
     <tr>
      <th colspan="2">Grand Total</th>
      <th colspan="4" ng-repeat="slothed in slotheader">
       <table style="width: 100%">
        <tr>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:slothed:'sum20'}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:slothed:'sum40'}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:slothed:'totaltues'}}</th>
         <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:slothed:'totlWeight'}}</th>
        </tr>
       </table>
      </th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:'TOTAL' :'sum20'}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:'TOTAL' :'sum40'}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:'TOTAL' :'totaltues'}}</th>
      <th class="width_6  padding-number-align text-right">{{slotReportList|sumGrandtotal:'TOTAL' :'totlWeight'}}</th>
     </tr>
    </tfoot>
   </table>
  </div>
 </div>
</div>
