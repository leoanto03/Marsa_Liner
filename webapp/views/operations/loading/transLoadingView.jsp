<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0 width_100">
   <div class="table-responsive" style="overflow-y: scroll;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr role="row">
  
       <th rowspan=2>Voyage</th>
       <th rowspan=2>POL</th>
       <th rowspan=2>POT1</th>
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
     <tbody ng-repeat="transhipmentLoading in transLoadingList">
      <tr>
        <td class="width_6"><span class="tool-tip-span" >{{transhipmentLoading.voyageNo}}</span></td>
        <td class="width_6"><span class="tool-tip-span" >{{transhipmentLoading.poldtl}}</span></td>
        <td class="width_6"><span class="tool-tip-span" >{{transhipmentLoading.pot1}}</span></td>
        <td class="width_6"><span class="tool-tip-span" >{{transhipmentLoading.pot2}}</span></td>
        <td class="width_6"><span class="tool-tip-span">{{transhipmentLoading.pot3}}</span></td>
        <td class="width_6"><span class="tool-tip-span">{{transhipmentLoading.pot4}}</span></td>
       <td class="width_6"><span class="tool-tip-span">{{transhipmentLoading.fpod}}</span></td>
       <td class="width_6" ><span class="tool-tip-span">{{transhipmentLoading.mlo}}</span></td>
       <td class="width_6"><span class="tool-tip-span">{{transhipmentLoading.slotshortName}}</span></td>
       <td class="width_6  padding-number-align text-right"> {{transhipmentLoading.m20}}</td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span"> {{transhipmentLoading.m40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.m45}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.d20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.d40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.d45}}</span>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.r20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.r40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.oog20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.oog40}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.ri20}}</span></td>
       <td class="width_6  padding-number-align text-right" ><span class="tool-tip-span"> {{transhipmentLoading.ri40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.total20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.total40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.total_tues}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.mh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.dh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.rh40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.di20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.di40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.mi20}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.mi40}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.flexi}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.weight}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.oogsl}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.remarks}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.wo}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.im51}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.stack}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.imCharge}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.invoiceTo}}</span></td>
       <td class="width_6  padding-number-align text-right"><span class="tool-tip-span">{{transhipmentLoading.shipment}}</span></td>
      </tr>
     </tbody>
   </table>
   </div>
   </div>
   </div>
   </div>
  
      