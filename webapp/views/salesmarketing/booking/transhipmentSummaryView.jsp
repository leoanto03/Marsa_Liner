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
        <label class="col-md-1 control-label">{{summaryReportList[0].poldtl}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">FPOD</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].fpod}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POT1</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pot1}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POT2</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pot2}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POT3</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pot3}}</label>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">POT4</label>
        <label class="col-md-1 control-label">{{summaryReportList[0].pot4}}</label>
       </div>
      </fieldset>
     </div>
    </div>
   </form>
  </div>
  
     
      <tr role="row">
       <th rowspan=2>POL</th>
       <th rowspan=2>POT1</th>
       <th rowspan=2>POT2</th>
       <th rowspan=2>POT3</th>
       <th rowspan=2>POT4</th>
       <th rowspan=2>FPOD</th>
       <th rowspan=2>MLO</th>
       <th rowspan=2>Slot A/C</th>
       <th rowspan=2>M20</th>
       <th rowspan=2>M40</th>
       <th rowspan=2>M45</th>
       <th rowspan=2>D20</th>
       <th rowspan=2>D40</th>
       <th rowspan=2>D45</th>
       <th rowspan=2>R20</th>
       <th rowspan=2>R40</th>
       <th rowspan=2>OOG20</th>
       <th rowspan=2>00G40</th>
       <th rowspan=2>RI20</th>
       <th rowspan=2>RI40</th>
       <th colspan=3 class="text-center">Total</th>
       <th rowspan=2>MH40</th>
       <th rowspan=2>DH40</th>
       <th rowspan=2>RH40</th>
       <th rowspan=2>DI20</th>
       <th rowspan=2>DI40</th>
       <th rowspan=2>MI20</th>
       <th rowspan=2>MI40</th>
       <th rowspan=2>FLEXI</th>
       <th rowspan=2>WEIGHT</th>
       <th rowspan=2>OOG_SLOT_LOSS</th>
       <th rowspan=2 class="text-center">Remarks</th>
       <th rowspan=2>WO_NO</th>
       <th rowspan=2> IMCO 5.1 / 5.2</th>
       <th rowspan=2>STACK</th>
       <th rowspan=2>IMCharge</th>
       <th rowspan=2>INVOICETO</th>
       <th rowspan=2>SHIPMENT</th>
      <tr>
       <th>20'</th>
       <th>40'</th>
       <th>Teus</th>
      </tr>
     </thead>
     <tbody ng-repeat="transhipmentSummary in summaryReportList">
      <tr>
       <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].poldtl != summaryReportList[$index-1].poldtl ">{{
         transhipmentSummary.poldtl}}</span></td>
         <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].pot1 != summaryReportList[$index-1].pot1 ">{{
         transhipmentSummary.pot1}}</span></td>
        <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].pot2 != summaryReportList[$index-1].pot2 ">{{
         transhipmentSummary.pot2}}</span></td>
          <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].pot3 != summaryReportList[$index-1].pot3 ">{{
         transhipmentSummary.pot3}}</span></td>
          <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].pot4 != summaryReportList[$index-1].pot4 ">{{
         transhipmentSummary.pot4}}</span></td>
       <td class="width_6"><span class="tool-tip-span"
        ng-if="summaryReportList[$index].fpod != summaryReportList[$index-1].fpod ">{{
         transhipmentSummary.fpod}}</span></td>
       <td class="width_6" ><span class="tool-tip-span">{{transhipmentSummary.mlo}}</span></td>
       <td class="width_6"><span class="tool-tip-span">{{transhipmentSummary.slotshortName}}</span></td>
       <td class="width_6  padding-number-align text-right"> {{transhipmentSummary.m20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span"> {{transhipmentSummary.m40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.m45}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.d20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.d40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.d45}}</span>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.r20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.r40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.oog20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.oog40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.ri20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentSummary.ri40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.total20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.total40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.total_tues}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.mh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.dh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.rh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.di20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.di40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.mi20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.mi40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.flexi}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.weight}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.oogsl}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.remarks}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.wo}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.im51}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.stack}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.imCharge}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.invoiceTo}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentSummary.shipment}}</span></td>
      </tr>
      <tr ng-if="summaryReportList[$index].poldtl != summaryReportList[$index+1].poldtl">

       <th class="width_6" colspan="8"><span class="tool-tip-span">Total for
         {{summaryReportList[$index].poldtl}} to {{summaryReportList[$index].fpod}}</span></th>
       <!-- <tr ng-if="transhipmentSummary.poldtl != transhipmentSummary.poddtl" >
                  
                  <th> <span class="tool-tip-span">Subtotal for {{transhipmentSummary.poldtl}} to {{transhipmentSummary.poddtl}}</span></th> -->

       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'m20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'m40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'m45':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'d20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'d40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'d45':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'r20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'r40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'oog20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'oog40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'ri20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'ri40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'total20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'total40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'total_tues':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'mh40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'dh40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'rh40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'di20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'di40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'mi20':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'mi40':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'flexi':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'weight':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'oogsl':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'remarks':transhipmentSummary.poldtl:transhipmentSummarypoddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'wo':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'im51':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'stack':transhipmentSummary.poldtl:transhipmentSummary.poddtl}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'imcharge:transhipmentSummary.poldtl:transhipmentSummary.poddtl'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'invoiceto:transhipmentSummary.poldtl:transhipmentSummary.poddtl'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumByST:'shipment:transhipmentSummary.poldtl:transhipmentSummary.poddtl'}}</th>
      </tr>
     </tbody>
     <tfoot>
      <tr>
       <th colspan="8">Grand Total</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'m20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'m40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'m45'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'d20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'d40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'d45'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'r20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'r40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'oog20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'oog40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'ri20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'ri40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'total20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'total40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'total_tues'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'mh40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'dh40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'rh40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'di20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'di40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'mi20'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'mi40'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'flexi'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'weight'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'oogsl'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'remarks'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'wo'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'im51'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'stack'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'imcharge'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'invoiceto'}}</th>
       <th class="width_6  padding-number-align text-right">{{summaryReportList|sumGrand:'shipment'}}</th>
      </tr>
     </tfoot>
    </table>
    </div>
   <table class="table table-striped table-bordered table-hover dataTable no-footer width_75" role="grid">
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
       <table style="width: 100%">
        <tr>
         <th class="width_6  padding-number-align text-right">{{totContainerHdr[0]}}</th>
         <th class="width_6  padding-number-align text-right">{{totContainerHdr[1]}}</th>
         <th class="width_6  padding-number-align text-right">{{totContainerHdr[2]}}</th>
         <th class="width_6  padding-number-align text-right">Wt</th>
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
     <td class="width_6  padding-number-align text-right"><span class="tool-tip-span"
        ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL ">{{
         slotReport.POL}}</span></td>
       <td class="ng-binding width_6 text-center" ><span class="tool-tip-span"
        ng-if="slotReportList[$index].FPOD != slotReportList[$index-1].FPOD ">{{
         slotReport.fpod}}</span></td>
      <!-- <td class="width_6">{{slotReport.POL}}</td>
      <td class="width_6">{{slotReport.POD}}</td> -->
      <td colspan="4" ng-repeat="slothed in slotheader">
       <table style="width: 100%">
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
