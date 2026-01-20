import { Ellipsis, EllipsisVertical } from 'lucide-react';
import { type JSX } from 'react';

type Props = {
	children: JSX.Element | JSX.Element[];
	open: boolean;
	onToggle: () => void;
};

function ButtonGroup({ children, open, onToggle }: Props) {
	return (
		<div className={'relative'}>
			<button onClick={onToggle} className={'h-max cursor-pointer rounded-xl p-2 hover:bg-neutral-800'}>
				<Ellipsis className={'max-sm:hidden'} />
				<EllipsisVertical className={'sm:hidden'} />
			</button>
			{open && <div className={'absolute top-0 left-full ml-2 flex flex-col'}>{children}</div>}
		</div>
	);
}

export default ButtonGroup;
