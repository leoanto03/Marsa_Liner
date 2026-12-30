<style>
.ngdialog-content{
width:100% !important
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
<!--  <div class="panel panel-default panel-default-form"> -->
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="transhipmentSummaryForm" role="form"  
   ng-submit= "gettranshipmentSummaryReport(transhipmentSummaryForm,transhipmentSummary)" novalidate>
   
    
    <div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Vessel</label>
									<div class="col-md-8">
										<selectivity list="vesselList" property="transhipmentSummary.vesselName" name="vessel"
											object="transhipmentSummary.vesselName"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POL</label>
									<div class="col-md-8">
									
									<select ng-model="transhipmentSummary.poll" multiple="multiple"
              							id="pol"  name="pol" ng-options="option for option in polList"
              						></select>
										<!-- <selectivity list="voyagePolList"
											property="finalloadingSummarylist.pol" name="pol"></selectivity> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="slotList"
											property="transhipmentSummary.slot" name="slot"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Sub Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="subslotList"
											property="transhipmentSummary.subslot" name="subslot"></selectivity>
									</div>
								</div>								

								<div class="form-group">
									<label class="col-md-4 control-label">Customer</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->
											<select ng-model="transhipmentSummary.mloshtname" multiple="multiple"
												id="mloshortname_id" name="mloshortname_id"
												ng-options="option.id as option.text for option in mloList"
												nextvalue=pol_id>
											</select>
										<!-- </div> -->
									</div>
								</div>


<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Service</label> -->
<!-- 									<div class="col-md-8"> -->
<!-- 										<label class="control-label">{{transhipmentSummary.service}}</label> -->
<!-- 									</div> -->
<!-- 								</div> -->
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Activity</label> -->
<!-- 									<div class="col-md-8"> -->
<!-- 										<label class="control-label">{{transhipmentSummary.activity}}</label> -->
<!-- 									</div> -->
<!-- 								</div> -->
							</fieldset>
						</div>


						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Voyage</label>
									<div class="col-md-8">
										<selectivity list="voyageList"
											property="transhipmentSummary.voyageNo" name="voyage"
											object="voyage"></selectivity>
									</div>

								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POD</label>
									<div class="col-md-8">
										<!-- <selectivity list="voyagePodList"
											property="finalloadingSummarylist.pod" name="pod"></selectivity> -->
											<select ng-model="transhipmentSummary.podd" multiple="multiple"
              							id="pod"  name="pod" ng-options="option for option in polList"
              						></select>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">FPOD</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->

											<select ng-model="transhipmentSummary.fpd" multiple="multiple" id="fpod_id"
												name="fpod_id"
												ng-options="option for option in potList"
												>
											</select>

										<!-- </div> -->
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Stack</label>
									<div class="col-md-8">
										<selectivity list="stackList"
											property="transhipmentSummary.stack" name="stack"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Company Location</label>
									<div class="col-md-8">
										<label class="control-label">{{transhipmentSummary.companyLocation}}</label>
									</div>
								</div>
								
							</fieldset>
						</div>

					</div>
				</div>
    
<!--     <div class="row book-widget-row"> -->
<!--      <div class="col-sm-12 col-md-4 col-lg-4"> -->
<!--       <fieldset> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">Vessel</label> -->
<!--           <div class="col-md-7 inputGroupContainer"> -->
<!-- 		<selectivity  list="vesselList" property="transhipmentSummary.vesselName" id="vesselName"></selectivity> -->
<!-- 	    </div> -->
<!--        </div> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">POL</label> -->
<!--          <div class="col-md-7 inputGroupContainer"> -->
<!-- 		<selectivity  list="polList" property="transhipmentSummary.polWithSeq" id="polWithSeq"></selectivity> -->
<!-- 	    </div> -->
<!--        </div> -->
<!-- <!--         <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">POT3</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="portList" property="transhipmentSummary.pot3" id="pot3"></selectivity> -->
<!--      </div> -->
<!--        </div> --> 
<!--              </fieldset> -->
<!--      </div> -->
<!--      <div class="col-sm-12 col-md-4 col-lg-4"> -->
<!--       <fieldset> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="voyageList" property="transhipmentSummary.voyageNo" id="voyageNo"></selectivity> -->
<!--      </div> -->
<!--        </div> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label  text-left">FPOD</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="potList" property="transhipmentSummary.fpod" id="fpod"></selectivity> -->
<!--      </div> -->
<!--        </div> -->
      
<!-- <!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label  text-left">POT4</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="potList" property="transhipmentSummary.pot4" id="pot4"></selectivity> -->
<!--      </div> -->
<!--        </div> --> 
<!--       </fieldset> -->
<!--      </div> -->
<!--      <div class="col-sm-12 col-md-4 col-lg-4"> -->
<!--       <fieldset> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">Slot A/C</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="slotList" property="transhipmentSummary.slot" id="slot_id"></selectivity> -->
<!--        </div> -->
<!--        </div> -->
<!-- <!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">POT2</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="potList" property="transhipmentSummary.pot2" id="pot2"></selectivity> -->
<!--      </div> -->
<!--        </div> --> 
<!-- <!--         <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-1 control-label">FPOD</label> -->
<!--         <div class="col-md-7 inputGroupContainer"> -->
<!--         <selectivity  list="potList" property="transhipmentSummary.fpod" id="fpod"></selectivity> -->
<!--      </div> -->
<!--        </div> --> 
<!--       </fieldset> -->
<!--      </div> -->
<!--     </div> -->
  <div  ng-if="messageHeaderList.length > 0">
   
  <div>
   <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12"  data-ng-click="isCollapsed = !isCollapsed">
    <div class="row"><a>Report Header</a> </div>
    </header>
  <div  data-role="content" class="form-horizontal panel"  data-collapse="isCollapsed">
   <ul class="dragList row list-unstyled">     
          <li class="col-md-3 col-sm-3 col-lg-3" >
              <div class="row" >
              <label  class="control-label col-md-8" style="width: 61%">SELECT ALL :</label> 
           <div class="col-md-4" style="padding-left: 36px;">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAll(selectall)" 
          data-ng-model="selectall" /><i style="margin-left: -12px;" ></i> 
            </label>
           </div>
           </div>
         </li>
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
  <div class="form-actions">
       <div class="row">
       <div class="col-md-1">        
<!--           <span class ="padding-left-10"> -->
<!--              <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Transhipment_Booking_Summary','Transhipment Booking Summary Help')">Help video</a>            -->
<!--           </span> -->
       </div>
        <div class="col-md-10">
         <security:authorize access="hasRole('${form_code}_${search}')">
         <button class="btn btn-success" type="submit" id="search"
          ng-model="search" ng-click="search();isCollapsed = true;">
          <i class="fa fa-search"></i> Search
         </button>
         </security:authorize>
          <security:authorize access="hasRole('${form_code}_${export}')">
             <button id="exportXl" class="btn btn-primary"
           data-ng-click="excel();"
           type="button">
           <i class="fa fa-print"></i> Export
          </button>
          </security:authorize>
         <!-- <button class="btn btn-success btn-sm"  ng-click="exportData();" type="button">
        <i class="fa fa-save"></i>
        Export Excel
       </button> -->
            <a id="tbPdfExport" stype="display:none" href="/assets/excelDocument/BookingSummary.xls" download="BookingSummary.xls"></a>
         <button class="btn btn-info" type="button" id="reset" data-ng-click="resetTranshipmentSummary();"
          ng-model="cancel" >
          <i class="fa fa-undo"></i> Reset
         </button>
        </div>
       </div>
      </div>
            <div class="table-responsive">
  <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr ng-if="summaryReportList.length > 0">
      <th></th>
         <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
         </tr>
     </thead>
     
     <tbody ng-repeat="bookingSummary in summaryReportList" ng-init="$rowIndex = $index" ng-if="summaryReportList.length > 0">
      <tr>
      <td>	<button ng-click="findbooking(bookingSummary.trasdtlId,bookingSummary.bookdtlid)" 
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Booking" ng-disabled="disabled">
									<i class="fa fa-list-alt"></i>
									</button></td>
       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="($index >= 1 && $index!=5)|| (($index<1 || $index==5)  && (summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol|| summaryReportList[$rowIndex].fpod != summaryReportList[$rowIndex-1].fpod))">{{bookingSummary[column.id]}}</span>
        </td>
      </tr>
      <tr ng-if="summaryReportList[$index].pol != summaryReportList[$index+1].pol || summaryReportList[$index].fpod != summaryReportList[$index+1].fpod ">
  <th></th>
       <th class="width_6 th-total" colspan="9" style="color: red"><span class="tool-tip-span">Total for
         {{summaryReportList[$index].pol}} to {{summaryReportList[$index].fpod}}</span></th>
  <th class="width_6 text-center th-total" style="color: red"  data-ng-repeat ="column in messageHeaderList" ng-if="$index>8"
          data-ng-class={hide:(!column.visible)}>
             <span ng-if="column.id!='remarks' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{summaryReportList|sumByST:column.id:bookingSummary.pol:bookingSummary.fpod}}</span>
          <span ng-if="column.id=='remarks' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
          </th>
      </tr>
     </tbody>
       <tbody ng-repeat="bookingSummary in summaryReportList" ng-if="summaryReportList.length < 0">
       <tr>
       <td colspan="6" class="text-center">No Records Found</td>
       </tr>
       </tbody>
     <tfoot ng-if="summaryReportList.length > 0">
      <tr>
       <th colspan="9" class="th-total" style="color: #0f766e">Grand Total</th>
       <th></th>
       <th class="width_6 text-center th-total" style="color: #0f766e"   data-ng-repeat ="column in messageHeaderList" ng-if="$index>8"
          data-ng-class={hide:(!column.visible)}>
          <span ng-if="column.id!='remarks' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{summaryReportList|sumGrand:column.id}}</span>
          <span ng-if="column.id=='remarks' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
          </th>
      </tr>
     </tfoot>
    </table>
    </div> 
   <table id="dt_basic " border=1 cellspacing=0 cellpadding=0 bordercolor="#808080" class="table table-striped table-bordered table-hover dataTable no-footer width_75" role="grid" ng-if="slotReportList.length > 0">
    <thead>
     <tr>
      <th class="width_6 text-center">POL</th>
      <th class="width_6 text-center">FPOD</th>
      <th class="width_12 text-center" colspan="4" ng-repeat="slothdr in slotheader">{{slothdr}}</th>
      <th class="width_12 text-center" colspan="4">Total</th>
     </tr>
     <tr class="width_12">
      <th colspan=2>&nbsp;</th>
      <th colspan="4" ng-repeat="slotReportList in slotheader">
       <table  class="width_100" id="bk_summary" >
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
     <td class="width_6   text-center"
        ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL  || slotReportList[$index].FPOD != slotReportList[$index-1].FPOD">{{
         slotReport.POL}}</td>
       <td class="width_6  text-center"
        ng-if="slotReportList[$index].FPOD != slotReportList[$index-1].FPOD|| slotReportList[$index].POL != slotReportList[$index-1].POL">{{
         slotReport.FPOD}}</td>
      <!-- <td class="width_6">{{slotReport.POL}}</td>
      <td class="width_6">{{slotReport.POD}}</td> -->
      <td colspan="4" ng-repeat="slothed in slotheader">
       <table class="width_100" id="slotheadertd">
        <tr>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum20}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum40}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].totaltues}}</td>
         <td class="width_6  padding-number-align text-center">{{slotReport[slothed].totlWeight}}</td>
        </tr>
       </table>
      </td>
      <td class="width_6  padding-number-align text-center th-total" >{{slotReport.TOTAL.sum20}}</td>
      <td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.sum40}}</td>
      <td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totaltues}}</td>
      <td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totlWeight}}</td>
     </tr>
      <!-- For Sub Total -->
     <tr>
     <tr ng-if="slotReportList[$index].POL != slotReportList[$index+1].POL" >
      <th colspan="2" class="th-total"  style="color: red"><span class="tool-tip-span">Sub Total for
         {{slotReportList[$index].POL}}</span></th>
     <!--  <th colspan="2">Sub Total</th> -->
      <th colspan="4" ng-repeat="slothed in slotheader" style="color: red" class="th-total">
       <table style="width: 100%">
        <tr>
         <th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</th>
         <th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</th>
         <th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</th>
         <th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</th>
        </tr>
       </table>
      </th>
      <th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' :'sum20':slotReport.POL}}</th>
      <th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' :'sum40':slotReport.POL}}</th>
      <th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' :'totaltues':slotReport.POL}}</th>
      <th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' :'totlWeight':slotReport.POL}}</th>
     </tr>
     <!-- End For Sub Total -->
    </tbody>
    <tfoot>
     <tr>
      <th colspan="2" class="th-total" style="color: #0f766e">Grand Total</th>
      <th colspan="4" ng-repeat="slothed in slotheader" class="th-total">
       <table style="width: 100%">
        <tr>
         <th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum20'}}</th>
         <th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum40'}}</th>
         <th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totaltues'}}</th>
         <th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totlWeight'}}</th>
        </tr>
       </table>
      </th>
      <th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' :'sum20'}}</th>
      <th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' :'sum40'}}</th>
      <th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' :'totaltues'}}</th>
      <th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' :'totlWeight'}}</th>
     </tr>
    </tfoot>
   </table>
   <table ng-if="slotReportList.length == 0">
   <tr>
   <td><B>No Records Found</B></td>
   </tr>
   </table>
   </form>
  </div>
 </div>
</div>
<script type="text/ng-template" id="bookingsummary">

<div class="modal-header"> T/S Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in lBookingSummary" ng-init="$rowIndex = $index" ng-if="lBookingSummary.length > 0">
		      <tr ng-if="$rowIndex == 0" style="background-color:#99d8d0" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		      <tr ng-if="$rowIndex == 1" style="background-color:#33CCCC">
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
			  <tr ng-if="$rowIndex == 2" style="background-color:#FFA500">
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
			  <tr ng-if="$rowIndex == 3" style="background-color:#f0c5f8" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
             <tr ng-if="$rowIndex == 4" style="background-color:#daa520" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
             <tr ng-if="$rowIndex == 5" style="background-color:#808000" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
              <tr ng-if="$rowIndex == 6" style="background-color:#ccebe7" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
              <tr ng-if="$rowIndex == 7" style="background-color:#a6e7ff" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
              <tr ng-if="$rowIndex == 8" style="background-color:#003366" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
              <tr ng-if="$rowIndex == 9" style="background-color:#dda0dd" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
              <tr ng-if="$rowIndex == 10" style="background-color:#e6f6f4" >
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lBookingSummary.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
 <!-- <button class="btn btn-info" type="button" ng-click="okconfirm()">OK</button>  <tr ng-if="lBookingSummary[$index].pol != lBookingSummary[$index+1].pol || lBookingSummary[$index].pod != lBookingSummary[$index+1].pod ">
		
		       <th class="width_6 th-total" colspan="8" style="color: red"><span class="tool-tip-span">Total for
		         {{lBookingSummary[$index].pol}} to {{lBookingSummary[$index].pod}}</span></th>
				<th class="width_6 text-center th-total" style="color: red"  data-ng-repeat ="column in bookingHeaderList" ng-if="$index>9"
		          data-ng-class={hide:(!column.visible)}>
		             <span ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{lBookingSummary|sumByST:column.id:bookingSummary.pol:bookingSummary.pod}}</span>
		          <span ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
		          </th>
		      </tr> 
  <tfoot ng-if="lBookingSummary.length > 0">
		      <tr>
		       <th colspan="8" class="th-total" style="color: #0f766e">Grand Total</th>
		       <th class="width_6 text-center th-total" style="color: #0f766e"   data-ng-repeat ="column in bookingHeaderList" ng-if="$index>9"
		          data-ng-class={hide:(!column.visible)}>
		          <span ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment'">{{lBookingSummary|sumGrand:column.id}}</span>
		          <span ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'">-</span>
		          </th>
		      </tr>
		    </tfoot> -->